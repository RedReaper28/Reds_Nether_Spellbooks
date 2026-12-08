package com.redreaper.red_nether_spellbooks.init;

import com.redreaper.red_nether_spellbooks.RedsNetherSpellbooks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB=
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RedsNetherSpellbooks.MOD_ID);

    public static final Supplier<CreativeModeTab> REDS_NETHER_SPELLBOOKS =CREATIVE_MODE_TAB.register("reds_nether_spellbooks",
            ()-> CreativeModeTab.builder().icon(()->new ItemStack(ModItems.BANSHEE_SPELL_BOOK.get()))
                    .title(Component.translatable("creative_tab.reds_nether_spellbooks.reds_nether_spellbooks"))
                    .displayItems((itemDisplayParameters, output) ->{
                        output.accept(ModItems.ARCANE_SHELL.get());
                        output.accept(ModItems.BLOOD_SHELL.get());
                        output.accept(ModItems.FIREBOLT_SHELL.get());
                        output.accept(ModItems.PIGLIN_SPELL_BOOK.get());
                        output.accept(ModItems.BANSHEE_SPELL_BOOK.get());
                        output.accept(ModItems.TREACHEROUS_SPELL_BOOK.get());
                        output.accept(ModItems.SORCERER_STAFF.get());
                        output.accept(ModItems.SPELL_POWER_RING.get());
                        output.accept(ModItems.COMBUSTION_RING.get());
                        output.accept(ModItems.HAUNTING_RING.get());
                        output.accept(ModItems.QUARTZ_PURITY_CHARM.get());
                        output.accept(ModItems.SOUL_BURN_NECKLACE.get());
                        output.accept(ModItems.TREACHEROUS_NECKLACE.get());
                        output.accept(ModItems.WITHERED_CONJURERS_TALISMAN.get());

                        output.accept(ModBlocks.BRAZIER_TREACHEROUS.get());

                    }).build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TAB.register(eventBus);
    }

}
