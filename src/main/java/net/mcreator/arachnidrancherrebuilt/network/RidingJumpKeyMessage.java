package net.mcreator.arachnidrancherrebuilt.network;

import java.util.function.Supplier;
import net.mcreator.arachnidrancherrebuilt.ArachnidRancherRebuilt19Mod;
import net.mcreator.arachnidrancherrebuilt.procedures.RidingJumpProcedure;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkEvent.Context;

@EventBusSubscriber(bus = Bus.MOD)
public class RidingJumpKeyMessage {
   int type;
   int pressedms;

   public RidingJumpKeyMessage(int type, int pressedms) {
      this.type = type;
      this.pressedms = pressedms;
   }

   public RidingJumpKeyMessage(FriendlyByteBuf buffer) {
      this.type = buffer.readInt();
      this.pressedms = buffer.readInt();
   }

   public static void buffer(RidingJumpKeyMessage message, FriendlyByteBuf buffer) {
      buffer.writeInt(message.type);
      buffer.writeInt(message.pressedms);
   }

   public static void handler(RidingJumpKeyMessage message, Supplier<Context> contextSupplier) {
      Context context = contextSupplier.get();
      context.enqueueWork(() -> pressAction(context.getSender(), message.type, message.pressedms));
      context.setPacketHandled(true);
   }

   public static void pressAction(Player entity, int type, int pressedms) {
      Level world = entity.level();
      double x = entity.getX();
      double y = entity.getY();
      double z = entity.getZ();
      if (world.hasChunkAt(entity.blockPosition())) {
         if (type == 0) {
            RidingJumpProcedure.execute(entity);
         }
      }
   }

   @SubscribeEvent
   public static void registerMessage(FMLCommonSetupEvent event) {
      ArachnidRancherRebuilt19Mod.addNetworkMessage(
         RidingJumpKeyMessage.class, RidingJumpKeyMessage::buffer, RidingJumpKeyMessage::new, RidingJumpKeyMessage::handler
      );
   }
}


