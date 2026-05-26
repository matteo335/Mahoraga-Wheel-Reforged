package net.matteo.mahoraga_reforged.compats.curios;

import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

public final class GeoCurioArmorRenderer<T extends Item & GeoItem> extends GeoArmorRenderer<T> implements ICurioRenderer {
    public GeoCurioArmorRenderer(String modelPath, String texturePath) {
        this(modelPath, texturePath, null);
    }

    public GeoCurioArmorRenderer(String modelPath, String texturePath, String animationPath) {
        super(new GeoModel<>() {
            @Override
            public ResourceLocation getModelResource(T animatable) {
                return ResourceLocation.fromNamespaceAndPath("mahoraga_reforged", modelPath);
            }

            @Override
            public ResourceLocation getTextureResource(T animatable) {
                return ResourceLocation.fromNamespaceAndPath("mahoraga_reforged", texturePath);
            }

            @Override
            public ResourceLocation getAnimationResource(T animatable) {
                return animationPath == null ? null : ResourceLocation.fromNamespaceAndPath("mahoraga_reforged", animationPath);
            }
        });
    }

    @Override
    public void setupAnim(Entity entity, float v, float v1, float v2, float v3, float v4) {

    }

    @Override
    public <E extends LivingEntity, M extends EntityModel<E>> void render(ItemStack stack, SlotContext slotContext, PoseStack matrixStack, RenderLayerParent<E, M> renderLayerParent, MultiBufferSource renderTypeBuffer, int light, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        this.prepForRender(slotContext.entity(), stack, EquipmentSlot.HEAD, (HumanoidModel<?>) renderLayerParent.getModel());
        VertexConsumer consumer = renderTypeBuffer.getBuffer(RenderType.armorCutoutNoCull(this.getTextureLocation((T) stack.getItem())));
        this.renderToBuffer(matrixStack, consumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
    }
}