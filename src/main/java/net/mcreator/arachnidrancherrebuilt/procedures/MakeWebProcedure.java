package net.mcreator.arachnidrancherrebuilt.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;

public class MakeWebProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (Math.ceil(Mth.nextDouble(RandomSource.create(), 1.0, 6.0)) == 1.0) {
            if (world.getBlockState(BlockPos.containing(x + 1.0, y, z)).getBlock() == Blocks.AIR) {
               world.setBlock(BlockPos.containing(x + 1.0, y, z), Blocks.COBWEB.defaultBlockState(), 3);
               entity.getPersistentData().putDouble("WebCount", entity.getPersistentData().getDouble("WebCount") - 8.0);
            }
         } else if (Math.ceil(Mth.nextDouble(RandomSource.create(), 1.0, 6.0)) == 2.0) {
            if (world.getBlockState(BlockPos.containing(x - 1.0, y, z)).getBlock() == Blocks.AIR) {
               world.setBlock(BlockPos.containing(x - 1.0, y, z), Blocks.COBWEB.defaultBlockState(), 3);
               entity.getPersistentData().putDouble("WebCount", entity.getPersistentData().getDouble("WebCount") - 8.0);
            }
         } else if (Math.ceil(Mth.nextDouble(RandomSource.create(), 1.0, 6.0)) == 3.0) {
            if (world.getBlockState(BlockPos.containing(x, y, z + 1.0)).getBlock() == Blocks.AIR) {
               world.setBlock(BlockPos.containing(x, y, z + 1.0), Blocks.COBWEB.defaultBlockState(), 3);
               entity.getPersistentData().putDouble("WebCount", entity.getPersistentData().getDouble("WebCount") - 8.0);
            }
         } else if (Math.ceil(Mth.nextDouble(RandomSource.create(), 1.0, 6.0)) == 4.0) {
            if (world.getBlockState(BlockPos.containing(x, y, z - 1.0)).getBlock() == Blocks.AIR) {
               world.setBlock(BlockPos.containing(x, y, z - 1.0), Blocks.COBWEB.defaultBlockState(), 3);
               entity.getPersistentData().putDouble("WebCount", entity.getPersistentData().getDouble("WebCount") - 8.0);
            }
         } else if (Math.ceil(Mth.nextDouble(RandomSource.create(), 1.0, 6.0)) == 5.0) {
            if (world.getBlockState(BlockPos.containing(x, y, z)).getBlock() == Blocks.AIR) {
               world.setBlock(BlockPos.containing(x, y, z), Blocks.COBWEB.defaultBlockState(), 3);
               entity.getPersistentData().putDouble("WebCount", entity.getPersistentData().getDouble("WebCount") - 8.0);
            }
         } else if (Math.ceil(Mth.nextDouble(RandomSource.create(), 1.0, 6.0)) == 6.0) {
            if (world.getBlockState(BlockPos.containing(x, y + 1.0, z)).getBlock() == Blocks.AIR) {
               world.setBlock(BlockPos.containing(x, y + 1.0, z), Blocks.COBWEB.defaultBlockState(), 3);
               entity.getPersistentData().putDouble("WebCount", entity.getPersistentData().getDouble("WebCount") - 8.0);
            }
         } else {
            if (world instanceof Level _level && !_level.isClientSide()) {
               ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(Items.STRING));
               entityToSpawn.setPickUpDelay(10);
               _level.addFreshEntity(entityToSpawn);
            }

            entity.getPersistentData().putDouble("WebCount", entity.getPersistentData().getDouble("WebCount") - 8.0);
         }
      }
   }
}


