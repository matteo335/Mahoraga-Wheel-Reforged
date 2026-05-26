package net.matteo.mahoraga_reforged.registries;

import net.matteo.mahoraga_reforged.MahoragaReforged;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.utils.CuriosUtils;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

@EventBusSubscriber
public class ArmorAnimationFactory {
/*
    @SubscribeEvent
    public static void animatedArmors(TickEvent.PlayerTickEvent event) {
        ItemStack head = event.player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack curios = CuriosUtils.getStack(event.player);

        if (event.phase == Phase.END) {
            if (head.getItem() instanceof WheelItem wheel && !head.getOrCreateTag().getString("geckoAnim").isEmpty()) {
                head.getOrCreateTag().putString("geckoAnim", "");
                wheel.animationprocedure = head.getOrCreateTag().getString("geckoAnim");
                MahoragaReforged.LOGGER.info("alright");
            } else if (curios.getItem() instanceof WheelItem wheel && !curios.getOrCreateTag().getString("geckoAnim").isEmpty()) {
                curios.getOrCreateTag().putString("geckoAnim", "");
                wheel.animationprocedure = curios.getOrCreateTag().getString("geckoAnim");
                MahoragaReforged.LOGGER.info("yep!");
            }
        }

    }

 */
}