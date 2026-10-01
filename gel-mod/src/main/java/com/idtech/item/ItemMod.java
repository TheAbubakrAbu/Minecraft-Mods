/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import com.idtech.BaseMod;
import com.idtech.item.ItemCustumArmor;
import com.idtech.item.ItemDeliciousFood;
import com.idtech.item.ItemFireSword;
import com.idtech.item.ItemGelPickaxe;
import com.idtech.item.ItemGelSword;
import com.idtech.item.ItemLightningHammer;
import com.idtech.item.ItemMug;
import com.idtech.item.QuickItem;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.IForgeRegistryEntry;

public class ItemMod {
    public static Item.ToolMaterial GEL;
    public static Item.ToolMaterial GELY;
    public static Item.ToolMaterial GELI;
    public static Item.ToolMaterial FIRE;
    public static ItemCustumArmor customhelm;
    public static ItemCustumArmor customchest;
    public static ItemCustumArmor customleggings;
    public static ItemCustumArmor customboots;
    public static ItemArmor.ArmorMaterial customArmorMaterial;
    public static ItemGelPickaxe itemGelPickaxe;
    public static ItemLightningHammer itemLightningHammer;
    public static ItemGelSword itemGelSword;
    public static ItemFireSword itemFireSword;
    public static ItemDeliciousFood itemDeliciousFood;
    public static ItemMug itemMug;

    public static void preInit() {
        customArmorMaterial = EnumHelper.addArmorMaterial((String)"CUSTOM", (String)"custom_armor", (int)64, (int[])new int[]{10, 15, 10, 10}, (int)4, (SoundEvent)((SoundEvent)SoundEvent.REGISTRY.getObject((Object)new ResourceLocation("item.armor.equip_Diamond"))), (float)0.0f);
        customhelm = new ItemCustumArmor(ItemArmor.ArmorMaterial.DIAMOND, 0, EntityEquipmentSlot.HEAD, "CustomHelm");
        customchest = new ItemCustumArmor(ItemArmor.ArmorMaterial.DIAMOND, 0, EntityEquipmentSlot.CHEST, "CustomChest");
        customleggings = new ItemCustumArmor(ItemArmor.ArmorMaterial.DIAMOND, 0, EntityEquipmentSlot.LEGS, "CustomLeggings");
        customboots = new ItemCustumArmor(ItemArmor.ArmorMaterial.DIAMOND, 0, EntityEquipmentSlot.FEET, "CustomBoots");
        GEL = EnumHelper.addToolMaterial((String)"GEL", (int)3, (int)5000, (float)200.0f, (float)7.0f, (int)3);
        GELY = EnumHelper.addToolMaterial((String)"GELY", (int)3, (int)100000, (float)100.0f, (float)11.0f, (int)11);
        GELI = EnumHelper.addToolMaterial((String)"GELI", (int)3, (int)5000, (float)100.0f, (float)16.0f, (int)11);
        FIRE = EnumHelper.addToolMaterial((String)"FIRE", (int)3, (int)2500, (float)50.0f, (float)6.0f, (int)7);
        itemGelPickaxe = new ItemGelPickaxe();
        GameRegistry.register((IForgeRegistryEntry)itemGelPickaxe.setRegistryName("Gel Pickaxe"));
        itemLightningHammer = new ItemLightningHammer();
        GameRegistry.register((IForgeRegistryEntry)itemLightningHammer.setRegistryName("Thor's Hammer"));
        itemGelSword = new ItemGelSword();
        GameRegistry.register((IForgeRegistryEntry)itemGelSword.setRegistryName("Gel Sword"));
        itemFireSword = new ItemFireSword();
        GameRegistry.register((IForgeRegistryEntry)itemFireSword.setRegistryName("Fire Sword"));
        GameRegistry.register((IForgeRegistryEntry)customhelm.setRegistryName(ItemMod.customhelm.name));
        GameRegistry.register((IForgeRegistryEntry)customchest.setRegistryName(ItemMod.customchest.name));
        GameRegistry.register((IForgeRegistryEntry)customboots.setRegistryName(ItemMod.customboots.name));
        GameRegistry.register((IForgeRegistryEntry)customleggings.setRegistryName(ItemMod.customleggings.name));
        itemDeliciousFood = new ItemDeliciousFood(10, 1.0f, true);
        itemMug = new ItemMug(20, 1.0f, false);
        GameRegistry.register((IForgeRegistryEntry)itemDeliciousFood.setRegistryName(ItemMod.itemDeliciousFood.name));
        GameRegistry.register((IForgeRegistryEntry)itemMug.setRegistryName(ItemMod.itemMug.name));
    }

