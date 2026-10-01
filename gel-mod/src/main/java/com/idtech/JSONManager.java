/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech;

import com.idtech.block.QuickBlock;
import com.idtech.item.QuickItem;
import java.util.Set;

public class JSONManager {
    public static final String assetsDir = "../src/main/resources/assets/examplemod";

    public static void buildJSON() {
        JSONManager.buildItems();
        JSONManager.buildBlocks();
    }

    private static void buildBlocks() {
        Set<QuickBlock> blocks = QuickBlock.getRegistry();
        for (QuickBlock block : blocks) {
            block.createJSONFiles();
        }
    }

    private static void buildItems() {
        Set<QuickItem> items = QuickItem.getRegistry();
        for (QuickItem item : items) {
            item.createJSONFile();
        }
    }

    public static String jsonName(String s) {
        StringBuilder b = new StringBuilder(s.length());
        for (char c : s.toCharArray()) {
            b.append(Character.isAlphabetic(c) ? Character.toLowerCase(c) : c);
        }
        return b.toString();
    }

    public static String safeString(String s) {
        StringBuilder b = new StringBuilder(s.length());
        for (char c : s.toCharArray()) {
            b.append(Character.isAlphabetic(c) ? c : (char)'_');
        }
        return b.toString();
    }
}

