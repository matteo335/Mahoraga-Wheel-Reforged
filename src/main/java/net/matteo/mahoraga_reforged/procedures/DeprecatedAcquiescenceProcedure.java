package net.matteo.mahoraga_reforged.procedures;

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
public class DeprecatedAcquiescenceProcedure {

    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        execute(event.getEntity().level(), event.getEntity());
    }


    private static void execute(LevelAccessor world, Entity entity) {
        if (entity != null) {
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (entity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem()) {
                ItemStack var10002;
                if (entity instanceof LivingEntity) {
                    LivingEntity _entGetArmor = (LivingEntity)entity;
                    var10002 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var10002 = ItemStack.EMPTY;
                }

                WheelHelmetTickEventProcedure.execute(world, entity, var10002);
            }

        }
    }
}