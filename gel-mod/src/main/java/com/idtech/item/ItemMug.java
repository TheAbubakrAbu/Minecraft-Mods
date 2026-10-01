/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;

public class ItemMug
extends ItemFood {
    public final String name = "The Sacred Mug";
    protected World world;
    protected EntityPlayer player;
    protected EnumHand hand;

    public ItemMug(int amount, float saturation, boolean isWolfFood) {
        super(amount, saturation, isWolfFood);
        this.setUnlocalizedName("examplemod_The Sacred Mug");
        this.setCreativeTab(CreativeTabs.FOOD);
        this.setAlwaysEdible();
    }

    protected void onFoodEaten(ItemStack stack, World worldIn, EntityPlayer player) {
        super.onFoodEaten(stack, worldIn, player);
        player.heal(player.getMaxHealth());
        this.world = player.world;
        this.spawnParticles((Entity)player, EnumParticleTypes.DRAGON_BREATH, 10);
    }

    protected void playSound(SoundEvent sound) {
        this.world.playSound((EntityPlayer)null, this.player.posX, this.player.posY, this.player.posZ, sound, SoundCategory.NEUTRAL, 0.5f, 0.4f / (itemRand.nextFloat() * 0.4f + 0.8f));
    }

    protected void spawnParticles(Entity target, EnumParticleTypes type, int intensity) {
        for (int i = 0; i < intensity; ++i) {
            double x = target.posX + (Math.random() - 0.5) * (double)target.width;
            double y = target.posY + Math.random() * (double)target.height - target.getYOffset();
            double z = target.posZ + (Math.random() - 0.5) * (double)target.width;
            this.world.spawnParticle(type, x, y, z, 0.0, 0.0, 0.0, new int[0]);
        }
    }
}

