/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import com.idtech.item.QuickItem;
import net.minecraft.init.SoundEvents;

public class ItemSqueakyBall
extends QuickItem {
    public ItemSqueakyBall() {
        this.name = "Mr. Squeakers";
        this.texture = "squeakyball";
    }

    @Override
    public void onRightClick() {
        this.displayMessage("Squeak!");
        this.playSound(SoundEvents.ENTITY_BAT_AMBIENT);
    }
}

