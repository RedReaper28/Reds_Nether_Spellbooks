package com.redreaper.red_nether_spellbooks.entity.pellets.blood_shotgun_pellet;

import com.redreaper.red_nether_spellbooks.init.ModEntities;
import com.redreaper.red_nether_spellbooks.init.ModMobEffects;
import io.redspace.ironsspellbooks.api.events.SpellHealEvent;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.damage.ISSDamageTypes;
import net.jadenxgamer.netherexp.core.entity.AbstractPellet;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.neoforge.common.NeoForge;

import java.awt.*;

public class BloodPellet extends AbstractPellet {

    public BloodPellet(EntityType<? extends AbstractArrow> entityType, Level level) {
        super(entityType, level);
    }

    public BloodPellet(double x, double y, double z, Level level) {
        this(ModEntities.BLOOD_PELLET.get(), level);
        this.setPos(x, y, z);
    }

    public BloodPellet(double x, double y, double z, Level level, Entity owner) {
        this(ModEntities.BLOOD_PELLET.get(), level);
        this.setPos(x, y, z);
        this.setOwner(owner);
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity target = result.getEntity();
        if (getOwner() != null) {
            target.hurt(this.damageSources().source(getDamageSource(), getOwner()), getDamage());
            target.invulnerableTime = 0;
            if (getOwner() instanceof LivingEntity livingEntity) {
                float healAmount = 0.5f;
                NeoForge.EVENT_BUS.post(new SpellHealEvent(livingEntity, livingEntity, healAmount, SchoolRegistry.BLOOD.get()));
                livingEntity.heal(healAmount);
            }
        } else target.hurt(this.damageSources().source(getDamageSource()), getDamage());
        if (!this.level().isClientSide) {
            this.level().broadcastEntityEvent(this, (byte) 40);
            this.hitGroundSound();
            this.discard();
        }
    }

    @Override
    public Color getTrailColor() {
        return new Color(5965590);
    }

    @Override
    public Color getHitColor() {
        return new Color(9184568, true);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return Items.AIR.getDefaultInstance();
    }

    @Override
    protected ResourceKey<DamageType> getDamageSource() {
        return ISSDamageTypes.BLOOD_MAGIC;
    }
}
