/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.block;

import com.idtech.block.QuickBlock;
import net.minecraft.init.Items;

public class HotCoals
extends QuickBlock {
    public HotCoals() {
        this.name = "Hot Coals";
        this.texture = "hotcoals";
        this.itemDropped = Items.COAL;
        this.setHarvestLevel("pickaxe", 0);
        this.setHardness(10.0f);
        this.setLightLevel(5.0f);
    }
}

