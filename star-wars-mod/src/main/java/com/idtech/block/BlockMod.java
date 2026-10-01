/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.block;

import com.idtech.block.BlockHotCoals;
import com.idtech.block.RedCyberCrystalOre;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;

public class BlockMod {
    public static BlockHotCoals blockHotCoals;
    public static RedCyberCrystalOre RedCyberCrystalOre;

    public static void preInit() {
        blockHotCoals = new BlockHotCoals();
        GameRegistry.registerBlock((Block)blockHotCoals, (String)"HotCoals");
        RedCyberCrystalOre = new RedCyberCrystalOre();
        GameRegistry.registerBlock((Block)RedCyberCrystalOre, (String)"ItemRedCyberCrystal");
    }

    public static void init() {
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            RenderItem renderItem = Minecraft.getMinecraft().getRenderItem();
            renderItem.getItemModelMesher().register(Item.getItemFromBlock((Block)blockHotCoals), 0, new ModelResourceLocation("examplemod" + ":" + "HotCoals", "inventory"));
            renderItem.getItemModelMesher().register(Item.getItemFromBlock((Block)RedCyberCrystalOre), 0, new ModelResourceLocation("examplemod" + ":" + "ItemRedCyberCrystal", "inventory"));
        }
    }
}

