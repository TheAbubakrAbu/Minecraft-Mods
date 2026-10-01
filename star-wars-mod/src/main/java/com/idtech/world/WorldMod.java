/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.world;

import com.idtech.world.WorldGeneratorOre;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class WorldMod {
    public static WorldGeneratorOre worldGen;

    public static void init() {
        worldGen = new WorldGeneratorOre();
        GameRegistry.registerWorldGenerator((IWorldGenerator)worldGen, (int)10);
    }
}

