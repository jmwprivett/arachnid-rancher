package net.mcreator.arachnidrancherrebuilt.client.renderer;

import net.mcreator.arachnidrancherrebuilt.entity.BlazeSpiderEntity;
import net.minecraft.client.model.SpiderModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class BlazeSpiderRenderer extends MobRenderer<BlazeSpiderEntity, SpiderModel<BlazeSpiderEntity>> {
   public BlazeSpiderRenderer(Context context) {
      super(context, new SpiderModel(context.bakeLayer(ModelLayers.SPIDER)), 0.5F);
      this.addLayer(new EyesLayer<BlazeSpiderEntity, SpiderModel<BlazeSpiderEntity>>(this) {
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("arachnid_rancher_rebuilt_19:textures/entities/blazeglow.png"));
         }
      });
   }

   public ResourceLocation getTextureLocation(BlazeSpiderEntity entity) {
      return new ResourceLocation("arachnid_rancher_rebuilt_19:textures/entities/blazebody.png");
   }
}
