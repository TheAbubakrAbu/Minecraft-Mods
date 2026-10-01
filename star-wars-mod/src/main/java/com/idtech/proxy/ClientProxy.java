/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.proxy;

import com.idtech.entity.EntityGelZombie;
import com.idtech.entity.RenderGelZombie;
import com.idtech.proxy.CommonProxy;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelZombie;
import net.minecraft.client.renderer.entity.Render;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

public class ClientProxy
extends CommonProxy {
    @Override
    public void registerEntityRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(EntityGelZombie.class, (Render)new RenderGelZombie((ModelBiped)new ModelZombie(), 0.5f));
    }
}

