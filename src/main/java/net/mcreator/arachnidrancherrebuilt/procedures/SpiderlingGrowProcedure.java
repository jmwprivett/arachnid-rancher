package net.mcreator.arachnidrancherrebuilt.procedures;

import net.mcreator.arachnidrancherrebuilt.entity.BaseDomesticSpiderEntity;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;

public class SpiderlingGrowProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (!entity.level().isClientSide()) {
            entity.discard();
         }

         if (world instanceof ServerLevel _level) {
            Entity entityToSpawn = new BaseDomesticSpiderEntity(
               (EntityType<BaseDomesticSpiderEntity>)ArachnidRancherRebuilt19ModEntities.BASE_DOMESTIC_SPIDER.get(), _level
            );
            entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
            if (entityToSpawn instanceof Mob _mobToSpawn) {
               _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }

            world.addFreshEntity(entityToSpawn);
         }
      }
   }
}


