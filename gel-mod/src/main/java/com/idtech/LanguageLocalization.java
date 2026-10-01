/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech;

import com.idtech.block.QuickBlock;
import com.idtech.item.QuickItem;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Set;
import org.apache.commons.io.FileUtils;

public class LanguageLocalization {
    public static void createLanguageFile() {
        Set<QuickItem> items = QuickItem.getRegistry();
        Set<QuickBlock> blocks = QuickBlock.getRegistry();
        StringBuilder builder = new StringBuilder();
        builder.append('\n');
        for (QuickItem item : items) {
            builder.append(item.getUnlocalizedName() + ".name=" + item.getName() + "\n");
        }
        for (QuickBlock block : blocks) {
            builder.append(block.getUnlocalizedName() + ".name=" + block.getName() + "\n");
        }
        File custom = Paths.get(".", new String[0]).resolve("../src/main/resources/assets/examplemod/lang/en_US_custom.lang").toFile();
        File f = Paths.get(".", new String[0]).resolve("../src/main/resources/assets/examplemod/lang/en_US.lang").toFile();
        if (f.exists()) {
            f.delete();
        }
        try {
            FileUtils.copyFile((File)custom, (File)f);
            FileUtils.writeStringToFile((File)f, (String)builder.toString(), (boolean)true);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}

