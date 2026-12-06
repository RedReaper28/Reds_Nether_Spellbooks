package com.redreaper.red_nether_spellbooks.init;

import com.redreaper.red_nether_spellbooks.RedsNetherSpellbooks;
import com.redreaper.red_nether_spellbooks.entity.living.soul_keeper.SoulKeeperEntity;
import com.redreaper.red_nether_spellbooks.entity.living.summon.*;
import com.redreaper.red_nether_spellbooks.entity.pellets.arcane_shotgun_pellet.ArcanePellet;
import com.redreaper.red_nether_spellbooks.entity.pellets.blood_shotgun_pellet.BloodPellet;
import com.redreaper.red_nether_spellbooks.entity.spells.banshee_shot.ExtendedWillOWisp;
import com.redreaper.red_nether_spellbooks.entity.spells.black_icicle.ExtendedBlackIcicle;
import com.redreaper.red_nether_spellbooks.entity.spells.ebony_shatter.EbonyShatterEntity;
import com.redreaper.red_nether_spellbooks.entity.spells.ecto_bomb.SoulBomb;
import com.redreaper.red_nether_spellbooks.entity.spells.ecto_bomb.SoulField;
import com.redreaper.red_nether_spellbooks.entity.pellets.firebolt_shotgun_pellet.FireboltPellet;
import com.redreaper.red_nether_spellbooks.entity.spells.magma_ricochet.MagmaCreamBallProjectile;
import com.redreaper.red_nether_spellbooks.entity.spells.phantasm_bolt.PhasmoBoltEntity;
import com.redreaper.red_nether_spellbooks.entity.spells.pyroclast_daggers.PyroclastDaggerProjectile;
import com.redreaper.red_nether_spellbooks.entity.spells.soul_firebolt.SoulFireboltProjectile;
import com.redreaper.red_nether_spellbooks.entity.spells.treacherou_firebolt.TreacherousFireboltProjectile;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static net.minecraft.core.registries.Registries.ENTITY_TYPE;

