package net.mcreator.arachnidrancherrebuilt.client.renderer;

import net.mcreator.arachnidrancherrebuilt.entity.FleshSpiderEntity;
import net.minecraft.client.model.SpiderModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class FleshSpiderRenderer extends MobRenderer<FleshSpiderEntity, SpiderModel<FleshSpiderEntity>> {
   public FleshSpiderRenderer(Context context) {
      super(context, new SpiderModel(context.bakeLayer(ModelLayers.SPIDER)), 0.5F);
      this.addLayer(new EyesLayer<FleshSpiderEntity, SpiderModel<FleshSpiderEntity>>(this) {
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("arachnid_rancher_rebuilt_19:textures/entities/zombieglow.png"));
         }
      });
   }

   public ResourceLocation getTextureLocation(FleshSpiderEntity entity) {
      return new ResourceLocation("arachnid_rancher_rebuilt_19:textures/entities/zombiebody.png");
   }
}
