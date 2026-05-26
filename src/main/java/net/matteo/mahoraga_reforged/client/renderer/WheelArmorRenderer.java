package net.matteo.mahoraga_reforged.client.renderer;

import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.item.model.WheelModel;

import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

//Eventually useful for layer
public class WheelArmorRenderer extends GeoArmorRenderer<WheelItem> {
    public WheelArmorRenderer() {
        super(new WheelModel());
        this.head = new GeoBone( null, "bipedHead", false, 0.0, false, false);
        this.body = new GeoBone(null, "", false, 0.0, false, false);
        this.rightArm = new GeoBone(null, "", false, 0.0, false, false);
        this.leftArm = new GeoBone(null, "", false, 0.0, false, false);
        this.rightLeg = new GeoBone(null, "", false, 0.0, false, false);
        this.leftLeg = new GeoBone(null, "", false, 0.0, false, false);
        this.rightBoot = new GeoBone(null, "", false, 0.0, false, false);
        this.leftBoot = new GeoBone(null, "", false, 0.0, false, false);
    }

    public RenderType getRenderType(WheelItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent(this.getTextureLocation(animatable));
    }
}
