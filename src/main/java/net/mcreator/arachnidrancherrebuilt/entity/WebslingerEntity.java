package net.mcreator.arachnidrancherrebuilt.entity;

import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModEntities;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModItems;
import net.mcreator.arachnidrancherrebuilt.procedures.WebslingerWhileProjectileFlyingTickProcedure;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PlayMessages.SpawnEntity;
import net.minecraftforge.registries.ForgeRegistries;

@OnlyIn(value = Dist.CLIENT, _interface = ItemSupplier.class)
public class WebslingerEntity extends AbstractArrow implements ItemSupplier {
   public WebslingerEntity(SpawnEntity packet, Level world) {
      super((EntityType)ArachnidRancherRebuilt19ModEntities.WEBSLINGER.get(), world);
   }

   public WebslingerEntity(EntityType<? extends WebslingerEntity> type, Level world) {
      super(type, world);
   }

   public WebslingerEntity(EntityType<? extends WebslingerEntity> type, double x, double y, double z, Level world) {
      super(type, x, y, z, world);
   }

   public WebslingerEntity(EntityType<? extends WebslingerEntity> type, LivingEntity entity, Level world) {
      super(type, entity, world);
   }

   public Packet<ClientGamePacketListener> getAddEntityPacket() {
      return NetworkHooks.getEntitySpawningPacket(this);
   }

   @OnlyIn(Dist.CLIENT)
   public ItemStack getItem() {
      return new ItemStack((ItemLike)ArachnidRancherRebuilt19ModItems.WEBSLINGER.get());
   }

   protected ItemStack getPickupItem() {
      return ItemStack.EMPTY;
   }

   protected void doPostHurtEffects(LivingEntity entity) {
      super.doPostHurtEffects(entity);
      entity.setArrowCount(entity.getArrowCount() - 1);
   }

   public void tick() {
      super.tick();
      WebslingerWhileProjectileFlyingTickProcedure.execute(this.level(), this.getX(), this.getY(), this.getZ(), this.getOwner());
      if (this.inGround) {
         this.discard();
      }
   }

   public static WebslingerEntity shoot(Level world, LivingEntity entity, RandomSource random, float power, double damage, int knockback) {
      WebslingerEntity entityarrow = new WebslingerEntity(
         (EntityType<? extends WebslingerEntity>)ArachnidRancherRebuilt19ModEntities.WEBSLINGER.get(), entity, world
      );
      entityarrow.shoot(entity.getViewVector(1.0F).x, entity.getViewVector(1.0F).y, entity.getViewVector(1.0F).z, power * 2.0F, 0.0F);
      entityarrow.setSilent(true);
      entityarrow.setCritArrow(true);
      entityarrow.setBaseDamage(damage);
      entityarrow.setKnockback(knockback);
      world.addFreshEntity(entityarrow);
      world.playSound(
         null,
         entity.getX(),
         entity.getY(),
         entity.getZ(),
         (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.arrow.shoot")),
         SoundSource.PLAYERS,
         1.0F,
         1.0F / (random.nextFloat() * 0.5F + 1.0F) + power / 2.0F
      );
      return entityarrow;
   }

   public static WebslingerEntity shoot(LivingEntity entity, LivingEntity target) {
      WebslingerEntity entityarrow = new WebslingerEntity(
         (EntityType<? extends WebslingerEntity>)ArachnidRancherRebuilt19ModEntities.WEBSLINGER.get(), entity, entity.level()
      );
      double dx = target.getX() - entity.getX();
      double dy = target.getY() + target.getEyeHeight() - 1.1;
      double dz = target.getZ() - entity.getZ();
      entityarrow.shoot(dx, dy - entityarrow.getY() + Math.hypot(dx, dz) * 0.2F, dz, 4.0F, 12.0F);
      entityarrow.setSilent(true);
      entityarrow.setBaseDamage(0.0);
      entityarrow.setKnockback(5);
      entityarrow.setCritArrow(true);
      entity.level().addFreshEntity(entityarrow);
      entity.level()
         .playSound(
            null,
            entity.getX(),
            entity.getY(),
            entity.getZ(),
            (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.arrow.shoot")),
            SoundSource.PLAYERS,
            1.0F,
            1.0F / (RandomSource.create().nextFloat() * 0.5F + 1.0F)
         );
      return entityarrow;
   }
}


