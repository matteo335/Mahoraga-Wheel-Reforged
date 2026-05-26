package net.matteo.mahoraga_reforged.utils;

import static net.matteo.mahoraga_reforged.registries.ItemRegistry.WHEEL_HELMET;

import top.theillusivec4.curios.api.CuriosApi;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class CuriosUtils {

    public static ItemStack getStack(LivingEntity entity) {
        return CuriosApi.getCuriosInventory(entity).map(slot -> slot.getStacksHandler("mahoraga_wheel").map(stack ->
                stack.getStacks().getStackInSlot(0)).orElse(ItemStack.EMPTY)).orElse(ItemStack.EMPTY);
    }
}
