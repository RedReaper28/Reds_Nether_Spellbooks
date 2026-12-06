package com.redreaper.red_nether_spellbooks.item.curios.ring;

import com.redreaper.red_nether_spellbooks.init.ModItems;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.compat.Curios;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.network.particles.FieryExplosionParticlesPacket;
import io.redspace.ironsspellbooks.network.particles.ShockwaveParticlesPacket;
import io.redspace.ironsspellbooks.registries.ParticleRegistry;
import net.acetheeldritchking.aces_spell_utils.items.curios.FlatCooldownPassiveAbilityCurio;
import net.acetheeldritchking.aces_spell_utils.utils.ASRarities;
import net.acetheeldritchking.aces_spell_utils.utils.ASUtils;
import net.jadenxgamer.netherexp.core.entity.WillOWisp;
import net.jadenxgamer.netherexp.registry.JNESoundEvents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber
public class HauntingRing extends FlatCooldownPassiveAbilityCurio {
    public static int COOLDOWN = 3 * 20;
    public static final int RADIUS = 4;
    public static final int RADIUS_SQR = RADIUS * RADIUS;

    public HauntingRing() {
        super(new Properties().fireResistant().stacksTo(1).rarity(ASRarities.GLACIAL_RARITY_PROXY.getValue()).fireResistant(), Curios.RING_SLOT);
    }

    @SubscribeEvent
    public static void handleAbility(LivingIncomingDamageEvent event) {
        var sourceEntity = event.getSource().getEntity();
        var target = event.getEntity();

        if (target instanceof Player serverPlayer) {
            if (ASUtils.hasCurio(serverPlayer, ModItems.HAUNTING_RING.get()) && (!serverPlayer.getCooldowns().isOnCooldown(ModItems.HAUNTING_RING.get()))) {
                if (sourceEntity instanceof LivingEntity livingSource) {
                    WillOWisp willOWisp = new WillOWisp(target, event.getEntity().level(), livingSource);
                    event.getEntity().level().addFreshEntity(willOWisp);
                    serverPlayer.getCooldowns().addCooldown(ModItems.HAUNTING_RING.get(), HauntingRing.COOLDOWN);
                }
                //Visual Explosion
                serverPlayer.level().playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), JNESoundEvents.BANSHEE_SHOOT.get(), SoundSource.NEUTRAL, .8F, 1.3F);

            }
        }
    }

    @Override
    protected int getCooldownTicks() {
        return 3*20;
    }
}
