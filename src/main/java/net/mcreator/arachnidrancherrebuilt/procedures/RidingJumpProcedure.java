package net.mcreator.arachnidrancherrebuilt.procedures;

import net.mcreator.arachnidrancherrebuilt.entity.RidingSpiderEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class RidingJumpProcedure {
   public static void execute(Entity entity) {
      if (entity != null) {
         if (entity.getVehicle() instanceof RidingSpiderEntity && entity.getVehicle().onGround()) {
            entity.getVehicle().setDeltaMovement(new Vec3(entity.getDeltaMovement().x(), entity.getDeltaMovement().y() + 0.7, entity.getDeltaMovement().z()));
         }
      }
   }
}
