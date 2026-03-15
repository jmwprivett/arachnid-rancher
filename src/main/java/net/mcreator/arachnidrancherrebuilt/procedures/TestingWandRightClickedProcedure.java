package net.mcreator.arachnidrancherrebuilt.procedures;

import java.util.Comparator;
import java.util.stream.Collectors;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class TestingWandRightClickedProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         double count = 0.0;
         Vec3 _center = new Vec3(x, y, z);

         for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(6.0), e -> true)
            .stream()
            .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
            .collect(Collectors.toList())) {
            if (entityiterator instanceof TamableAnimal _tamIsTamedBy
               && entity instanceof LivingEntity _livEntxx
               && _tamIsTamedBy.isOwnedBy(_livEntxx)
               && (entityiterator instanceof LivingEntity _livEntx ? _livEntx.getHealth() : -1.0F)
                  < (entityiterator instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1.0F)) {
               count++;
               if (entityiterator instanceof LivingEntity _entity) {
                  _entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 1));
               }
            }
         }

         if (entity instanceof Player _player && !_player.level().isClientSide()) {
            _player.displayClientMessage(Component.literal(count + " Highlighted"), false);
         }
      }
   }
}


