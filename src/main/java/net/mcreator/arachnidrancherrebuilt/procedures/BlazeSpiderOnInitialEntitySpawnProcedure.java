package net.mcreator.arachnidrancherrebuilt.procedures;

import net.minecraft.world.entity.Entity;

public class BlazeSpiderOnInitialEntitySpawnProcedure {
   public static void execute(Entity entity) {
      if (entity != null) {
         entity.getPersistentData().putBoolean("Blazespider", true);
      }
   }
}
