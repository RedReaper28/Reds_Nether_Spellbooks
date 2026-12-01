package com.redreaper.red_nether_spellbooks.effect;

import com.redreaper.red_nether_spellbooks.init.ModMobEffects;
import com.redreaper.red_nether_spellbooks.init.ModSpells;
import com.redreaper.red_nether_spellbooks.init.ModTags;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.config.ServerConfigs;
import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import net.jadenxgamer.netherexp.registry.JNESoundEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.ArrayList;
import java.util.List;

import static io.redspace.ironsspellbooks.api.registry.AttributeRegistry.COOLDOWN_REDUCTION;

@EventBusSubscriber
public class PhasmoFormEffect extends MagicMobEffect {
    private static final double RISE_SPEED = 0.25;
    private static final double STEP_HEIGHT = 0.6;
    private static final double EPS = 1.0E-7;
    private static boolean jumping;
    private static boolean sneaking;
    private static boolean wasInside;
    public PhasmoFormEffect(MobEffectCategory pCategory, int pColor) {
        super(pCategory, pColor);
    }

    @SubscribeEvent
    public static void onDealDamage(LivingIncomingDamageEvent event) {
        if (event.getSource().getEntity() instanceof LivingEntity livingAttacker && livingAttacker.hasEffect(ModMobEffects.PHASMO_FORM)) {
            AbstractSpell spell=ModSpells.PHASMO_FORM.get();
            int effectiveCooldown = getEffectiveSpellCooldown(spell, (Player) livingAttacker, CastSource.SPELLBOOK );
            livingAttacker.removeEffect(ModMobEffects.PHASMO_FORM);
            livingAttacker.fallDistance = 0.0F;
            MagicData.getPlayerMagicData(livingAttacker).getPlayerCooldowns().addCooldown(spell, effectiveCooldown);
        }
    }

    public static int getEffectiveSpellCooldown(AbstractSpell spell, Player player, CastSource castSource) {
        double playerCooldownModifier = player.getAttributeValue(COOLDOWN_REDUCTION);

        float itemCoolDownModifer = 1;
        if (castSource == CastSource.SWORD) {
            itemCoolDownModifer = ServerConfigs.SWORDS_CD_MULTIPLIER.get().floatValue();
        }
        return (int) (spell.getSpellCooldown() * (2 - Utils.softCapFormula(playerCooldownModifier)) * itemCoolDownModifer);
    }

    public static boolean isPhasing(Player player) {
        return !player.hasEffect(ModMobEffects.PHASMO_FORM);
    }

    @SubscribeEvent
    public static void onInput(MovementInputUpdateEvent event) {
        Player player = event.getEntity();
        if (PhasmoFormEffect.isPhasing(player)) return;
        player.noPhysics = true;
        jumping = event.getInput().jumping;
        sneaking = event.getInput().shiftKeyDown;
    }

