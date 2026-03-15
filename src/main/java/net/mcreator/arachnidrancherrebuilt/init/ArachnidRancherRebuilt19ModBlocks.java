package net.mcreator.arachnidrancherrebuilt.init;

import net.mcreator.arachnidrancherrebuilt.block.SpiderEggBlockOneStackBlock;
import net.mcreator.arachnidrancherrebuilt.block.SpiderEggBlockThreeStackBlock;
import net.mcreator.arachnidrancherrebuilt.block.SpiderEggBlockTwoStackBlock;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ArachnidRancherRebuilt19ModBlocks {
   public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, "arachnid_rancher_rebuilt_19");
   public static final RegistryObject<Block> SPIDER_EGG_BLOCK_ONE_STACK = REGISTRY.register(
      "spider_egg_block_one_stack", () -> new SpiderEggBlockOneStackBlock()
   );
   public static final RegistryObject<Block> SPIDER_EGG_BLOCK_TWO_STACK = REGISTRY.register(
      "spider_egg_block_two_stack", () -> new SpiderEggBlockTwoStackBlock()
   );
   public static final RegistryObject<Block> SPIDER_EGG_BLOCK_THREE_STACK = REGISTRY.register(
      "spider_egg_block_three_stack", () -> new SpiderEggBlockThreeStackBlock()
   );
}


