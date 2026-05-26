package net.matteo.mahoraga_reforged.item.model;

import net.matteo.mahoraga_reforged.item.WheelItem;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

@SuppressWarnings("removal")
public class WheelModel extends GeoModel<WheelItem> {
    public ResourceLocation getAnimationResource(WheelItem object) {
        return new ResourceLocation("mahoraga_reforged", "animations/wheel.animation.json");
    }

    public ResourceLocation getModelResource(WheelItem object) {
        return new ResourceLocation("mahoraga_reforged", "geo/wheel.geo.json");
    }

    public ResourceLocation getTextureResource(WheelItem object) {
        return new ResourceLocation("mahoraga_reforged", "textures/item/mwheel.png");
    }
}