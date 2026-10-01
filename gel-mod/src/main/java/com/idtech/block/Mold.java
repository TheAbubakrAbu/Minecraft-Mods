/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.block;

import com.idtech.block.QuickBlock;
import net.minecraft.util.math.BlockPos;

public class Mold
extends QuickBlock {
    public Mold() {
        this.name = "Mold";
        this.texture = "creepingmold";
        this.setTickRandomly(true);
    }

    @Override
    public void onRandomTick() {
        BlockPos neighbor = this.findNeighborBlock();
        this.cloneAt(neighbor);
        this.setHarvestLevel("shovel", 0);
        this.setHardness(5.0f);
        this.setLightLevel(0.5f);
    }
}

