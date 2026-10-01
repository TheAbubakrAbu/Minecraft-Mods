/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.block;

import com.idtech.BaseMod;
import com.idtech.JSONManager;
import com.idtech.PackageManager;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.IForgeRegistryEntry;
import org.apache.commons.io.FileUtils;

public class QuickBlock
extends Block {
    protected static final String PICKAXE = "pickaxe";
    protected static final String SHOVEL = "shovel";
    protected static final int WOOD = 0;
    protected static final int STONE = 0;
    protected static final int IRON = 0;
    protected static final int DIAMOND = 0;
    private static final Material defaultMaterial = Material.GROUND;
    private static Set<QuickBlock> registry = new HashSet<QuickBlock>();
    private static Map<String, QuickBlock> lookup = new HashMap<String, QuickBlock>();
    protected String name = "Undefined";
    protected BlockType type = BlockType.CUBE_ALL;
    protected CreativeTabs tab = CreativeTabs.MISC;
    protected String texture = "undefined";
    protected Material material = defaultMaterial;
    protected Item itemDropped = null;
    protected World world;
    protected BlockPos pos;
    protected IBlockState state;
    protected Entity entity;
    protected Random random;
    protected double tickSpeed;

    public static QuickBlock getBlock(String name) {
        return lookup.get(name);
    }

    public static Set<QuickBlock> getRegistry() {
        return Collections.unmodifiableSet(registry);
    }

    public QuickBlock() {
        super(defaultMaterial);
        registry.add(this);
    }

    public static void preInit() {
        System.out.println("Quick Block Registry Size: " + registry.size());
        for (QuickBlock block : registry) {
            block.setUnlocalizedName("examplemod_" + JSONManager.safeString(block.name));
            block.setCreativeTab(block.tab);
            System.out.println("preInit: " + block.name);
            QuickBlock.setBlockField(block, block.material, "blockMaterial");
            QuickBlock.setBlockField(block, block.material.getMaterialMapColor(), "blockMapColor");
            QuickBlock.setBlockField(block, !block.material.blocksLight(), "translucent");
            GameRegistry.register((IForgeRegistryEntry)block.setRegistryName(block.name));
            GameRegistry.register((IForgeRegistryEntry)new ItemBlock((Block)block).setRegistryName(block.getRegistryName()));
        }
    }

    private static void setBlockField(QuickBlock block, Object value, String fieldName) {
        try {
            Field f = Block.class.getDeclaredField(fieldName);
            f.setAccessible(true);
            f.set((Object)block, value);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void init() {
        for (QuickBlock block : registry) {
            System.out.println("init: " + block.name);
            BaseMod.proxy.registerBlockInventoryRender(block, block.name);
        }
    }

    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        return this.itemDropped;
    }

    protected void onRandomTick() {
    }

    protected BlockPos findNeighborBlock() {
        int spreadX = this.random.nextInt(3) - 1;
        int spreadY = spreadX == 0 ? this.random.nextInt(3) - 1 : 0;
        int spreadZ = spreadX == 0 && spreadY == 0 ? this.random.nextInt(3) - 1 : 0;
        BlockPos spreadPos = this.pos.add(spreadX, spreadY, spreadZ);
        return spreadPos;
    }

    protected void cloneAt(BlockPos pos) {
        this.world.setBlockState(pos, this.getDefaultState());
    }

    public void randomTick(World worldIn, BlockPos posIn, IBlockState stateIn, Random randomIn) {
        this.world = worldIn;
        this.pos = posIn;
        this.state = stateIn;
        this.random = randomIn;
        this.onRandomTick();
    }

    protected void onEntityWalk() {
    }

    public void onEntityWalk(World worldIn, BlockPos posIn, Entity entityIn) {
        this.world = worldIn;
        this.pos = posIn;
        this.entity = entityIn;
        this.onEntityWalk();
        super.onEntityWalk(worldIn, this.pos, entityIn);
    }

    public AxisAlignedBB getCollisionBoundingBox(IBlockState blockState, IBlockAccess worldIn, BlockPos pos) {
        AxisAlignedBB box = super.getCollisionBoundingBox(blockState, worldIn, pos);
        AxisAlignedBB slightlySmaller = new AxisAlignedBB(box.minX + 0.1, box.minY + 0.1, box.minZ + 0.1, box.maxX - 0.1, box.maxY - 0.1, box.maxZ - 0.1);
        return slightlySmaller;
    }

    protected void playSound(SoundEvent sound) {
        if (this.entity == null) {
            return;
        }
        this.world.playSound((EntityPlayer)null, this.entity.posX, this.entity.posY, this.entity.posZ, sound, SoundCategory.NEUTRAL, 0.5f, 0.4f / ((float)Math.random() * 0.4f + 0.8f));
    }

    protected void onEntityCollidedWithBlock() {
    }

    public QuickBlock getInstance() {
        return this;
    }

    public void onEntityCollidedWithBlock(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
        super.onEntityCollidedWithBlock(worldIn, pos, state, entityIn);
        this.world = worldIn;
        this.pos = pos;
        this.state = state;
        this.entity = entityIn;
        this.onEntityCollidedWithBlock();
    }

    public void onBlockAdded(World worldIn, BlockPos pos, IBlockState state) {
        super.onBlockAdded(worldIn, pos, state);
        this.world = worldIn;
        int nextTick = this.tickSpeed > 0.0 ? (int)(this.tickSpeed * 20.0) : 20;
        this.world.scheduleBlockUpdate(pos, (Block)this, nextTick, 1);
    }

    public void updateTick(World worldIn, BlockPos pos, IBlockState state, Random rand) {
        this.world = worldIn;
        this.state = state;
        this.random = rand;
        this.pos = pos;
        this.tick();
        int nextTick = this.tickSpeed > 0.0 ? (int)(this.tickSpeed * 20.0) : 20;
        this.world.scheduleBlockUpdate(pos, (Block)this, nextTick, 1);
    }

    protected void tick() {
    }

    protected void spawnItem(Item toSpawn) {
        this.world.spawnEntity((Entity)new EntityItem(this.world, (double)this.pos.getX(), (double)(this.pos.getY() + 1), (double)this.pos.getZ(), new ItemStack(toSpawn)));
    }

    protected void spawnParticles(EnumParticleTypes type, int intensity) {
        for (int i = 0; i < intensity; ++i) {
            double x = this.pos.getX();
            double y = this.pos.getY();
            double z = this.pos.getZ();
            this.world.setBlockState(new BlockPos(x, y, z), this.state);
            System.out.println(x + " , " + y + ", " + z);
            this.world.spawnParticle(type, x, y, z, 0.0, 0.0, 0.0, new int[0]);
        }
    }

    public void createJSONFiles() {
        this.createModelJSON();
        this.createBlockStatesJSON();
        this.createItemJSON();
    }

    private final void createModelJSON() {
        File f = Paths.get(".", new String[0]).resolve("../src/main/resources/assets/examplemod/models/block/" + JSONManager.jsonName(this.name) + ".json").toFile();
        if (f.exists()) {
            f.delete();
        }
        StringBuilder builder = new StringBuilder();
        builder.append("{");
        builder.append("\"parent\": \"block/" + (Object)((Object)this.type) + "\",");
        builder.append("\"textures\": {");
        builder.append(" \"all\": \"examplemod:blocks/" + this.texture + "\"");
        builder.append("}");
        builder.append("}");
        try {
            FileUtils.writeStringToFile((File)f, (String)builder.toString());
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    private final void createBlockStatesJSON() {
        File f = Paths.get(".", new String[0]).resolve("../src/main/resources/assets/examplemod/blockStates/" + JSONManager.jsonName(this.name) + ".json").toFile();
        if (f.exists()) {
            f.delete();
        }
        StringBuilder builder = new StringBuilder();
        builder.append("{");
        builder.append("\"variants\": {");
        builder.append("\"normal\": {");
        builder.append("\"model\": \"examplemod:" + this.name + "\"");
        builder.append("}");
        builder.append("}");
        builder.append("}");
        try {
            FileUtils.writeStringToFile((File)f, (String)builder.toString());
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    private final void createItemJSON() {
        File f = Paths.get(".", new String[0]).resolve("../src/main/resources/assets/examplemod/models/item/" + JSONManager.jsonName(this.name) + ".json").toFile();
        if (f.exists()) {
            f.delete();
        }
        StringBuilder builder = new StringBuilder();
        builder.append("{");
        builder.append("\"parent\": \"examplemod:block/" + this.name + "\"");
        builder.append("}");
        try {
            FileUtils.writeStringToFile((File)f, (String)builder.toString());
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getName() {
        return this.name;
    }

    static {
        Set<Class> classes = PackageManager.loadClassesInPackage("com.idtech.block");
        for (Class klass : classes) {
            if (!QuickBlock.class.isAssignableFrom(klass) || QuickBlock.class == klass) continue;
            try {
                QuickBlock block = (QuickBlock)((Object)klass.newInstance());
                lookup.put(block.name, block);
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static enum BlockType {
        CUBE_ALL,
        HALF_SLAB;

    }
}

