/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.block;

import com.idtech.block.QuickBlock;
import net.minecraft.init.Items;

public class BlockBreadDeposit
extends QuickBlock {
    public BlockBreadDeposit() {
        this.name = "Bread Deposit";
        this.texture = "bread";
        this.itemDropped = Items.BREAD;
    }
}

