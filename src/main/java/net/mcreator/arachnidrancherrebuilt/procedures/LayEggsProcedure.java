package net.mcreator.arachnidrancherrebuilt.procedures;

import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;

public class LayEggsProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         entity.getPersistentData().putDouble("EggCount", 1.0 + Math.random() + Math.random());
         if (Math.ceil(entity.getPersistentData().getDouble("EggCount")) == 1.0) {
            world.setBlock(BlockPos.containing(x, y, z), ((Block)ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_ONE_STACK.get()).defaultBlockState(), 3);
         } else if (Math.ceil(entity.getPersistentData().getDouble("EggCount")) == 2.0) {
            world.setBlock(BlockPos.containing(x, y, z), ((Block)ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_TWO_STACK.get()).defaultBlockState(), 3);
         } else if (Math.ceil(entity.getPersistentData().getDouble("EggCount")) == 3.0) {
            world.setBlock(BlockPos.containing(x, y, z), ((Block)ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_THREE_STACK.get()).defaultBlockState(), 3);
         }

         if (!entity.level().isClientSide()) {
            entity.discard();
         }
      }
   }
}


