package net.mcreator.arachnidrancherrebuilt;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.AbstractMap.SimpleEntry;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModBlockEntities;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModBlocks;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModEntities;
import net.mcreator.arachnidrancherrebuilt.init.ArachnidRancherRebuilt19ModItems;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.NetworkEvent.Context;
import net.minecraftforge.network.simple.SimpleChannel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("arachnid_rancher_rebuilt_19")
public class ArachnidRancherRebuilt19Mod {
   public static final Logger LOGGER = LogManager.getLogger(ArachnidRancherRebuilt19Mod.class);
   public static final String MODID = "arachnid_rancher_rebuilt_19";
   private static final String PROTOCOL_VERSION = "1";
   public static final SimpleChannel PACKET_HANDLER = NetworkRegistry.newSimpleChannel(
      new ResourceLocation("arachnid_rancher_rebuilt_19", "arachnid_rancher_rebuilt_19"), () -> "1", "1"::equals, "1"::equals
   );
   private static int messageID = 0;
   private static final Collection<SimpleEntry<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<>();

   public ArachnidRancherRebuilt19Mod() {
      MinecraftForge.EVENT_BUS.register(this);
      IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
      bus.addListener(this::addCreativeTabEntries);
      ArachnidRancherRebuilt19ModBlocks.REGISTRY.register(bus);
      ArachnidRancherRebuilt19ModItems.REGISTRY.register(bus);
      ArachnidRancherRebuilt19ModEntities.REGISTRY.register(bus);
      ArachnidRancherRebuilt19ModBlockEntities.REGISTRY.register(bus);
   }

   public static <T> void addNetworkMessage(
      Class<T> messageType, BiConsumer<T, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, T> decoder, BiConsumer<T, Supplier<Context>> messageConsumer
   ) {
      PACKET_HANDLER.registerMessage(messageID, messageType, encoder, decoder, messageConsumer);
      messageID++;
   }

   public static void queueServerWork(int tick, Runnable action) {
      workQueue.add(new SimpleEntry<>(action, tick));
   }

   private void addCreativeTabEntries(BuildCreativeModeTabContentsEvent event) {
      if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
         event.accept(ArachnidRancherRebuilt19ModItems.BASE_DOMESTIC_SPIDER_SPAWN_EGG.get());
         event.accept(ArachnidRancherRebuilt19ModItems.DOMESTIC_SPIDERLING_SPAWN_EGG.get());
         event.accept(ArachnidRancherRebuilt19ModItems.BONE_SPIDER_SPAWN_EGG.get());
         event.accept(ArachnidRancherRebuilt19ModItems.FLESH_SPIDER_SPAWN_EGG.get());
         event.accept(ArachnidRancherRebuilt19ModItems.BLAZE_SPIDER_SPAWN_EGG.get());
         event.accept(ArachnidRancherRebuilt19ModItems.RIDING_SPIDER_SPAWN_EGG.get());
      } else if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
         event.accept(ArachnidRancherRebuilt19ModItems.SPIDER_EGG_BLOCK_ONE_STACK.get());
         event.accept(ArachnidRancherRebuilt19ModItems.SPIDER_EGG_BLOCK_TWO_STACK.get());
         event.accept(ArachnidRancherRebuilt19ModItems.SPIDER_EGG_BLOCK_THREE_STACK.get());
      } else if (event.getTabKey() == CreativeModeTabs.COMBAT) {
         event.accept(ArachnidRancherRebuilt19ModItems.WEBSLINGER.get());
      } else if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
         event.accept(ArachnidRancherRebuilt19ModItems.TAMING_STICK.get());
         event.accept(ArachnidRancherRebuilt19ModItems.HEALTH_STICK.get());
         event.accept(ArachnidRancherRebuilt19ModItems.PLACEHOLDER_TESTING_WAND.get());
         event.accept(ArachnidRancherRebuilt19ModItems.SPIDER_EGG_ITEM.get());
      }
   }

   @SubscribeEvent
   public void tick(ServerTickEvent event) {
      if (event.phase == Phase.END) {
         List<SimpleEntry<Runnable, Integer>> actions = new ArrayList<>();
         workQueue.forEach(work -> {
            work.setValue(work.getValue() - 1);
            if (work.getValue() == 0) {
               actions.add((SimpleEntry<Runnable, Integer>)work);
            }
         });
         actions.forEach(e -> e.getKey().run());
         workQueue.removeAll(actions);
      }
   }
}
