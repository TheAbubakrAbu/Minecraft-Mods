/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.proxy;

import com.idtech.proxy.CommonProxy;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;

public class ClientProxy
extends CommonProxy {
    @Override
    public void registerEntityRenderers() {
    }

    @Override
    public void registerItemInventoryRender(Item item, String itemName) {
        RenderItem renderItem = Minecraft.getMinecraft().getRenderItem();
        renderItem.getItemModelMesher().register(item, 0, new ModelResourceLocation("examplemod" + ":" + itemName, "inventory"));
    }

    @Override
    public void registerBlockInventoryRender(Block block, String blockName) {
        RenderItem renderItem = Minecraft.getMinecraft().getRenderItem();
        renderItem.getItemModelMesher().register(Item.getItemFromBlock((Block)block), 0, new ModelResourceLocation("examplemod" + ":" + blockName, "inventory"));
    }
}

