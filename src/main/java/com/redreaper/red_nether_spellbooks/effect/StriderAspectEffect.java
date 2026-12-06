package com.redreaper.red_nether_spellbooks.effect;

import com.redreaper.red_nether_spellbooks.events.custom.StandOnFluidEvent;
import com.redreaper.red_nether_spellbooks.init.ModMobEffects;
import io.redspace.ironsspellbooks.api.entity.IMagicEntity;
import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

import java.util.Objects;

@EventBusSubscriber
public class StriderAspectEffect extends MagicMobEffect {
    public StriderAspectEffect(MobEffectCategory pCategory, int pColor) {
        super(pCategory, pColor);
    }

    @SubscribeEvent
    public static void onStandOnFluid(StandOnFluidEvent event) {
        if (event.getEntity().hasEffect(ModMobEffects.STRIDER_ASPECT)) {
            if (!event.getEntity().isShiftKeyDown() && (event.getFluidState().is(Fluids.LAVA))) {
                event.setCanceled(true);
            }
        }
    }

    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.isOnFire()){
            int lvl = Objects.requireNonNull(entity.getEffect(ModMobEffects.STRIDER_ASPECT)).getAmplifier() + 1;
            entity.addEffect(new MobEffectInstance(ModMobEffects.STRIDER_WARM, 2*20, lvl));
        }
        return true;
    }

    @SubscribeEvent
    public static void onLivingIncomingDamage(LivingIncomingDamageEvent event) {
        var livingEntity = event.getEntity();
        if ((livingEntity instanceof ServerPlayer) || (livingEntity instanceof IMagicEntity)) {
            if (livingEntity.hasEffect(ModMobEffects.STRIDER_ASPECT) && event.getSource().is(DamageTypeTags.IS_FIRE)) {
                int lvl = Objects.requireNonNull(livingEntity.getEffect(ModMobEffects.STRIDER_ASPECT)).getAmplifier() + 1;
                livingEntity.addEffect(new MobEffectInstance(ModMobEffects.STRIDER_WARM, 2*20, lvl));
                event.setCanceled(true);
                return;
            }
        }
    }

}
