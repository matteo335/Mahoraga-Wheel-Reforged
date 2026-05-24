package net.matteo.mahoraga_reforged.registries;

import net.matteo.mahoraga_reforged.item.WheelItem;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

@EventBusSubscriber
public class ArmorAnimationFactory {

    @SubscribeEvent
    public static void animatedArmors(TickEvent.PlayerTickEvent event) {
        String animation = "";
        if (event.phase == Phase.END) {
            if (event.player.getItemBySlot(EquipmentSlot.HEAD).getItem() != ItemStack.EMPTY.getItem() && event.player.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof GeoItem && !event.player.getItemBySlot(EquipmentSlot.HEAD).getOrCreateTag().getString("geckoAnim").equals("")) {
                animation = event.player.getItemBySlot(EquipmentSlot.HEAD).getOrCreateTag().getString("geckoAnim");
                event.player.getItemBySlot(EquipmentSlot.HEAD).getOrCreateTag().putString("geckoAnim", "");
                Item var3 = event.player.getItemBySlot(EquipmentSlot.HEAD).getItem();
                if (var3 instanceof WheelItem) {
                    WheelItem animatable = (WheelItem)var3;
                    if (event.player.level().isClientSide()) {
                        animatable.animationprocedure = animation;
                    }
                }
            }

            if (event.player.getItemBySlot(EquipmentSlot.CHEST).getItem() != ItemStack.EMPTY.getItem() && event.player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof GeoItem && !event.player.getItemBySlot(EquipmentSlot.CHEST).getOrCreateTag().getString("geckoAnim").equals("")) {
                animation = event.player.getItemBySlot(EquipmentSlot.CHEST).getOrCreateTag().getString("geckoAnim");
                event.player.getItemBySlot(EquipmentSlot.CHEST).getOrCreateTag().putString("geckoAnim", "");
                Item var11 = event.player.getItemBySlot(EquipmentSlot.CHEST).getItem();
                if (var11 instanceof WheelItem) {
                    WheelItem animatable = (WheelItem)var11;
                    if (event.player.level().isClientSide()) {
                        animatable.animationprocedure = animation;
                    }
                }
            }

            if (event.player.getItemBySlot(EquipmentSlot.LEGS).getItem() != ItemStack.EMPTY.getItem() && event.player.getItemBySlot(EquipmentSlot.LEGS).getItem() instanceof GeoItem && !event.player.getItemBySlot(EquipmentSlot.LEGS).getOrCreateTag().getString("geckoAnim").equals("")) {
                animation = event.player.getItemBySlot(EquipmentSlot.LEGS).getOrCreateTag().getString("geckoAnim");
                event.player.getItemBySlot(EquipmentSlot.LEGS).getOrCreateTag().putString("geckoAnim", "");
                Item var12 = event.player.getItemBySlot(EquipmentSlot.LEGS).getItem();
                if (var12 instanceof WheelItem) {
                    WheelItem animatable = (WheelItem)var12;
                    if (event.player.level().isClientSide()) {
                        animatable.animationprocedure = animation;
                    }
                }
            }

            if (event.player.getItemBySlot(EquipmentSlot.FEET).getItem() != ItemStack.EMPTY.getItem() && event.player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof GeoItem && !event.player.getItemBySlot(EquipmentSlot.FEET).getOrCreateTag().getString("geckoAnim").equals("")) {
                animation = event.player.getItemBySlot(EquipmentSlot.FEET).getOrCreateTag().getString("geckoAnim");
                event.player.getItemBySlot(EquipmentSlot.FEET).getOrCreateTag().putString("geckoAnim", "");
                Item var13 = event.player.getItemBySlot(EquipmentSlot.FEET).getItem();
                if (var13 instanceof WheelItem) {
                    WheelItem animatable = (WheelItem)var13;
                    if (event.player.level().isClientSide()) {
                        animatable.animationprocedure = animation;
                    }
                }
            }
        }

    }
}