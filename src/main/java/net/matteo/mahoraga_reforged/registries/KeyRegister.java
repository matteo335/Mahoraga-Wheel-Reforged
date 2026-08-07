package net.matteo.mahoraga_reforged.registries;

import net.matteo.mahoraga_reforged.MahoragaReforged;
import net.matteo.mahoraga_reforged.capabilities.ToggleAdaptMessage;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

@EventBusSubscriber(bus = Bus.MOD, value = Dist.CLIENT)
public class KeyRegister {
    public static final KeyMapping TOGGLE_ADAPT = new KeyMapping("key.mahoraga_reforged.toggle_adapt", 92, "key.categories.gameplay") {
        private boolean isDownOld = false;

        public void setDown(boolean isDown) {
            super.setDown(isDown);
            if (this.isDownOld != isDown && isDown) {
                TOGGLE_ADAPT_LASTPRESS = System.currentTimeMillis();
            } else if (this.isDownOld != isDown && !isDown) {
                int dt = (int)(System.currentTimeMillis() - TOGGLE_ADAPT_LASTPRESS);
                MahoragaReforged.PACKET_HANDLER.sendToServer(new ToggleAdaptMessage(1));
                ToggleAdaptMessage.pressAction(Minecraft.getInstance().player, 1);
            }

            this.isDownOld = isDown;
        }
    };
    private static long TOGGLE_ADAPT_LASTPRESS = 0L;

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(TOGGLE_ADAPT);
    }

    @EventBusSubscriber(Dist.CLIENT)
    public static class KeyEventListener {
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (Minecraft.getInstance().screen == null) {
                TOGGLE_ADAPT.consumeClick();
            }
        }
    }
}