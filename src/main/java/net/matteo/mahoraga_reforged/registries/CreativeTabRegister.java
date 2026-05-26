package net.matteo.mahoraga_reforged.registries;

import static net.matteo.mahoraga_reforged.registries.ItemRegistry.WHEEL_HELMET;

import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.eventbus.api.IEventBus;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.network.chat.Component;

@EventBusSubscriber(bus = Bus.MOD)
public class CreativeTabRegister {
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "mahoraga_reforged");

    @SubscribeEvent
    public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
        if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
            tabData.accept(ItemRegistry.WHEEL_HELMET.get());
        }
    }

    @SuppressWarnings("unused") //Don't worry this is very much used.
    public static final RegistryObject<CreativeModeTab> MAHOGARA_WHEEL_TAB = REGISTRY.register("mahogara_wheel", () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
            .icon(() -> WHEEL_HELMET.get().asItem().getDefaultInstance())
            .title(Component.literal("Mahoraga Wheel"))
            .displayItems((ctx, entry) -> entry.accept(WHEEL_HELMET.get())).build());
}
