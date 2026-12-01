package com.redreaper.red_nether_spellbooks.mixin.entity;

import com.redreaper.red_nether_spellbooks.events.custom.StandOnFluidEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.fluids.FluidType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


@Mixin(LivingEntity.class)
public class EntityMixin {
    private static final double THRESHOLD = 0.5D;

    @Inject(method = "canStandOnFluid", at = @At("HEAD"), cancellable = true)
    private void canStandOnFluid(FluidState fluidState, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity self = (LivingEntity) (Object) this;

        StandOnFluidEvent event = new StandOnFluidEvent(self, fluidState);
        NeoForge.EVENT_BUS.post(event);

        if (!event.isCanceled()) {
            return;
        }


        FluidType type = fluidState.getFluidType();
        if (self.getFluidTypeHeight(type) > THRESHOLD) {
            return;
        }

        cir.setReturnValue(true);
    }
}


