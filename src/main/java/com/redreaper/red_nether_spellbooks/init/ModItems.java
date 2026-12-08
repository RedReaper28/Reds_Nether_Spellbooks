package com.redreaper.red_nether_spellbooks.init;

import com.redreaper.red_nether_spellbooks.RedsNetherSpellbooks;
import com.redreaper.red_nether_spellbooks.entity.pellets.arcane_shotgun_pellet.ArcanePellet;
import com.redreaper.red_nether_spellbooks.entity.pellets.blood_shotgun_pellet.BloodPellet;
import com.redreaper.red_nether_spellbooks.entity.pellets.firebolt_shotgun_pellet.FireboltPellet;
import com.redreaper.red_nether_spellbooks.events.custom.StandOnFluidEvent;
import com.redreaper.red_nether_spellbooks.item.curios.necklace.QuartzNecklace;
import com.redreaper.red_nether_spellbooks.item.curios.necklace.SoulBurnNecklace;
import com.redreaper.red_nether_spellbooks.item.curios.necklace.TreacherusNecklace;
import com.redreaper.red_nether_spellbooks.item.curios.necklace.WitheredConjurerNecklace;
import com.redreaper.red_nether_spellbooks.item.curios.ring.CombustionRing;
import com.redreaper.red_nether_spellbooks.item.curios.ring.HauntingRing;
import com.redreaper.red_nether_spellbooks.item.curios.ring.SpellPowerRing;
import com.redreaper.red_nether_spellbooks.item.curios.spellbooks.BansheeSpellBookIte;
import com.redreaper.red_nether_spellbooks.item.curios.spellbooks.PiglinSpellBookItem;
import com.redreaper.red_nether_spellbooks.item.curios.spellbooks.TreacherousSpellBookItem;
import io.redspace.ironsspellbooks.api.item.weapons.ExtendedSwordItem;
import io.redspace.ironsspellbooks.item.weapons.StaffItem;
import net.jadenxgamer.netherexp.core.item.ShotgunShellItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Collection;
import java.util.function.Supplier;

public class ModItems {
    public static final DeferredRegister.Items ITEMS= DeferredRegister.createItems(RedsNetherSpellbooks.MOD_ID);

    public static final Supplier<Item> ARCANE_SHELL = ITEMS.register("arcane_shotgun_shell", () ->
            new ShotgunShellItem(ArcanePellet.class, new Item.Properties()));
    public static final Supplier<Item> BLOOD_SHELL = ITEMS.register("blood_shotgun_shell", () ->
            new ShotgunShellItem(BloodPellet.class, new Item.Properties()));

    public static final Supplier<Item> FIREBOLT_SHELL = ITEMS.register("firebolt_shotgun_shell", () ->
            new ShotgunShellItem(FireboltPellet.class, new Item.Properties()));

    public static final DeferredHolder<Item, Item> PIGLIN_SPELL_BOOK = ITEMS.register("piglin_spell_book",
            PiglinSpellBookItem::new);
    public static final DeferredHolder<Item, Item> BANSHEE_SPELL_BOOK = ITEMS.register("banshee_spell_book",
            BansheeSpellBookIte::new);
    public static final DeferredHolder<Item, Item> TREACHEROUS_SPELL_BOOK = ITEMS.register("treacherous_ritual_spell_book",
            TreacherousSpellBookItem::new);

    public static final DeferredHolder<Item, Item> SORCERER_STAFF = ITEMS.register("sorcerer_cane",
            (properties) -> new StaffItem(new Item.Properties().stacksTo(1).fireResistant().attributes(ExtendedSwordItem.createAttributes(ModStaffTier.SORCERER))));


    public static final DeferredHolder<Item, Item> SPELL_POWER_RING = ITEMS.register("spell_power_ring",
            SpellPowerRing::new);
    public static final DeferredHolder<Item, Item> COMBUSTION_RING = ITEMS.register("combustion_ring",
            CombustionRing::new);
    public static final DeferredHolder<Item, Item> HAUNTING_RING = ITEMS.register("haunting_ring",
            HauntingRing::new);

    public static final DeferredHolder<Item, Item> QUARTZ_PURITY_CHARM = ITEMS.register("quartz_purity_charm",
            QuartzNecklace::new);

    public static final DeferredHolder<Item, Item> SOUL_BURN_NECKLACE = ITEMS.register("soul_burn_talisman",
            SoulBurnNecklace::new);
    public static final DeferredHolder<Item, Item> TREACHEROUS_NECKLACE = ITEMS.register("treacherous_talisman",
            TreacherusNecklace::new);

    public static final DeferredHolder<Item, Item> WITHERED_CONJURERS_TALISMAN = ITEMS.register("withered_conjurers_talisman",
            WitheredConjurerNecklace::new);

    public static Collection<DeferredHolder<Item, ? extends Item>> getIronsItems() {
        return ITEMS.getEntries();
    }

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
