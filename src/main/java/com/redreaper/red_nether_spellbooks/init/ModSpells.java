package com.redreaper.red_nether_spellbooks.init;

import com.redreaper.red_nether_spellbooks.RedsNetherSpellbooks;
import com.redreaper.red_nether_spellbooks.spells.blood.TreacherousFireboltSpell;
import com.redreaper.red_nether_spellbooks.spells.fire.*;
import com.redreaper.red_nether_spellbooks.spells.ice.BlackIcicleSpell;
import com.redreaper.red_nether_spellbooks.spells.ice.EbonyShatterSpell;
import com.redreaper.red_nether_spellbooks.spells.necro.*;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static io.redspace.ironsspellbooks.api.registry.SpellRegistry.SPELL_REGISTRY_KEY;

public class ModSpells {
    public static final DeferredRegister<AbstractSpell> SPELLS = DeferredRegister.create(SPELL_REGISTRY_KEY, RedsNetherSpellbooks.MOD_ID);


    public static Supplier<AbstractSpell> registerSpell(AbstractSpell spell) {
        return SPELLS.register(spell.getSpellName(), () -> spell);
    }

    public static final Supplier<AbstractSpell> TREACHEROUS_FIREBOLT = registerSpell(new TreacherousFireboltSpell());

    public static final Supplier<AbstractSpell> STRIDER_ASPECT = registerSpell(new StriderAspectSpell());
    public static final Supplier<AbstractSpell> IGNITE = registerSpell(new IgniteSpell());
    public static final Supplier<AbstractSpell> MAGMA_RICOCHET = registerSpell(new MagmaRicochetSpell());
    public static final Supplier<AbstractSpell> PYROCLAST_DAGGERS = registerSpell(new PyroclastDaggersSpell());
    public static final Supplier<AbstractSpell> SUMMON_BLAZE = registerSpell(new SummonBlazesSpell());

    public static final Supplier<AbstractSpell> BLACK_ICICLE = registerSpell(new BlackIcicleSpell());
    public static final Supplier<AbstractSpell> EBONY_SHATTER = registerSpell(new EbonyShatterSpell());

    public static final Supplier<AbstractSpell> ECTO_BOMB = registerSpell(new EctoBombSpell());
    public static final Supplier<AbstractSpell> PHASMO_BOLT = registerSpell(new PhasmoBoltSpell());
    public static final Supplier<AbstractSpell> PHASMO_FORM = registerSpell(new PhasmoFormSPell());
    public static final Supplier<AbstractSpell> SOUL_FIREBOLT = registerSpell(new SoulFireboltSpell());
    public static final Supplier<AbstractSpell> SOULFIRE_RAY = registerSpell(new SoulFireRaySpell());
    public static final Supplier<AbstractSpell> SUMMON_BANSHEE = registerSpell(new SummonBansheeSpell());
    public static final Supplier<AbstractSpell> SUMMON_VESSEL = registerSpell(new SummonVesselSpell());
    public static final Supplier<AbstractSpell> WRAITHING_WOUNDS = registerSpell(new WraithingWoundsSpell());

    public static void register(IEventBus eventBus)
    {
        SPELLS.register(eventBus);
    }
}
