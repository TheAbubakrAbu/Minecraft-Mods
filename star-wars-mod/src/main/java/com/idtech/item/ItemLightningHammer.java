/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemSword;

public class ItemLightningHammer
extends ItemSword {
    public final String name = "LightningHammer";

    public ItemLightningHammer(Item.ToolMaterial toolMaterial) {
        super(toolMaterial);
        this.setUnlocalizedName("examplemod_LightningHammer");
        this.setCreativeTab(CreativeTabs.tabCombat);
    }
}

