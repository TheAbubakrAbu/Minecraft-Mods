/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import com.idtech.item.QuickItem;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;

public class ItemStructureGel
extends QuickItem {
    public ItemStructureGel() {
        this.name = "Ketchup";
        this.texture = "fancysauce";
        this.tab = CreativeTabs.FOOD;
    }

    @Override
    public void onRightClick() {
        this.spawnParticles((Entity)this.player, EnumParticleTypes.REDSTONE, 100);
        this.player.heal(10.0f);
    }
}

