/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech.item;

import com.idtech.item.ItemMod;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class ItemLightningHammer
extends ItemSword {
    public static final String name = "Thor's Hammer";
    protected World world;
    protected EntityPlayer player;
    protected EnumHand hand;

    protected ItemLightningHammer() {
        super(ItemMod.GELY);
        this.setUnlocalizedName("examplemod_Thor's Hammer");
        this.setCreativeTab(CreativeTabs.COMBAT);
    }

    public void onRightClick() {
        BlockPos block = this.findBlockAtCursor(1000.0f);
        this.createLightningBolt(block);
        float explosionSize = 20.0f;
        boolean destroyBlocks = true;
        this.createExplosion(block, explosionSize, destroyBlocks);
    }

    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
        this.world = worldIn;
        this.player = playerIn;
        this.hand = handIn;
        this.onRightClick();
        return new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.getHeldItem(handIn));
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
}

