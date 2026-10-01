/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import com.idtech.item.ItemMod;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemSword;

public class ItemGelSword
extends ItemSword {
    public static final String name = "Gel Sword";

    protected ItemGelSword() {
        super(ItemMod.GELI);
        this.setUnlocalizedName("examplemod_Gel Sword");
        this.setCreativeTab(CreativeTabs.COMBAT);
    }
}

