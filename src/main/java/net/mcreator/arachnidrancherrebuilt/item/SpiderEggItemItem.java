package net.mcreator.arachnidrancherrebuilt.item;

import net.mcreator.arachnidrancherrebuilt.procedures.PlaceSpiderEggProcedure;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.context.UseOnContext;

public class SpiderEggItemItem extends Item {
   public SpiderEggItemItem() {
      super(new Properties().stacksTo(64).rarity(Rarity.COMMON));
   }

   public InteractionResult useOn(UseOnContext context) {
      super.useOn(context);
      PlaceSpiderEggProcedure.execute(
         context.getLevel(),
         context.getClickedPos().getX(),
         context.getClickedPos().getY(),
         context.getClickedPos().getZ(),
         context.getClickedFace(),
         context.getPlayer()
      );
      return InteractionResult.SUCCESS;
   }
}

