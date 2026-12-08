package com.redreaper.red_nether_spellbooks.events;

import com.redreaper.red_nether_spellbooks.RedsNetherSpellbooks;
import com.redreaper.red_nether_spellbooks.init.ModItems;
import com.redreaper.red_nether_spellbooks.init.ModMobEffects;
import com.redreaper.red_nether_spellbooks.item.curios.necklace.SoulBurnNecklace;
import com.redreaper.red_nether_spellbooks.item.curios.necklace.TreacherusNecklace;
import com.redreaper.red_nether_spellbooks.item.curios.necklace.WitheredConjurerNecklace;
import com.redreaper.red_nether_spellbooks.item.curios.spellbooks.PiglinSpellBookItem;
import io.redspace.ironsspellbooks.api.events.SpellOnCastEvent;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.damage.ISSDamageTypes;
import io.redspace.ironsspellbooks.damage.SpellDamageSource;
import io.redspace.ironsspellbooks.entity.mobs.IMagicSummon;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import net.acetheeldritchking.aces_spell_utils.utils.ASUtils;
import net.jadenxgamer.netherexp.registry.JNEAttachmentTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber
public class ServerEvents {

    @SubscribeEvent
    public static void increaseDamage(LivingIncomingDamageEvent event) {
        var sourceEntity = event.getSource().getEntity();
        var target = event.getEntity();
        var projectile = event.getSource().getDirectEntity();

        // Curios
        if (sourceEntity != null) {
            if (sourceEntity instanceof IMagicSummon summon && summon.getSummoner() instanceof Player summoner) {
                if (ASUtils.hasCurio(summoner, ModItems.WITHERED_CONJURERS_TALISMAN.get()) && (!summoner.getCooldowns().isOnCooldown(ModItems.WITHERED_CONJURERS_TALISMAN.get()))) {
                    Utils.addEffectStack(target, MobEffects.WITHER, 4, 5 * 20);
                    summoner.getCooldowns().addCooldown(ModItems.WITHERED_CONJURERS_TALISMAN.get(), WitheredConjurerNecklace.COOLDOWN);
                }
            }

            if (sourceEntity instanceof Player player) {

                // Treacherous Necklace - Entities with lower 50% of their health receive double(? damage
                if (ASUtils.hasCurio(player, ModItems.TREACHEROUS_NECKLACE.get()) && (!player.getCooldowns().isOnCooldown(ModItems.TREACHEROUS_NECKLACE.get()))) {
                    final float MAX_HEALTH = target.getMaxHealth();
                    float baseHealth = target.getHealth();
                    double percent = (baseHealth / MAX_HEALTH) * 100;
                    if (percent < 50) {
                        if (event.getSource().is(ISSDamageTypes.FIRE_MAGIC)) {
                            target.setData(JNEAttachmentTypes.LAST_FIRE.get(), ResourceLocation.parse("netherexp:treacherous_fire"));
                            event.setAmount(event.getAmount() * 2);
                            player.getCooldowns().addCooldown(ModItems.TREACHEROUS_NECKLACE.get(), TreacherusNecklace.COOLDOWN);
                        }
                    }
                }

                if (ASUtils.hasCurio(player, ModItems.PIGLIN_SPELL_BOOK.get())) {
                    if (event.getSource() instanceof SpellDamageSource) {
                        event.setAmount(event.getAmount() * 1.5f);
                    }
                }

                    if (ASUtils.hasCurio(player, ModItems.SOUL_BURN_NECKLACE.get()) && (!player.getCooldowns().isOnCooldown(ModItems.SOUL_BURN_NECKLACE.get()))) {
                    if (event.getSource().is(ISSDamageTypes.FIRE_MAGIC)) {
                        target.setData(JNEAttachmentTypes.LAST_FIRE.get(), ResourceLocation.parse("minecraft:soul_fire"));
                        Utils.addEffectStack(target, MobEffectRegistry.SOUL_BURN, 10, 30 * 20);
                        player.getCooldowns().addCooldown(ModItems.SOUL_BURN_NECKLACE.get(), SoulBurnNecklace.COOLDOWN);
                    }
                }

            }
        }
    }

    public static boolean isPhasing(Player player) {
        return player.hasEffect(ModMobEffects.PHASMO_FORM);
    }

    private static final String ACTIVE_TAG = RedsNetherSpellbooks.MOD_ID + "_phasing";

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        boolean server = !player.level().isClientSide;

        if (isPhasing(player)) {
            player.noPhysics = true;
            if (server) player.getPersistentData().putBoolean(ACTIVE_TAG, true);
        } else if (server && player.getPersistentData().getBoolean(ACTIVE_TAG)) {
            player.getPersistentData().remove(ACTIVE_TAG);
        }
    }

    @SubscribeEvent
    public static void onCast(SpellOnCastEvent event)
    {
        var originalManaCost = event.getOriginalManaCost();
        var spell = SpellRegistry.getSpell(event.getSpellId());
        var caster = event.getEntity();


        var CURIOS = ((PiglinSpellBookItem) ModItems.PIGLIN_SPELL_BOOK.get());
        if (CURIOS.isEquippedBy(caster))
        {
                int newManaCost = (int) (originalManaCost * 1.5f);
                event.setManaCost(newManaCost);
        }
    }

}
