package net.mcreator.arachnidrancherrebuilt.init;

import net.mcreator.arachnidrancherrebuilt.ArachnidRancherRebuilt19Mod;
import net.mcreator.arachnidrancherrebuilt.network.RidingJumpKeyMessage;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent.ClientTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(bus = Bus.MOD, value = Dist.CLIENT)
public class ArachnidRancherRebuilt19ModKeyMappings {
   public static final KeyMapping RIDING_JUMP_KEY = new KeyMapping("key.arachnid_rancher_rebuilt_19.riding_jump_key", 32, "key.categories.misc") {
      private boolean isDownOld = false;

      public void setDown(boolean isDown) {
         super.setDown(isDown);
         if (this.isDownOld != isDown && isDown) {
            ArachnidRancherRebuilt19Mod.PACKET_HANDLER.sendToServer(new RidingJumpKeyMessage(0, 0));
            RidingJumpKeyMessage.pressAction(Minecraft.getInstance().player, 0, 0);
         }

         this.isDownOld = isDown;
      }
   };

   @SubscribeEvent
   public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
      event.register(RIDING_JUMP_KEY);
   }

   @EventBusSubscriber(Dist.CLIENT)
   public static class KeyEventListener {
      @SubscribeEvent
      public static void onClientTick(ClientTickEvent event) {
         if (Minecraft.getInstance().screen == null) {
            ArachnidRancherRebuilt19ModKeyMappings.RIDING_JUMP_KEY.consumeClick();
         }
      }
   }
}
