package net.mcreator.arachnidrancherrebuilt.init;

import net.mcreator.arachnidrancherrebuilt.client.model.ModelBabySpiderModel;
import net.mcreator.arachnidrancherrebuilt.client.model.Modelbubblelantern;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent.RegisterLayerDefinitions;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(bus = Bus.MOD, value = Dist.CLIENT)
public class ArachnidRancherRebuilt19ModModels {
   @SubscribeEvent
   public static void registerLayerDefinitions(RegisterLayerDefinitions event) {
      event.registerLayerDefinition(ModelBabySpiderModel.LAYER_LOCATION, ModelBabySpiderModel::createBodyLayer);
      event.registerLayerDefinition(Modelbubblelantern.LAYER_LOCATION, Modelbubblelantern::createBodyLayer);
   }
}
