/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import com.idtech.item.ItemMod;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemPickaxe;

public class ItemGelPickaxe
extends ItemPickaxe {
    public static final String name = "Gel Pickaxe";

    protected ItemGelPickaxe() {
        super(ItemMod.GEL);
        this.setUnlocalizedName("examplemod_Gel Pickaxe");
        this.setCreativeTab(CreativeTabs.TOOLS);
    }
}

