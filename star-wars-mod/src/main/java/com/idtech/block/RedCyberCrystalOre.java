/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.block;

import com.idtech.item.ItemMod;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class RedCyberCrystalOre
extends Block {
    public static final String name = "ItemRedCyberCrystal";

    public RedCyberCrystalOre() {
        super(Material.rock);
        this.setUnlocalizedName("examplemod_ItemRedCyberCrystal");
        this.setCreativeTab(CreativeTabs.tabBlock);
        this.setHardness(16.0f);
        this.setResistance(20.0f);
    }

    public Item getItemDropped(IBlockState arg0, Random arg1, int arg2) {
        return ItemMod.ItemRedCyberCrystal;
    }

    public int quantityDropped(Random arg0) {
        return super.quantityDropped(arg0);
    }
}

