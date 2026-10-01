/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech;

import com.idtech.block.BlockMod;
import com.idtech.entity.EntityMod;
import com.idtech.item.ItemMod;
import com.idtech.proxy.CommonProxy;
import com.idtech.world.WorldMod;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid="examplemod", version="1.0", acceptedMinecraftVersions="[1.8]")
public class BaseMod {
    public static final String MODID = "examplemod";
    public static final String VERSION = "1.0";
    @Mod.Instance(value="examplemod")
    public static BaseMod instance;
    @SidedProxy(modId="examplemod", clientSide="com.idtech.proxy.ClientProxy", serverSide="com.idtech.proxy.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ItemMod.preInit();
        BlockMod.preInit();
        EntityMod.preInit();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        ItemMod.init();
        BlockMod.init();
        WorldMod.init();
        EntityMod.init();
    }
}

