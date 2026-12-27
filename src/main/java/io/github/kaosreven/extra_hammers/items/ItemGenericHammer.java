package io.github.kaosreven.extra_hammers.items;

import net.minecraft.block.Block;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.template.item.TemplatePickaxeItem;
import net.modificationstation.stationapi.api.util.Identifier;

public class ItemGenericHammer extends TemplatePickaxeItem {
    public ItemGenericHammer(Identifier identifier, ToolMaterial material) {
        super(identifier, material);
        this.setMaxDamage(material.getDurability()*4);
    }

    @Override
    public boolean postMine(ItemStack stack, int blockId, int x, int y, int z, LivingEntity miner) {
        areaModeHandling(stack, x, y, z , miner);
        return true;
    }

    private void areaModeHandling(ItemStack stack, int x, int y, int z, LivingEntity miner) {
        World world = miner.world;
        if(!world.isRemote) {
            int pitch = MathHelper.floor((double)miner.pitch);
            int rot = MathHelper.floor((double)(miner.yaw * 4.0F / 360.0F) + 0.5D) & 3;
            if (!miner.isSneaking()) {
                stack.damage(9, miner);
                if (pitch < 60 && pitch > -60) {
                    if (rot == 0 || rot == 2) {
                        this.breakBlockAt(x, y + 1, z, world);
                        this.breakBlockAt(x - 1, y + 1, z, world);
                        this.breakBlockAt(x + 1, y + 1, z, world);
                        this.breakBlockAt(x - 1, y, z, world);
                        this.breakBlockAt(x + 1, y, z, world);
                        this.breakBlockAt(x + 1, y - 1, z, world);
                        this.breakBlockAt(x - 1, y - 1, z, world);
                        this.breakBlockAt(x, y - 1, z, world);
                    }

                    if (rot == 1 || rot == 3) {
                        this.breakBlockAt(x, y, z - 1, world);
                        this.breakBlockAt(x, y, z + 1, world);
                        this.breakBlockAt(x, y + 1, z - 1, world);
                        this.breakBlockAt(x, y + 1, z, world);
                        this.breakBlockAt(x, y + 1, z + 1, world);
                        this.breakBlockAt(x, y - 1, z + 1, world);
                        this.breakBlockAt(x, y - 1, z, world);
                        this.breakBlockAt(x, y - 1, z - 1, world);
                    }

                } else {
                    this.breakBlockAt(x + 1, y, z, world);
                    this.breakBlockAt(x - 1, y, z, world);
                    this.breakBlockAt(x + 1, y, z + 1, world);
                    this.breakBlockAt(x - 1, y, z + 1, world);
                    this.breakBlockAt(x, y, z + 1, world);
                    this.breakBlockAt(x, y, z - 1, world);
                    this.breakBlockAt(x + 1, y, z - 1, world);
                    this.breakBlockAt(x - 1, y, z - 1, world);
                }
            }
            else {
                stack.damage(1, miner);
            }

        }
    }

    private void breakBlockAt(int x, int y, int z, World world) {
        Block toBreak = world.getBlockState(x, y, z).getBlock();
        if(toBreak != null && toBreak.getHardness() > 0.0F && !world.isRemote) {
            toBreak.dropStacks(world, x, y, z, world.getBlockMeta(x, y, z));
            world.setBlock(x, y, z, 0);
        }
    }
}
