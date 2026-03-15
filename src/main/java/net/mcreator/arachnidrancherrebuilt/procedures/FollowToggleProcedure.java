package net.mcreator.arachnidrancherrebuilt.procedures;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class FollowToggleProcedure {
   public static void execute(Entity entity, Entity sourceentity) {
      if (entity != null && sourceentity != null) {
         if (sourceentity.isShiftKeyDown()
            && sourceentity == (entity instanceof TamableAnimal _tamEnt ? _tamEnt.getOwner() : null)
            && !(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)
               .is(ItemTags.create(new ResourceLocation("arachnid_rancher_rebuilt_19:nofollowitems")))) {
            if (!entity.getPersistentData().getBoolean("Follow")) {
               entity.getPersistentData().putBoolean("Follow", true);
               if (sourceentity instanceof Player _player && !_player.level().isClientSide()) {
                  _player.displayClientMessage(Component.literal("Now Following"), false);
               }
            } else if (entity.getPersistentData().getBoolean("Follow")) {
               entity.getPersistentData().putBoolean("Follow", false);
               if (sourceentity instanceof Player _player && !_player.level().isClientSide()) {
                  _player.displayClientMessage(Component.literal("No Longer Following"), false);
               }
            }
         }
      }
   }
}

