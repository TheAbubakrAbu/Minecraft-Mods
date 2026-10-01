/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import com.idtech.BaseMod;
import com.idtech.JSONManager;
import com.idtech.PackageManager;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.IForgeRegistryEntry;
import org.apache.commons.io.FileUtils;

public class QuickItem
extends Item {
    private static Set<QuickItem> registry = new HashSet<QuickItem>();
    private static Set<Item> itemRegistry = new HashSet<Item>();
    private static Map<String, QuickItem> lookup = new HashMap<String, QuickItem>();
    protected String name = "Undefined";
    protected CreativeTabs tab = CreativeTabs.MISC;
    protected String texture = "undefined";
    protected ItemType type = ItemType.Generated;
    protected World world;
    protected EntityPlayer player;
    protected EnumHand hand;

    public static QuickItem getItem(String name) {
        return lookup.get(name);
    }

    protected QuickItem() {
        registry.add(this);
    }

    public String getName() {
        return this.name;
    }

    public static void preInit() {
        System.out.println("Quick Item Registry Size: " + registry.size());
        for (QuickItem item : registry) {
            item.setUnlocalizedName("examplemod_" + JSONManager.safeString(item.name));
            item.setCreativeTab(item.tab);
            System.out.println("preInit: " + item.name);
            GameRegistry.register((IForgeRegistryEntry)item.setRegistryName(item.name));
        }
    }

    public static void init() {
        for (QuickItem item : registry) {
            System.out.println("init: " + item.name);
            BaseMod.proxy.registerItemInventoryRender(item, item.name);
        }
    }

    public static Set<QuickItem> getRegistry() {
        return Collections.unmodifiableSet(registry);
    }

    protected void onRightClick() {
    }

    protected BlockPos findBlockAtCursor(float range) {
        Vec3d posVec = new Vec3d(this.player.posX, this.player.posY + (double)this.player.getEyeHeight(), this.player.posZ);
        Vec3d lookVec = this.player.getLookVec();
        RayTraceResult blockHit = this.world.rayTraceBlocks(posVec, posVec.addVector(lookVec.x * (double)range, lookVec.y * (double)range, lookVec.z * (double)range));
        if (blockHit == null) {
            return null;
        }
        BlockPos block = blockHit.getBlockPos().offset(blockHit.sideHit);
        return block;
    }

    protected void moveToBlock(BlockPos block) {
        if (block == null) {
            return;
        }
        this.player.setPosition((double)block.getX(), (double)block.getY(), (double)block.getZ());
    }

    protected void createLightningBolt(BlockPos block) {
        if (block == null) {
            return;
        }
        this.world.addWeatherEffect((Entity)new EntityLightningBolt(this.world, (double)block.getX(), (double)block.getY(), (double)block.getZ(), false));
    }

    protected void createExplosion(BlockPos block, float size, boolean destroysBlocks) {
        if (block == null) {
            return;
        }
        if (!this.world.isRemote) {
            this.world.createExplosion((Entity)this.player, (double)block.getX(), (double)block.getY(), (double)block.getZ(), size, destroysBlocks);
        }
    }

    protected void playSound(SoundEvent sound) {
        this.world.playSound((EntityPlayer)null, this.player.posX, this.player.posY, this.player.posZ, sound, SoundCategory.NEUTRAL, 0.5f, 0.4f / (itemRand.nextFloat() * 0.4f + 0.8f));
    }

    protected void displayMessage(String message) {
        if (!this.world.isRemote) {
            this.player.sendMessage((ITextComponent)new TextComponentString(message));
        }
    }

    protected void spawnParticles(Entity target, EnumParticleTypes type, int intensity) {
        for (int i = 0; i < intensity; ++i) {
            double x = target.posX + (Math.random() - 0.5) * (double)target.width;
            double y = target.posY + Math.random() * (double)target.height - target.getYOffset();
            double z = target.posZ + (Math.random() - 0.5) * (double)target.width;
            this.world.spawnParticle(type, x, y, z, 0.0, 0.0, 0.0, new int[0]);
        }
    }

    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
        this.world = worldIn;
        this.player = playerIn;
        this.hand = handIn;
        this.onRightClick();
        return new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.getHeldItem(handIn));
    }

    public void createJSONFile() {
        File f = Paths.get(".", new String[0]).resolve("../src/main/resources/assets/examplemod/models/item/" + JSONManager.jsonName(this.name) + ".json").toFile();
        if (f.exists()) {
            f.delete();
        }
        StringBuilder builder = new StringBuilder();
        builder.append("{");
        builder.append("\"parent\": \"item/" + this.type.toString().toLowerCase() + "\",");
        builder.append("\"textures\": {");
        builder.append("   \"layer0\": \"examplemod:items/" + this.texture + "\"");
        builder.append("}");
        builder.append("}");
        try {
            FileUtils.writeStringToFile((File)f, (String)builder.toString());
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    static {
        Set<Class> classes = PackageManager.loadClassesInPackage("com.idtech.item");
        for (Class klass : classes) {
            if (!QuickItem.class.isAssignableFrom(klass) || QuickItem.class == klass) continue;
            try {
                QuickItem item = (QuickItem)((Object)klass.newInstance());
                lookup.put(item.name, item);
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static enum ItemType {
        Generated,
        HandHeld;

    }
}

