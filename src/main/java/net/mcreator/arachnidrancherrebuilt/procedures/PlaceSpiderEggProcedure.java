package net.mcreator.arachnidrancherrebuilt.procedures;

import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModBlocks;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class PlaceSpiderEggProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Direction direction, Entity entity) {
      if (direction != null && entity != null) {
         if (direction.getAxis() == Axis.Y) {
            if (world.getBlockState(BlockPos.containing(x, y, z)).getBlock() != ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_ONE_STACK.get()
               && world.getBlockState(BlockPos.containing(x, y, z)).getBlock() != ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_TWO_STACK.get()) {
               world.setBlock(BlockPos.containing(x, y + 1.0, z), ((Block)ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_ONE_STACK.get()).defaultBlockState(), 3);
            } else if (world.getBlockState(BlockPos.containing(x, y, z)).getBlock() == ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_ONE_STACK.get()) {
               BlockPos _bp = BlockPos.containing(x, y, z);
               BlockState _bs = ((Block)ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_TWO_STACK.get()).defaultBlockState();
               BlockEntity _be = world.getBlockEntity(_bp);
               CompoundTag _bnbt = null;
               if (_be != null) {
                  _bnbt = _be.saveWithFullMetadata();
                  _be.setRemoved();
               }

               world.setBlock(_bp, _bs, 3);
               if (_bnbt != null) {
                  BlockEntity var30 = world.getBlockEntity(_bp);
                  if (var30 != null) {
                     try {
                        var30.load(_bnbt);
                     } catch (Exception var18) {
                     }
                  }
               }
            } else if (world.getBlockState(BlockPos.containing(x, y, z)).getBlock() == ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_TWO_STACK.get()) {
               BlockPos _bp = BlockPos.containing(x, y, z);
               BlockState _bs = ((Block)ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_THREE_STACK.get()).defaultBlockState();
               BlockEntity _bexx = world.getBlockEntity(_bp);
               CompoundTag _bnbtx = null;
               if (_bexx != null) {
                  _bnbtx = _bexx.saveWithFullMetadata();
                  _bexx.setRemoved();
               }

               world.setBlock(_bp, _bs, 3);
               if (_bnbtx != null) {
                  BlockEntity var27 = world.getBlockEntity(_bp);
                  if (var27 != null) {
                     try {
                        var27.load(_bnbtx);
                     } catch (Exception var16) {
                     }
                  }
               }
            }

            if (!(entity instanceof Player _plr && _plr.getAbilities().instabuild) && entity instanceof Player _player) {
               ItemStack _stktoremove = new ItemStack((ItemLike)ArachnidRancherRebuilt19ModItems.SPIDER_EGG_ITEM.get());
               _player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
            }
         }
      }
   }
}


