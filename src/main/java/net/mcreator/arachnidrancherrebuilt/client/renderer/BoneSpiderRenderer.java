package net.mcreator.arachnidrancherrebuilt.client.renderer;

import net.mcreator.arachnidrancherrebuilt.entity.BoneSpiderEntity;
import net.minecraft.client.model.SpiderModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class BoneSpiderRenderer extends MobRenderer<BoneSpiderEntity, SpiderModel<BoneSpiderEntity>> {
   public BoneSpiderRenderer(Context context) {
      super(context, new SpiderModel(context.bakeLayer(ModelLayers.SPIDER)), 0.5F);
      this.addLayer(new EyesLayer<BoneSpiderEntity, SpiderModel<BoneSpiderEntity>>(this) {
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("arachnid_rancher_rebuilt_19:textures/entities/domesticglow.png"));
         }
      });
   }

   public ResourceLocation getTextureLocation(BoneSpiderEntity entity) {
      return new ResourceLocation("arachnid_rancher_rebuilt_19:textures/entities/bonebody.png");
   }
}