    @SubscribeEvent
    public static void onTickPost(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player != Minecraft.getInstance().player || PhasmoFormEffect.isPhasing(player)) return;
        applyPhasePhysics(player);
        player.noPhysics = true;
    }

    private static void applyPhasePhysics(Player player) {
        Level level = player.level();

        Vec3 oldPos = new Vec3(player.xo, player.yo, player.zo);
        Vec3 move = player.position().subtract(oldPos);
        AABB startBox = player.getBoundingBox().move(oldPos.subtract(player.position()));
        boolean wasOnGround = player.onGround();

        AABB sweep = startBox.expandTowards(move).expandTowards(0, STEP_HEIGHT, 0).inflate(1.0E-6);
        List<VoxelShape> solids = new ArrayList<>();
        List<VoxelShape> platforms = new ArrayList<>();
        List<AABB> steps = new ArrayList<>();

        for (BlockPos pos : BlockPos.betweenClosed(
                BlockPos.containing(sweep.minX, sweep.minY, sweep.minZ),
                BlockPos.containing(sweep.maxX, sweep.maxY, sweep.maxZ))) {
            BlockState state = level.getBlockState(pos);
            VoxelShape shape = state.getCollisionShape(level, pos, CollisionContext.of(player));
            if (shape.isEmpty()) continue;

            if (state.is(ModTags.Blocks.UNPHASABLE)) {
                solids.add(shape.move(pos.getX(), pos.getY(), pos.getZ()));
            } else if (!sneaking) {
                for (AABB b : shape.toAabbs()) {
                    AABB w = b.move(pos);
                    if (w.maxY <= startBox.minY + EPS) {
                        platforms.add(Shapes.create(w));
                    } else if (w.maxY <= startBox.minY + STEP_HEIGHT + 1.0E-4) {
                        steps.add(w);
                    }
                }
            }
        }

        Vec3 allowed = collide(startBox, move, solids, platforms);
        double newX = oldPos.x + allowed.x;
        double newY = oldPos.y + allowed.y;
        double newZ = oldPos.z + allowed.z;
        AABB newBox = startBox.move(allowed);

        boolean collidedX = Math.abs(allowed.x - move.x) > 1.0E-9;
        boolean collidedY = Math.abs(allowed.y - move.y) > 1.0E-9;
        boolean collidedZ = Math.abs(allowed.z - move.z) > 1.0E-9;
        boolean landed = collidedY && move.y < 0;

        if (!sneaking && (wasOnGround || landed)) {
            double rise = 0;
            for (AABB s : steps) {
                if (s.maxX > newBox.minX && s.minX < newBox.maxX
                        && s.maxZ > newBox.minZ && s.minZ < newBox.maxZ
                        && s.maxY > newBox.minY + EPS) {
                    rise = Math.max(rise, s.maxY - newBox.minY);
                }
            }
            if (rise > 0 && rise <= STEP_HEIGHT + 1.0E-4) {
                AABB raised = newBox.move(0, rise, 0);
                if (!intersectsAny(raised.deflate(1.0E-7), solids)) {
                    newY += rise;
                    landed = true;
                }
            }
        }

        if (!landed && move.y <= 0) {
            List<VoxelShape> below = new ArrayList<>(solids);
            below.addAll(platforms);
            double probe = Shapes.collide(Direction.Axis.Y, newBox, below, -1.0E-3);
            if (probe > -1.0E-3 + 1.0E-9) landed = true;
        }

        player.setPos(newX, newY, newZ);

        Vec3 v = player.getDeltaMovement();
        double vx = collidedX ? 0 : v.x;
        double vz = collidedZ ? 0 : v.z;
        double vy = v.y;
        if (collidedY) {

            if (player.isInWater()) {
                vy = 0;
            } else {
                double g = player.getAttributeValue(Attributes.GRAVITY);
                if (player.hasEffect(MobEffects.SLOW_FALLING)) g = Math.min(g, 0.01);
                vy = -g * 0.98;
            }
        }
        boolean onGround = landed;

        AABB b = player.getBoundingBox();
        AABB feet = new AABB(b.minX, b.minY + 1.0E-3, b.minZ,
                b.maxX, Math.min(b.maxY, b.minY + 0.5), b.maxZ).deflate(1.0E-3, 0, 1.0E-3);
        boolean inside = level.getBlockCollisions(player, feet).iterator().hasNext();
        if (inside != wasInside) {
            level.playLocalSound(player.getX(), player.getY(), player.getZ(),
                    inside ? JNESoundEvents.SOUL_GLASS_ENTER.get() : JNESoundEvents.SOUL_GLASS_EXIT.get(),
                    SoundSource.PLAYERS, 0.6F, inside ? 0.8F : 1.2F, false);
            wasInside = inside;
        }
        if (inside) {
            vy = jumping ? RISE_SPEED : (sneaking ? -RISE_SPEED : 0);
            onGround = true;
            player.fallDistance = 0;
        }

        player.setOnGround(onGround);
        player.horizontalCollision = collidedX || collidedZ;
        player.verticalCollision = collidedY;
        player.setDeltaMovement(vx, vy, vz);
    }

    private static Vec3 collide(AABB box, Vec3 move, List<VoxelShape> solids, List<VoxelShape> platforms) {
        double dx = move.x, dy = move.y, dz = move.z;

        if (dy != 0.0) {
            List<VoxelShape> shapes = solids;
            if (dy < 0.0 && !platforms.isEmpty()) {
                shapes = new ArrayList<>(solids);
                shapes.addAll(platforms);
            }
            dy = Shapes.collide(Direction.Axis.Y, box, shapes, dy);
            box = box.move(0, dy, 0);
        }

        boolean zFirst = Math.abs(dx) < Math.abs(dz);
        if (zFirst && dz != 0.0) {
            dz = Shapes.collide(Direction.Axis.Z, box, solids, dz);
            box = box.move(0, 0, dz);
        }
        if (dx != 0.0) {
            dx = Shapes.collide(Direction.Axis.X, box, solids, dx);
            box = box.move(dx, 0, 0);
        }
        if (!zFirst && dz != 0.0) {
            dz = Shapes.collide(Direction.Axis.Z, box, solids, dz);
        }
        return new Vec3(dx, dy, dz);
    }

    private static boolean intersectsAny(AABB box, List<VoxelShape> shapes) {
        VoxelShape boxShape = Shapes.create(box);
        for (VoxelShape s : shapes) {
            if (Shapes.joinIsNotEmpty(s, boxShape, BooleanOp.AND)) return true;
        }
        return false;
    }

}
