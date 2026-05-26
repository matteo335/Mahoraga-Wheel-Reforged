package net.matteo.mahoraga_reforged.registries;

import net.matteo.mahoraga_reforged.item.WheelItem;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "mahoraga_reforged");

    public static final RegistryObject<Item> WHEEL_HELMET = ITEMS.register("wheel_helmet", () -> new WheelItem(ArmorItem.Type.HELMET, (new Item.Properties()).fireResistant()));
}