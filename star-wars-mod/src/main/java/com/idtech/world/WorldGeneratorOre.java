/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.world;

import com.idtech.block.BlockMod;
import java.util.Random;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraftforge.fml.common.IWorldGenerator;

public class WorldGeneratorOre
implements IWorldGenerator {
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
        switch (world.provider.getDimensionId()) {
            case -1: {
                break;
            }
            case 0: {
                this.generateSurface(random, chunkX, chunkZ, world, chunkGenerator, chunkProvider);
                break;
            }
        }
    }

    public void generateSurface(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
        for (int i = 0; i < 5; ++i) {
            int startX = chunkX * 16 + random.nextInt(16);
            int startY = random.nextInt(32) + 64;
            int startZ = chunkZ * 16 + random.nextInt(16);
            BlockPos start = new BlockPos(startX, startY, startZ);
            new WorldGenMinable(BlockMod.blockHotCoals.getDefaultState(), random.nextInt(5) + 5).generate(world, random, start);
        }
    }
}