public class ModEntities {
    private static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ENTITY_TYPE, RedsNetherSpellbooks.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<ArcanePellet>> ARCANE_PELLET =
            ENTITIES.register("arcane_pellet", () -> EntityType.Builder.<ArcanePellet>of(ArcanePellet::new, MobCategory.MISC).fireImmune()
                    .sized(0.7F, 0.6F).eyeHeight(0.3F)
                    .clientTrackingRange(8)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "arcane_pellet").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<BloodPellet>> BLOOD_PELLET =
            ENTITIES.register("blood_pellet", () -> EntityType.Builder.<BloodPellet>of(BloodPellet::new, MobCategory.MISC).fireImmune()
                    .sized(0.7F, 0.6F).eyeHeight(0.3F)
                    .clientTrackingRange(8)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "blood_pellet").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<FireboltPellet>> FIREBOLT_PELLET =
            ENTITIES.register("firebolt_pellet", () -> EntityType.Builder.<FireboltPellet>of(FireboltPellet::new, MobCategory.MISC).fireImmune()
                    .sized(0.7F, 0.6F).eyeHeight(0.3F)
                    .clientTrackingRange(8)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "firebolt_pellet").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<TreacherousFireboltProjectile>> TREACHEROUS_FIREBOLT_PROJECTILE =
            ENTITIES.register("treacherous_firebolt", () -> EntityType.Builder.<TreacherousFireboltProjectile>of(TreacherousFireboltProjectile::new, MobCategory.MISC)
                    .sized(.5f, .5f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "treacherous_firebolt").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<SoulFireboltProjectile>> SOUL_FIREBOLT_PROJECTILE =
            ENTITIES.register("soul_firebolt", () -> EntityType.Builder.<SoulFireboltProjectile>of(SoulFireboltProjectile::new, MobCategory.MISC)
                    .sized(.5f, .5f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "soul_firebolt").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<SoulBomb>> ECTO_BOMB =
            ENTITIES.register("ecto_bomb", () -> EntityType.Builder.<SoulBomb>of(SoulBomb::new, MobCategory.MISC)
                    .sized(0.75F, 0.75F)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "ecto_bomb").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<SoulField>> SOUL_FIELD =
            ENTITIES.register("soul_field", () -> EntityType.Builder.<SoulField>of(SoulField::new, MobCategory.MISC)
                    .sized(4f, 1.2f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "soul_field").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<PhasmoBoltEntity>> PHASMO_BOLT =
            ENTITIES.register("phasmo_bolt", () -> EntityType.Builder.<PhasmoBoltEntity>of(PhasmoBoltEntity::new, MobCategory.MISC)
                    .sized(.8f, .8f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "phasmo_bolt").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<MagmaCreamBallProjectile>> MAGMA_CREAM_BALL =
            ENTITIES.register("magma_cream_ball", () -> EntityType.Builder.<MagmaCreamBallProjectile>of(MagmaCreamBallProjectile::new, MobCategory.MISC)
                    .sized(.5f, .5f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "magma_cream_ball").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<PyroclastDaggerProjectile>> PYROCLAST_DAGGER =
            ENTITIES.register("pyroclast_dagger", () -> EntityType.Builder.<PyroclastDaggerProjectile>of(PyroclastDaggerProjectile::new, MobCategory.MISC)
                    .sized(.5f, .5f)
                    .clientTrackingRange(4)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "pyroclast_dagger").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<EbonyShatterEntity>>EBONY_SHATTER =
            ENTITIES.register("ebony_shatter", () -> EntityType.Builder.<EbonyShatterEntity>of(EbonyShatterEntity::new, MobCategory.MISC)
                    .sized(1.5f, 1)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "ebony_shatter").toString()));


    public static final DeferredHolder<EntityType<?>, EntityType<ExtendedWillOWisp>> EXTENDED_WILL_O_WISP  =
            ENTITIES.register("extended_will_o_wisp", () -> EntityType.Builder.<ExtendedWillOWisp>of(ExtendedWillOWisp::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(8)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "extended_will_o_wisp").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<ExtendedBlackIcicle>> EXTENDED_BLACK_ICICLE  =
            ENTITIES.register("extended_black_icicle", () -> EntityType.Builder.<ExtendedBlackIcicle>of(ExtendedBlackIcicle::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "extended_black_icicle").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<SummonedBlazeEntity>> SUMMONED_BLAZE =
            ENTITIES.register("summoned_blaze", () -> EntityType.Builder.<SummonedBlazeEntity>of(SummonedBlazeEntity::new, MobCategory.MONSTER).
                    sized(1.4F, 1.9F).eyeHeight(1.45F).fireImmune()
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "summoned_blaze").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<SummonedVesselEntity>> SUMMONED_VESSEL =
            ENTITIES.register("summoned_vessel", () -> EntityType.Builder.<SummonedVesselEntity>of(SummonedVesselEntity::new, MobCategory.MONSTER).
                    sized(0.8f, 2.6f).fireImmune()
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "summoned_vessel").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<SummonedBansheeEntity>> SUMMONED_BANSHEE =
            ENTITIES.register("summoned_banshee", () -> EntityType.Builder.<SummonedBansheeEntity>of(SummonedBansheeEntity::new, MobCategory.MONSTER).
                    sized(1.25f, 2.375f).fireImmune()
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "summoned_banshee").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<SoulKeeperEntity>> SOUL_KEEPER =
            ENTITIES.register("soul_keeper", () -> EntityType.Builder.<SoulKeeperEntity>of(SoulKeeperEntity::new, MobCategory.MONSTER)
                    .sized(.85f, 2.3f)
                    .clientTrackingRange(64)
                    .eyeHeight(2.3f)
                    .build(ResourceLocation.fromNamespaceAndPath(RedsNetherSpellbooks.MOD_ID, "soul_keeper").toString()));


    public static void register(IEventBus eventBus)
    {
        ENTITIES.register(eventBus);
    }

}
