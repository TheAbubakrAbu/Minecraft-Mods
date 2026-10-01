/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;

public class RedCyberCrystalOre
extends Block {
    public final String name = "ItemRedCyberCrystal";

    public RedCyberCrystalOre() {
        super(Material.rock);
        this.setUnlocalizedName("examplemod_ItemRedCyberCrystal");
        this.setCreativeTab(CreativeTabs.tabMaterials);
    }
}

