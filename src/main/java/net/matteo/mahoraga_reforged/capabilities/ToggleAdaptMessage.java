package net.matteo.mahoraga_reforged.capabilities;

import net.matteo.mahoraga_reforged.procedures.ToggleAdaptOnKeyReleasedProcedure;
import net.matteo.mahoraga_reforged.MahoragaReforged;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkEvent;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

@EventBusSubscriber(bus = Bus.MOD)
public class ToggleAdaptMessage {
    int type;

    public ToggleAdaptMessage(int type) {
        this.type = type;
    }

    public ToggleAdaptMessage(FriendlyByteBuf buffer) {
        this.type = buffer.readInt();
    }

    public static void buffer(ToggleAdaptMessage message, FriendlyByteBuf buffer) {
        buffer.writeInt(message.type);
    }

    public static void handler(ToggleAdaptMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> pressAction(context.getSender(), message.type));
        context.setPacketHandled(true);
    }

    public static void pressAction(Player entity, int type) {
        Level world = entity.level();

        if (world.hasChunkAt(entity.blockPosition())) {
            if (type == 1) {
                ToggleAdaptOnKeyReleasedProcedure.execute(world, entity);
            }

        }
    }

    @SubscribeEvent
    public static void registerMessage(FMLCommonSetupEvent event) {
        MahoragaReforged.addNetworkMessage(ToggleAdaptMessage.class, ToggleAdaptMessage::buffer, ToggleAdaptMessage::new, ToggleAdaptMessage::handler);
    }
}
