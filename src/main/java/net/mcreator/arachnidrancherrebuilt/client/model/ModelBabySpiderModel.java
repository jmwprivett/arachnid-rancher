package net.mcreator.arachnidrancherrebuilt.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class ModelBabySpiderModel<T extends Entity> extends EntityModel<T> {
   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
      new ResourceLocation("arachnid_rancher_rebuilt_19", "model_baby_spider_model"), "main"
   );
   public final ModelPart Body;
   public final ModelPart RightLeg1;
   public final ModelPart RightLeg2;
   public final ModelPart RightLeg3;
   public final ModelPart RightLeg4;
   public final ModelPart LeftLeg1;
   public final ModelPart LeftLeg2;
   public final ModelPart LeftLeg3;
   public final ModelPart LeftLeg4;

   public ModelBabySpiderModel(ModelPart root) {
      this.Body = root.getChild("Body");
      this.RightLeg1 = root.getChild("RightLeg1");
      this.RightLeg2 = root.getChild("RightLeg2");
      this.RightLeg3 = root.getChild("RightLeg3");
      this.RightLeg4 = root.getChild("RightLeg4");
      this.LeftLeg1 = root.getChild("LeftLeg1");
      this.LeftLeg2 = root.getChild("LeftLeg2");
      this.LeftLeg3 = root.getChild("LeftLeg3");
      this.LeftLeg4 = root.getChild("LeftLeg4");
   }

   public static LayerDefinition createBodyLayer() {
      MeshDefinition meshdefinition = new MeshDefinition();
      PartDefinition partdefinition = meshdefinition.getRoot();
      PartDefinition Body = partdefinition.addOrReplaceChild(
         "Body",
         CubeListBuilder.create()
            .texOffs(32, 4)
            .addBox(-4.0F, -4.0F, -11.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
            .texOffs(0, 0)
            .addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
            .texOffs(0, 12)
            .addBox(-4.0F, -4.0F, 3.0F, 8.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)),
         PartPose.offset(0.0F, 19.0F, 0.0F)
      );
      PartDefinition RightLeg1 = partdefinition.addOrReplaceChild(
         "RightLeg1",
         CubeListBuilder.create().texOffs(18, 0).addBox(-7.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
         PartPose.offsetAndRotation(-4.0F, 19.0F, -1.0F, 0.0F, -0.7854F, -0.7854F)
      );
      PartDefinition RightLeg2 = partdefinition.addOrReplaceChild(
         "RightLeg2",
         CubeListBuilder.create().texOffs(18, 0).addBox(-7.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
         PartPose.offsetAndRotation(-4.0F, 19.0F, 0.0F, 0.0F, -0.3927F, -0.5812F)
      );
      PartDefinition RightLeg3 = partdefinition.addOrReplaceChild(
         "RightLeg3",
         CubeListBuilder.create().texOffs(18, 0).addBox(-7.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
         PartPose.offsetAndRotation(-4.0F, 19.0F, 1.0F, 0.0F, 0.3927F, -0.5812F)
      );
      PartDefinition RightLeg4 = partdefinition.addOrReplaceChild(
         "RightLeg4",
         CubeListBuilder.create().texOffs(18, 0).addBox(-7.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
         PartPose.offsetAndRotation(-4.0F, 19.0F, 2.0F, 0.0F, 0.7854F, -0.7854F)
      );
      PartDefinition LeftLeg1 = partdefinition.addOrReplaceChild(
         "LeftLeg1",
         CubeListBuilder.create().texOffs(18, 0).addBox(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
         PartPose.offsetAndRotation(4.0F, 19.0F, -1.0F, 0.0F, 0.7854F, 0.7854F)
      );
      PartDefinition LeftLeg2 = partdefinition.addOrReplaceChild(
         "LeftLeg2",
         CubeListBuilder.create().texOffs(18, 0).addBox(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
         PartPose.offsetAndRotation(4.0F, 19.0F, 0.0F, 0.0F, 0.3927F, 0.5812F)
      );
      PartDefinition LeftLeg3 = partdefinition.addOrReplaceChild(
         "LeftLeg3",
         CubeListBuilder.create().texOffs(18, 0).addBox(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
         PartPose.offsetAndRotation(4.0F, 19.0F, 1.0F, 0.0F, -0.3927F, 0.5812F)
      );
      PartDefinition LeftLeg4 = partdefinition.addOrReplaceChild(
         "LeftLeg4",
         CubeListBuilder.create().texOffs(18, 0).addBox(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
         PartPose.offsetAndRotation(4.0F, 19.0F, 2.0F, 0.0F, -0.7854F, 0.7854F)
      );
      return LayerDefinition.create(meshdefinition, 64, 32);
   }

   public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
      this.Body.render(poseStack, buffer, packedLight, packedOverlay);
      this.RightLeg1.render(poseStack, buffer, packedLight, packedOverlay);
      this.RightLeg2.render(poseStack, buffer, packedLight, packedOverlay);
      this.RightLeg3.render(poseStack, buffer, packedLight, packedOverlay);
      this.RightLeg4.render(poseStack, buffer, packedLight, packedOverlay);
      this.LeftLeg1.render(poseStack, buffer, packedLight, packedOverlay);
      this.LeftLeg2.render(poseStack, buffer, packedLight, packedOverlay);
      this.LeftLeg3.render(poseStack, buffer, packedLight, packedOverlay);
      this.LeftLeg4.render(poseStack, buffer, packedLight, packedOverlay);
   }

   public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
      this.RightLeg4.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
      this.RightLeg3.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
      this.RightLeg2.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
      this.RightLeg1.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
      this.LeftLeg2.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
      this.LeftLeg1.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
      this.LeftLeg4.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
      this.LeftLeg3.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
   }
}
