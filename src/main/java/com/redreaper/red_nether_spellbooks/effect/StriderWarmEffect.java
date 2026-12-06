package com.redreaper.red_nether_spellbooks.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class StriderWarmEffect extends MobEffect {
    public static final float SPEED = .025f;
    public static final float HEALING = .025f;

    public StriderWarmEffect(MobEffectCategory pCategory, int pColor) {
        super(pCategory, pColor);
    }
}