    public static void init() {
        BaseMod.proxy.registerItemInventoryRender((Item)itemGelPickaxe, "Gel Pickaxe");
        BaseMod.proxy.registerItemInventoryRender((Item)itemDeliciousFood, ItemMod.itemDeliciousFood.name);
        BaseMod.proxy.registerItemInventoryRender((Item)itemMug, ItemMod.itemMug.name);
        BaseMod.proxy.registerItemInventoryRender((Item)itemLightningHammer, "Thor's Hammer");
        BaseMod.proxy.registerItemInventoryRender((Item)itemGelSword, "Gel Sword");
        BaseMod.proxy.registerItemInventoryRender((Item)itemFireSword, "Fire Sword");
        BaseMod.proxy.registerItemInventoryRender((Item)customhelm, ItemMod.customhelm.name);
        BaseMod.proxy.registerItemInventoryRender((Item)customchest, ItemMod.customchest.name);
        BaseMod.proxy.registerItemInventoryRender((Item)customleggings, ItemMod.customleggings.name);
        BaseMod.proxy.registerItemInventoryRender((Item)customboots, ItemMod.customboots.name);
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack(Item.getItemById((int)Item.getIdFromItem((Item)itemDeliciousFood))), (Object[])new Object[]{"xxx", "xyx", "xxx", Character.valueOf('x'), Items.DIAMOND, Character.valueOf('y'), Items.GOLDEN_APPLE});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack(Item.getItemById((int)Item.getIdFromItem((Item)itemMug))), (Object[])new Object[]{" x ", " x ", " y ", Character.valueOf('x'), Items.POTIONITEM, Character.valueOf('y'), Items.GLASS_BOTTLE});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack(Item.getItemById((int)Item.getIdFromItem((Item)itemGelPickaxe))), (Object[])new Object[]{"yyy", " x ", " x ", Character.valueOf('x'), Items.STICK, Character.valueOf('y'), QuickItem.getItem("Gel Ingot")});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack(Item.getItemById((int)Item.getIdFromItem((Item)itemLightningHammer))), (Object[])new Object[]{"zxz", " y ", " y ", Character.valueOf('x'), Items.REPEATER, Character.valueOf('y'), QuickItem.getItem("Gel Ingot"), Character.valueOf('z'), Items.NETHER_STAR});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack(Item.getItemById((int)Item.getIdFromItem((Item)itemGelSword))), (Object[])new Object[]{" y ", " y ", " x ", Character.valueOf('x'), Items.STICK, Character.valueOf('y'), QuickItem.getItem("Gel Ingot")});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack(Item.getItemById((int)Item.getIdFromItem((Item)itemFireSword))), (Object[])new Object[]{" y ", " y ", " x ", Character.valueOf('y'), Items.FLINT_AND_STEEL, Character.valueOf('x'), Items.STICK});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack(Item.getItemById((int)Item.getIdFromItem((Item)itemLightningHammer))), (Object[])new Object[]{"zxz", " y ", " y ", Character.valueOf('x'), Items.REPEATER, Character.valueOf('y'), QuickItem.getItem("Gel Ingot"), Character.valueOf('z'), Items.NETHER_STAR});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack(Item.getItemById((int)Item.getIdFromItem((Item)customhelm))), (Object[])new Object[]{"yyy", "y y", "   ", Character.valueOf('y'), QuickItem.getItem("Gel Ingot")});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack(Item.getItemById((int)Item.getIdFromItem((Item)customchest))), (Object[])new Object[]{"y y", "yyy", "yyy", Character.valueOf('y'), QuickItem.getItem("Gel Ingot")});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack(Item.getItemById((int)Item.getIdFromItem((Item)customleggings))), (Object[])new Object[]{"yyy", "y y", "y y", Character.valueOf('y'), QuickItem.getItem("Gel Ingot")});
        GameRegistry.addShapedRecipe((ItemStack)new ItemStack(Item.getItemById((int)Item.getIdFromItem((Item)customhelm))), (Object[])new Object[]{"   ", "y y", "y y", Character.valueOf('y'), QuickItem.getItem("Gel Ingot")});
    }
}

