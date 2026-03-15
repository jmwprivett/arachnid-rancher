package net.mcreator.arachnidrancherrebuilt.procedures;

import net.minecraft.world.entity.Entity;

public class FollowCheckProcedure {
   public static boolean execute(Entity entity) {
      return entity == null ? false : entity.getPersistentData().getBoolean("Follow");
   }
}
