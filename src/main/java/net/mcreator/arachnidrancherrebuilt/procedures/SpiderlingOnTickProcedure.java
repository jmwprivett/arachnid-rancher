package net.mcreator.arachnidrancherrebuilt.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SpiderlingOnTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         entity.getPersistentData().putDouble("SpiderlingGrow", entity.getPersistentData().getDouble("SpiderlingGrow") + 1.0);
         if (entity.getPersistentData().getDouble("SpiderlingGrow") == 24000.0) {
            SpiderlingGrowProcedure.execute(world, x, y, z, entity);
         }

         if (entity.getPersistentData().getDouble("WebCount") >= 8.0) {
            MakeWebProcedure.execute(world, x, y, z, entity);
         }
      }
   }
}


