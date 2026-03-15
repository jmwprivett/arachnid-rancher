package net.mcreator.arachnidrancherrebuilt.procedures;

import net.mcreator.arachnidrancherrebuilt.entity.DomesticSpiderlingEntity;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModBlocks;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class EggStackHatchProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      if (!world.isClientSide()) {
         BlockPos _bp = BlockPos.containing(x, y, z);
         BlockEntity _blockEntity = world.getBlockEntity(_bp);
         BlockState _bs = world.getBlockState(_bp);
         if (_blockEntity != null) {
            _blockEntity.getPersistentData().putDouble("HatchTimer", (new Object() {
               public double getValue(LevelAccessor world, BlockPos pos, String tag) {
                  BlockEntity blockEntity = world.getBlockEntity(pos);
                  return blockEntity != null ? blockEntity.getPersistentData().getDouble(tag) : -1.0;
               }
            }).getValue(world, BlockPos.containing(x, y, z), "HatchTimer") + 1.0);
         }

         if (world instanceof Level _level) {
            _level.sendBlockUpdated(_bp, _bs, _bs, 3);
         }
      }

      if ((new Object() {
         public double getValue(LevelAccessor world, BlockPos pos, String tag) {
            BlockEntity blockEntity = world.getBlockEntity(pos);
            return blockEntity != null ? blockEntity.getPersistentData().getDouble(tag) : -1.0;
         }
      }).getValue(world, BlockPos.containing(x, y, z), "HatchTimer") == 150.0) {
         if (world.getBlockState(BlockPos.containing(x, y, z)).getBlock() == ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_THREE_STACK.get()) {
            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new DomesticSpiderlingEntity(
                  (EntityType<DomesticSpiderlingEntity>)ArachnidRancherRebuilt19ModEntities.DOMESTIC_SPIDERLING.get(), _level
               );
               entityToSpawn.moveTo(x, y + 1.0, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if (entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }

            BlockPos _bpx = BlockPos.containing(x, y, z);
            BlockState _bsx = ((Block)ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_TWO_STACK.get()).defaultBlockState();
            BlockEntity _be = world.getBlockEntity(_bpx);
            CompoundTag _bnbt = null;
            if (_be != null) {
               _bnbt = _be.saveWithFullMetadata();
               _be.setRemoved();
            }

            world.setBlock(_bpx, _bsx, 3);
            if (_bnbt != null) {
               _be = world.getBlockEntity(_bpx);
               if (_be != null) {
                  try {
                     _be.load(_bnbt);
                  } catch (Exception var14) {
                  }
               }
            }

            if (!world.isClientSide()) {
               _bpx = BlockPos.containing(x, y, z);
               BlockEntity _blockEntityx = world.getBlockEntity(_bpx);
               BlockState _bsxx = world.getBlockState(_bpx);
               if (_blockEntityx != null) {
                  _blockEntityx.getPersistentData().putDouble("HatchTimer", 0.0);
               }

               if (world instanceof Level _level) {
                  _level.sendBlockUpdated(_bpx, _bsxx, _bsxx, 3);
               }
            }
         } else if (world.getBlockState(BlockPos.containing(x, y, z)).getBlock() == ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_TWO_STACK.get()) {
            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new DomesticSpiderlingEntity(
                  (EntityType<DomesticSpiderlingEntity>)ArachnidRancherRebuilt19ModEntities.DOMESTIC_SPIDERLING.get(), _level
               );
               entityToSpawn.moveTo(x, y + 1.0, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if (entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }

            BlockPos _bpxx = BlockPos.containing(x, y, z);
            BlockState _bsxxx = ((Block)ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_ONE_STACK.get()).defaultBlockState();
            BlockEntity _bex = world.getBlockEntity(_bpxx);
            CompoundTag _bnbtx = null;
            if (_bex != null) {
               _bnbtx = _bex.saveWithFullMetadata();
               _bex.setRemoved();
            }

            world.setBlock(_bpxx, _bsxxx, 3);
            if (_bnbtx != null) {
               _bex = world.getBlockEntity(_bpxx);
               if (_bex != null) {
                  try {
                     _bex.load(_bnbtx);
                  } catch (Exception var13) {
                  }
               }
            }

            if (!world.isClientSide()) {
               _bpxx = BlockPos.containing(x, y, z);
               BlockEntity _blockEntityxx = world.getBlockEntity(_bpxx);
               BlockState _bsxxxx = world.getBlockState(_bpxx);
               if (_blockEntityxx != null) {
                  _blockEntityxx.getPersistentData().putDouble("HatchTimer", 0.0);
               }

               if (world instanceof Level _level) {
                  _level.sendBlockUpdated(_bpxx, _bsxxxx, _bsxxxx, 3);
               }
            }
         } else if (world.getBlockState(BlockPos.containing(x, y, z)).getBlock() == ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_ONE_STACK.get()) {
            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new DomesticSpiderlingEntity(
                  (EntityType<DomesticSpiderlingEntity>)ArachnidRancherRebuilt19ModEntities.DOMESTIC_SPIDERLING.get(), _level
               );
               entityToSpawn.moveTo(x, y + 1.0, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if (entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }

            BlockPos _bpxxx = BlockPos.containing(x, y, z);
            BlockState _bsxxxxx = Blocks.AIR.defaultBlockState();
            BlockEntity _bexx = world.getBlockEntity(_bpxxx);
            CompoundTag _bnbtxx = null;
            if (_bexx != null) {
               _bnbtxx = _bexx.saveWithFullMetadata();
               _bexx.setRemoved();
            }

            world.setBlock(_bpxxx, _bsxxxxx, 3);
            if (_bnbtxx != null) {
               _bexx = world.getBlockEntity(_bpxxx);
               if (_bexx != null) {
                  try {
                     _bexx.load(_bnbtxx);
                  } catch (Exception var12) {
                  }
               }
            }
         }
      }
   }
}


