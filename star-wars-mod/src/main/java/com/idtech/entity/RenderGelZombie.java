/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderGelZombie
extends RenderBiped {
    public RenderGelZombie(ModelBiped model, float scale) {
        super(Minecraft.getMinecraft().getRenderManager(), model, scale);
    }

    protected ResourceLocation getEntityTexture(Entity entity) {
        return new ResourceLocation("examplemod", "textures/entity/custom_biped.png");
    }
}

