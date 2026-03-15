package net.mcreator.arachnidrancherrebuilt.client.renderer;

import net.mcreator.arachnidrancherrebuilt.client.model.ModelBabySpiderModel;
import net.mcreator.arachnidrancherrebuilt.entity.DomesticSpiderlingEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class DomesticSpiderlingRenderer extends MobRenderer<DomesticSpiderlingEntity, ModelBabySpiderModel<DomesticSpiderlingEntity>> {
   public DomesticSpiderlingRenderer(Context context) {
      super(context, new ModelBabySpiderModel(context.bakeLayer(ModelBabySpiderModel.LAYER_LOCATION)), 0.5F);
      this.addLayer(new EyesLayer<DomesticSpiderlingEntity, ModelBabySpiderModel<DomesticSpiderlingEntity>>(this) {
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("arachnid_rancher_rebuilt_19:textures/entities/domesticglow.png"));
         }
      });
   }

   public ResourceLocation getTextureLocation(DomesticSpiderlingEntity entity) {
      return new ResourceLocation("arachnid_rancher_rebuilt_19:textures/entities/spiderlingwitheyes.png");
   }
}
