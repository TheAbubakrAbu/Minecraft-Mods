/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.block;

import com.idtech.block.QuickBlock;
import net.minecraft.creativetab.CreativeTabs;

public class BlockRubber
extends QuickBlock {
    public BlockRubber() {
        this.name = "Trampoline Block";
        this.texture = "rubber";
        this.tab = CreativeTabs.BUILDING_BLOCKS;
    }

    @Override
    public void onEntityWalk() {
        this.entity.motionY += 1.0;
        this.setHarvestLevel("pickaxe", 0);
        this.setHardness(10.0f);
        this.setLightLevel(0.5f);
    }
}

