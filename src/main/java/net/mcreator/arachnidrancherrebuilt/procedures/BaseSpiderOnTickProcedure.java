package net.mcreator.arachnidrancherrebuilt.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;

public class BaseSpiderOnTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         entity.getPersistentData().putDouble("TimeWeb", entity.getPersistentData().getDouble("TimeWeb") + 1.0);
         if (entity instanceof LivingEntity _livEnt && _livEnt.isBaby()) {
            LayEggsProcedure.execute(world, x, y, z, entity);
         }

         if (entity.getPersistentData().getDouble("WebCount") >= 8.0) {
            MakeWebProcedure.execute(world, x, y, z, entity);
         }

         if (entity.getPersistentData().getDouble("TimeWeb") == 600.0) {
            entity.getPersistentData().putDouble("WebCount", entity.getPersistentData().getDouble("WebCount") + 1.0);
            entity.getPersistentData().putDouble("TimeWeb", 0.0);
         }
      }
   }
}


