package net.mcreator.arachnidrancherrebuilt.procedures;

import javax.annotation.Nullable;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerInteractEvent.EntityInteract;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class HitwithhealthstickProcedure {
   @SubscribeEvent
   public static void onRightClickEntity(EntityInteract event) {
      if (event.getHand() == event.getEntity().getUsedItemHand()) {
         execute(event, event.getTarget(), event.getEntity());
      }
   }

   public static void execute(Entity entity, Entity sourceentity) {
      execute(null, entity, sourceentity);
   }

   private static void execute(@Nullable Event event, Entity entity, Entity sourceentity) {
      if (entity != null && sourceentity != null) {
         if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()
               == ArachnidRancherRebuilt19ModItems.HEALTH_STICK.get()
            && sourceentity instanceof Player _player
            && !_player.level().isClientSide()) {
            _player.displayClientMessage(Component.literal((entity instanceof LivingEntity _livEntx ? _livEntx.getHealth() : -1.0F) + ""), false);
         }
      }
   }
}

