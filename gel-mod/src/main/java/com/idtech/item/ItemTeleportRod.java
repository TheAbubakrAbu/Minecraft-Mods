/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import com.idtech.item.QuickItem;
import net.minecraft.entity.Entity;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;

public class ItemTeleportRod
extends QuickItem {
    public ItemTeleportRod() {
        this.name = "Teleporter";
        this.texture = "teleportrod";
    }

    @Override
    public void onRightClick() {
        BlockPos block = this.findBlockAtCursor(100.0f);
        this.moveToBlock(block);
        this.playSound(SoundEvents.ENTITY_ENDERPEARL_THROW);
        this.spawnParticles((Entity)this.player, EnumParticleTypes.ENCHANTMENT_TABLE, 500);
    }
}

