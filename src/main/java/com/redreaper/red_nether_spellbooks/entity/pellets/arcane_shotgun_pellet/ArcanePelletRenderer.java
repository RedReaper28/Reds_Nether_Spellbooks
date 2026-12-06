package com.redreaper.red_nether_spellbooks.entity.pellets.arcane_shotgun_pellet;

import com.redreaper.red_nether_spellbooks.RedsNetherSpellbooks;
import com.redreaper.red_nether_spellbooks.entity.pellets.firebolt_shotgun_pellet.FireboltPellet;
import net.jadenxgamer.netherexp.client.rendering.entity.PelletRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class ArcanePelletRenderer extends PelletRenderer<ArcanePellet> {

    public ArcanePelletRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(ArcanePellet entity) {
        return RedsNetherSpellbooks.id("textures/entity/spell/arcane_pellet.png");
    }
}
