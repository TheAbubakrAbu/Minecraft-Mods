/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.recipe;

import com.idtech.block.QuickBlock;
import com.idtech.item.QuickItem;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class RecipeMod {
    public static void init() {
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack((Block)QuickBlock.getBlock("Hot Coals")), (Object[])new Object[]{Blocks.COAL_BLOCK, Blocks.TORCH});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack((Item)QuickItem.getItem("Ketchup")), (Object[])new Object[]{" x ", " y ", " z ", Character.valueOf('x'), Items.APPLE, Character.valueOf('y'), Items.POTATO, Character.valueOf('z'), Items.GLASS_BOTTLE});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack((Item)QuickItem.getItem("Thor's Hammer")), (Object[])new Object[]{"zxz", " y ", " y ", Character.valueOf('x'), Items.REPEATER, Character.valueOf('y'), Items.IRON_INGOT, Character.valueOf('z'), Items.NETHER_STAR});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack((Item)QuickItem.getItem("Teleporter")), (Object[])new Object[]{"xxx", " y ", " y ", Character.valueOf('x'), new ItemStack(Items.ENDER_PEARL), Character.valueOf('y'), Items.STICK});
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack((Item)QuickItem.getItem("Mr. Squeaks")), (Object[])new Object[]{Items.GOLD_INGOT, Items.SLIME_BALL});
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack((Block)QuickBlock.getBlock("Bread Deposit")), (Object[])new Object[]{Blocks.STONE, Items.BREAD});
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack((Block)QuickBlock.getBlock("Trampoline Block")), (Object[])new Object[]{Blocks.SLIME_BLOCK, Items.MILK_BUCKET, Blocks.RED_FLOWER});
        GameRegistry.addSmelting((ItemStack)new ItemStack(Blocks.COAL_BLOCK), (ItemStack)new ItemStack((Block)QuickBlock.getBlock("Hot Coals"), 2), (float)0.1f);
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack((Item)QuickItem.getItem("The Sacred Mug")), (Object[])new Object[]{" x ", " x ", " y ", Character.valueOf('x'), Items.POTIONITEM, Character.valueOf('y'), Items.GLASS_BOTTLE});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack((Item)QuickItem.getItem("The Sacred Mug")), (Object[])new Object[]{" x ", " x ", " y ", Character.valueOf('x'), Items.POTIONITEM, Character.valueOf('y'), Items.GLASS_BOTTLE});
    }
}

