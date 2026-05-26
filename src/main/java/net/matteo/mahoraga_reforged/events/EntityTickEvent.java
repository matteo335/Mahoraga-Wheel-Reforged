package net.matteo.mahoraga_reforged.events;

import net.matteo.mahoraga_reforged.procedures.WheelHelmetTickEventProcedure;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;

import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

@EventBusSubscriber
public class EntityTickEvent {

    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        if (event.getEntity().getItemBySlot(EquipmentSlot.HEAD).getItem() == ItemRegistry.WHEEL_HELMET.get())
            WheelHelmetTickEventProcedure.execute(event.getEntity().level(), event.getEntity());
    }
}