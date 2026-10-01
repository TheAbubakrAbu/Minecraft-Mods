/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.entity;

import com.idtech.BaseMod;
import com.idtech.entity.EntityGelZombie;
import net.minecraftforge.fml.common.registry.EntityRegistry;

public class EntityMod {
    public static int currentEntityId = 0;

    public static void preInit() {
        EntityMod.createEntityWithEgg(EntityGelZombie.class, "CustomMob", 65280, 0xFF0000);
    }

    public static void init() {
        BaseMod.proxy.registerEntityRenderers();
    }

    public static void createEntityWithEgg(Class entityClass, String entityName, int solidColor, int spotColor) {
        int entityId = currentEntityId++;
        EntityRegistry.registerModEntity((Class)entityClass, (String)entityName, (int)entityId, (Object)BaseMod.instance, (int)250, (int)1, (boolean)true, (int)solidColor, (int)spotColor);
    }
}

