package net.mcreator.arachnidrancherrebuilt.procedures;

import javax.annotation.Nullable;
import net.mcreator.arachnidrancherrebuilt.entity.FleshSpiderEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class RegenheartonkillProcedure {
   @SubscribeEvent
   public static void onEntityDeath(LivingDeathEvent event) {
      if (event != null && event.getEntity() != null) {
         execute(event, event.getSource().getEntity());
      }
   }

   public static void execute(Entity sourceentity) {
      execute(null, sourceentity);
   }

   private static void execute(@Nullable Event event, Entity sourceentity) {
      if (sourceentity != null) {
         if (sourceentity instanceof FleshSpiderEntity) {
            if (sourceentity instanceof LivingEntity _entity) {
               _entity.setHealth((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1.0F) + 2.0F);
            }

            if (sourceentity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 1200, 3));
            }
         }
      }
   }
}
