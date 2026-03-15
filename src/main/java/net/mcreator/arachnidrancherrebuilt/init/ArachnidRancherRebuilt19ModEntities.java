package net.mcreator.arachnidrancherrebuilt.init;

import net.mcreator.arachnidrancherrebuilt.entity.BaseDomesticSpiderEntity;
import net.mcreator.arachnidrancherrebuilt.entity.BlazeSpiderEntity;
import net.mcreator.arachnidrancherrebuilt.entity.BoneSpiderEntity;
import net.mcreator.arachnidrancherrebuilt.entity.DomesticSpiderlingEntity;
import net.mcreator.arachnidrancherrebuilt.entity.FleshSpiderEntity;
import net.mcreator.arachnidrancherrebuilt.entity.RidingSpiderEntity;
import net.mcreator.arachnidrancherrebuilt.entity.WebslingerEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType.Builder;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@EventBusSubscriber(bus = Bus.MOD)
public class ArachnidRancherRebuilt19ModEntities {
   public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "arachnid_rancher_rebuilt_19");
   public static final RegistryObject<EntityType<BaseDomesticSpiderEntity>> BASE_DOMESTIC_SPIDER = register(
      "base_domestic_spider",
      Builder.<BaseDomesticSpiderEntity>of(BaseDomesticSpiderEntity::new, MobCategory.MONSTER)
         .setShouldReceiveVelocityUpdates(true)
         .setTrackingRange(64)
         .setUpdateInterval(3)
         .setCustomClientFactory(BaseDomesticSpiderEntity::new)
         .sized(1.4F, 0.9F)
   );
   public static final RegistryObject<EntityType<DomesticSpiderlingEntity>> DOMESTIC_SPIDERLING = register(
      "domestic_spiderling",
      Builder.<DomesticSpiderlingEntity>of(DomesticSpiderlingEntity::new, MobCategory.MONSTER)
         .setShouldReceiveVelocityUpdates(true)
         .setTrackingRange(64)
         .setUpdateInterval(3)
         .setCustomClientFactory(DomesticSpiderlingEntity::new)
         .sized(0.6F, 1.8F)
   );
   public static final RegistryObject<EntityType<BoneSpiderEntity>> BONE_SPIDER = register(
      "bone_spider",
      Builder.<BoneSpiderEntity>of(BoneSpiderEntity::new, MobCategory.MONSTER)
         .setShouldReceiveVelocityUpdates(true)
         .setTrackingRange(64)
         .setUpdateInterval(3)
         .setCustomClientFactory(BoneSpiderEntity::new)
         .sized(1.4F, 0.9F)
   );
   public static final RegistryObject<EntityType<FleshSpiderEntity>> FLESH_SPIDER = register(
      "flesh_spider",
      Builder.<FleshSpiderEntity>of(FleshSpiderEntity::new, MobCategory.MONSTER)
         .setShouldReceiveVelocityUpdates(true)
         .setTrackingRange(64)
         .setUpdateInterval(3)
         .setCustomClientFactory(FleshSpiderEntity::new)
         .sized(1.4F, 0.9F)
   );
   public static final RegistryObject<EntityType<BlazeSpiderEntity>> BLAZE_SPIDER = register(
      "blaze_spider",
      Builder.<BlazeSpiderEntity>of(BlazeSpiderEntity::new, MobCategory.MONSTER)
         .setShouldReceiveVelocityUpdates(true)
         .setTrackingRange(64)
         .setUpdateInterval(3)
         .setCustomClientFactory(BlazeSpiderEntity::new)
         .fireImmune()
         .sized(1.4F, 0.9F)
   );
   public static final RegistryObject<EntityType<RidingSpiderEntity>> RIDING_SPIDER = register(
      "riding_spider",
      Builder.<RidingSpiderEntity>of(RidingSpiderEntity::new, MobCategory.MONSTER)
         .setShouldReceiveVelocityUpdates(true)
         .setTrackingRange(64)
         .setUpdateInterval(3)
         .setCustomClientFactory(RidingSpiderEntity::new)
         .sized(1.4F, 0.9F)
   );
   public static final RegistryObject<EntityType<WebslingerEntity>> WEBSLINGER = register(
      "projectile_webslinger",
      Builder.<WebslingerEntity>of(WebslingerEntity::new, MobCategory.MISC)
         .setCustomClientFactory(WebslingerEntity::new)
         .setShouldReceiveVelocityUpdates(true)
         .setTrackingRange(64)
         .setUpdateInterval(1)
         .sized(0.5F, 0.5F)
   );

   private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, Builder<T> entityTypeBuilder) {
      return REGISTRY.register(registryname, () -> entityTypeBuilder.build(registryname));
   }

   @SubscribeEvent
   public static void init(FMLCommonSetupEvent event) {
      event.enqueueWork(() -> {
         BaseDomesticSpiderEntity.init();
         DomesticSpiderlingEntity.init();
         BoneSpiderEntity.init();
         FleshSpiderEntity.init();
         BlazeSpiderEntity.init();
         RidingSpiderEntity.init();
      });
   }

   @SubscribeEvent
   public static void registerAttributes(EntityAttributeCreationEvent event) {
      event.put((EntityType)BASE_DOMESTIC_SPIDER.get(), BaseDomesticSpiderEntity.createAttributes().build());
      event.put((EntityType)DOMESTIC_SPIDERLING.get(), DomesticSpiderlingEntity.createAttributes().build());
      event.put((EntityType)BONE_SPIDER.get(), BoneSpiderEntity.createAttributes().build());
      event.put((EntityType)FLESH_SPIDER.get(), FleshSpiderEntity.createAttributes().build());
      event.put((EntityType)BLAZE_SPIDER.get(), BlazeSpiderEntity.createAttributes().build());
      event.put((EntityType)RIDING_SPIDER.get(), RidingSpiderEntity.createAttributes().build());
   }
}
