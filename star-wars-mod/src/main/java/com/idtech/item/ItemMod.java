/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import com.idtech.item.ItemBlueCyberCrystal;
import com.idtech.item.ItemLightningHammer;
import com.idtech.item.ItemRedCyberCrystal;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;

public class ItemMod {
    public static ItemLightningHammer itemLightningHammer;
    public static ItemLightningHammer obisword;
    public static ItemLightningHammer VaderSword;
    public static ItemLightningHammer WinduSword;
    public static ItemLightningHammer GrevousSword;
    public static ItemLightningHammer MaulSword;
    public static ItemLightningHammer KyloSword;
    public static ItemLightningHammer GuardianSword;
    public static ItemBlueCyberCrystal ItemBlueCyberCrystal;
    public static ItemRedCyberCrystal ItemRedCyberCrystal;
    public static Item.ToolMaterial g;
    public static Item.ToolMaterial m;
    public static Item.ToolMaterial gs;
    public static Item.ToolMaterial ks;

    public static void preInit() {
        g = EnumHelper.addToolMaterial((String)"G", (int)3, (int)-1, (float)3.0f, (float)24.0f, (int)1);
        m = EnumHelper.addToolMaterial((String)"M", (int)3, (int)-1, (float)3.0f, (float)8.0f, (int)1);
        gs = EnumHelper.addToolMaterial((String)"GS", (int)3, (int)-1, (float)3.0f, (float)8.0f, (int)1);
        ks = EnumHelper.addToolMaterial((String)"KS", (int)3, (int)-1, (float)3.0f, (float)6.0f, (int)1);
        itemLightningHammer = new ItemLightningHammer(Item.ToolMaterial.EMERALD);
        ItemBlueCyberCrystal = new ItemBlueCyberCrystal(Item.ToolMaterial.EMERALD);
        ItemRedCyberCrystal = new ItemRedCyberCrystal(Item.ToolMaterial.EMERALD);
        obisword = new ItemLightningHammer(Item.ToolMaterial.EMERALD);
        obisword.setUnlocalizedName("examplemod_Obisword");
        VaderSword = new ItemLightningHammer(Item.ToolMaterial.EMERALD);
        VaderSword.setUnlocalizedName("examplemod_VaderSword");
        WinduSword = new ItemLightningHammer(Item.ToolMaterial.EMERALD);
        WinduSword.setUnlocalizedName("examplemod_WinduSword");
        GrevousSword = new ItemLightningHammer(g);
        GrevousSword.setUnlocalizedName("examplemod_GrevousSword");
        MaulSword = new ItemLightningHammer(m);
        MaulSword.setUnlocalizedName("examplemod_MaulSword");
        KyloSword = new ItemLightningHammer(ks);
        KyloSword.setUnlocalizedName("examplemod_KyloSword");
        GuardianSword = new ItemLightningHammer(gs);
        GuardianSword.setUnlocalizedName("examplemod_GuardianSword");
        GameRegistry.registerItem((Item)itemLightningHammer, (String)ItemMod.itemLightningHammer.name);
        GameRegistry.registerItem((Item)ItemBlueCyberCrystal, (String)ItemMod.ItemBlueCyberCrystal.name);
        GameRegistry.registerItem((Item)ItemRedCyberCrystal, (String)ItemMod.ItemRedCyberCrystal.name);
        GameRegistry.registerItem((Item)obisword, (String)"Obisword");
        GameRegistry.registerItem((Item)VaderSword, (String)"VaderSword");
        GameRegistry.registerItem((Item)WinduSword, (String)"WinduSword");
        GameRegistry.registerItem((Item)GrevousSword, (String)"GrevousSword");
        GameRegistry.registerItem((Item)MaulSword, (String)"MaulSword");
        GameRegistry.registerItem((Item)KyloSword, (String)"KyloSword");
        GameRegistry.registerItem((Item)GuardianSword, (String)"GuardianSword");
    }

    public static void init() {
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            RenderItem renderItem = Minecraft.getMinecraft().getRenderItem();
            renderItem.getItemModelMesher().register((Item)ItemBlueCyberCrystal, 0, new ModelResourceLocation("examplemod" + ":" + ItemMod.ItemBlueCyberCrystal.name, "inventory"));
            renderItem.getItemModelMesher().register((Item)ItemRedCyberCrystal, 0, new ModelResourceLocation("examplemod" + ":" + ItemMod.ItemRedCyberCrystal.name, "inventory"));
            renderItem.getItemModelMesher().register((Item)itemLightningHammer, 0, new ModelResourceLocation("examplemod" + ":" + ItemMod.itemLightningHammer.name, "inventory"));
            renderItem.getItemModelMesher().register((Item)obisword, 0, new ModelResourceLocation("examplemod" + ":" + "Obisword", "inventory"));
            renderItem.getItemModelMesher().register((Item)VaderSword, 0, new ModelResourceLocation("examplemod" + ":" + "VaderSword", "inventory"));
            renderItem.getItemModelMesher().register((Item)WinduSword, 0, new ModelResourceLocation("examplemod" + ":" + "WinduSword", "inventory"));
            renderItem.getItemModelMesher().register((Item)GrevousSword, 0, new ModelResourceLocation("examplemod" + ":" + "GrevousSword", "inventory"));
            renderItem.getItemModelMesher().register((Item)MaulSword, 0, new ModelResourceLocation("examplemod" + ":" + "MaulSword", "inventory"));
            renderItem.getItemModelMesher().register((Item)KyloSword, 0, new ModelResourceLocation("examplemod" + ":" + "KyloSword", "inventory"));
            renderItem.getItemModelMesher().register((Item)GuardianSword, 0, new ModelResourceLocation("examplemod" + ":" + "GuardianSword", "inventory"));
        }
    }
}

