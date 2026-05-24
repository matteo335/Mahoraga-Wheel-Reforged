package net.matteo.mahoraga_reforged.registries;

import net.matteo.mahoraga_reforged.client.model.Modelrotating8handwheelmodel;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(bus = Bus.MOD, value = Dist.CLIENT)
public class ModelRegister {

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(Modelrotating8handwheelmodel.LAYER_LOCATION, Modelrotating8handwheelmodel::createBodyLayer);
    }
}
