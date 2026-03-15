package net.mcreator.arachnidrancherrebuilt.init;

import net.mcreator.arachnidrancherrebuilt.block.entity.SpiderEggBlockOneStackBlockEntity;
import net.mcreator.arachnidrancherrebuilt.block.entity.SpiderEggBlockThreeStackBlockEntity;
import net.mcreator.arachnidrancherrebuilt.block.entity.SpiderEggBlockTwoStackBlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityType.BlockEntitySupplier;
import net.minecraft.world.level.block.entity.BlockEntityType.Builder;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ArachnidRancherRebuilt19ModBlockEntities {
   public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(
      ForgeRegistries.BLOCK_ENTITY_TYPES, "arachnid_rancher_rebuilt_19"
   );
   public static final RegistryObject<BlockEntityType<?>> SPIDER_EGG_BLOCK_ONE_STACK = register(
      "spider_egg_block_one_stack", ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_ONE_STACK, SpiderEggBlockOneStackBlockEntity::new
   );
   public static final RegistryObject<BlockEntityType<?>> SPIDER_EGG_BLOCK_TWO_STACK = register(
      "spider_egg_block_two_stack", ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_TWO_STACK, SpiderEggBlockTwoStackBlockEntity::new
   );
   public static final RegistryObject<BlockEntityType<?>> SPIDER_EGG_BLOCK_THREE_STACK = register(
      "spider_egg_block_three_stack", ArachnidRancherRebuilt19ModBlocks.SPIDER_EGG_BLOCK_THREE_STACK, SpiderEggBlockThreeStackBlockEntity::new
   );

   private static RegistryObject<BlockEntityType<?>> register(String registryname, RegistryObject<Block> block, BlockEntitySupplier<?> supplier) {
      return REGISTRY.register(registryname, () -> Builder.of(supplier, new Block[]{(Block)block.get()}).build(null));
   }
}


