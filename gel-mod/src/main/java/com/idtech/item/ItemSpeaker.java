/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import com.idtech.SoundHelper;
import com.idtech.item.QuickItem;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.SoundEvent;

public class ItemSpeaker
extends QuickItem {
    int i = 0;

    public ItemSpeaker() {
        this.name = "Speaker";
        this.tab = CreativeTabs.MISC;
        this.texture = "speaker";
        this.type = QuickItem.ItemType.HandHeld;
    }

    @Override
    public void onRightClick() {
        SoundEvent sound = SoundHelper.soundEvents[this.i];
        String soundName = SoundHelper.soundStrings[this.i];
        this.playSound(sound);
        this.displayMessage(soundName);
        if (!this.world.isRemote) {
            ++this.i;
            this.i %= SoundHelper.soundEvents.length;
        }
    }
}

