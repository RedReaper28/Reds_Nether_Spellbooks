package com.redreaper.red_nether_spellbooks.gui.overlays;

import com.redreaper.red_nether_spellbooks.RedsNetherSpellbooks;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

@EventBusSubscriber(modid = RedsNetherSpellbooks.MOD_ID, value = Dist.CLIENT)
public class ModOverlays {
    @SubscribeEvent
    public static void onRegisterOverlays(RegisterGuiLayersEvent event) {


        event.registerAboveAll(RedsNetherSpellbooks.id("screen_effects"), ModScreenEffectsOverlay.instance);
    }
}
