package net.matteo.mahoraga_reforged.events;

import net.matteo.mahoraga_reforged.procedures.WheelHelmetTickEventProcedure;
import static net.matteo.mahoraga_reforged.registries.ItemRegistry.WHEEL_HELMET;
import net.matteo.mahoraga_reforged.utils.CuriosUtils;

import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;

@EventBusSubscriber
public class EntityTickEvent {

    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();

        if (entity.getItemBySlot(EquipmentSlot.HEAD).getItem() == WHEEL_HELMET.get() || CuriosUtils.getStack(entity).getItem() == WHEEL_HELMET.get())
            WheelHelmetTickEventProcedure.execute(entity.level(), entity);
    }
}