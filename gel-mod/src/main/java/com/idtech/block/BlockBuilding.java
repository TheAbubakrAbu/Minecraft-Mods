/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.block;

import com.idtech.block.QuickBlock;
import com.idtech.item.QuickItem;

public class BlockBuilding
extends QuickBlock {
    public BlockBuilding() {
        this.name = "Gel Ore";
        this.texture = "castlewall";
        this.itemDropped = QuickItem.getItem("Gel Ingot");
        this.setHarvestLevel("pickaxe", 0);
        this.setHardness(20.0f);
        this.setLightLevel(10.0f);
    }
}

