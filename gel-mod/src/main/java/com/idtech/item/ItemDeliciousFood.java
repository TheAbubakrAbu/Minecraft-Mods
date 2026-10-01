/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemDeliciousFood
extends ItemFood {
    public final String name = "Blapple";

    public ItemDeliciousFood(int amount, float saturation, boolean isWolfFood) {
        super(amount, saturation, isWolfFood);
        this.setUnlocalizedName("examplemod_Blapple");
        this.setCreativeTab(CreativeTabs.FOOD);
        this.setAlwaysEdible();
    }

    protected void onFoodEaten(ItemStack stack, World worldIn, EntityPlayer player) {
        super.onFoodEaten(stack, worldIn, player);
        player.addPotionEffect(new PotionEffect(Potion.getPotionFromResourceLocation((String)"Regeneration"), 10000, 5));
        player.addPotionEffect(new PotionEffect(Potion.getPotionFromResourceLocation((String)"Strength"), 10000, 5));
        player.addPotionEffect(new PotionEffect(Potion.getPotionFromResourceLocation((String)"Absorption"), 10000, 5));
        player.addPotionEffect(new PotionEffect(Potion.getPotionFromResourceLocation((String)"Resistance"), 10000, 3));
        player.addPotionEffect(new PotionEffect(Potion.getPotionFromResourceLocation((String)"Fire_Resistance"), 10000, 5));
        player.addPotionEffect(new PotionEffect(Potion.getPotionFromResourceLocation((String)"Speed"), 10000, 5));
    }
}

