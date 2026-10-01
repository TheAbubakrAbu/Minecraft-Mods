/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.world;

import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeManager;

public class WorldMod {
    public static int lastBiomeID = -1;

    public static void init() {
    }

    public static int getEmptyBiomeID() {
        while (Biome.getBiome((int)(++lastBiomeID)) != null) {
        }
        return lastBiomeID;
    }

    public static void registerModBiome(Biome b, int weight, BiomeManager.BiomeType type) {
        int biomeID = WorldMod.getEmptyBiomeID();
        if (biomeID < 256) {
            Biome.REGISTRY.register(biomeID, (Object)new ResourceLocation(b.getBiomeName()), (Object)b);
            BiomeManager.BiomeEntry entry = new BiomeManager.BiomeEntry(b, weight);
            BiomeManager.addBiome((BiomeManager.BiomeType)type, (BiomeManager.BiomeEntry)entry);
        }
    }
}

