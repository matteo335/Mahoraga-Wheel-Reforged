package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.utils.CuriosUtils;

import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;

@SuppressWarnings("removal")
@EventBusSubscriber
public class DeicideProcedure {

    @SubscribeEvent
    public static void onEntitySetsAttackTarget(LivingChangeTargetEvent event) {
        execute(event.getEntity().level(), event.getOriginalTarget(), event.getEntity());
    }

    private static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
        if (entity == null && sourceentity == null) return;
        if (!(sourceentity instanceof LivingEntity livingEntity)) return;

        if ((livingEntity.getItemBySlot(EquipmentSlot.HEAD).getItem() == ItemRegistry.WHEEL.get() || CuriosUtils.getStack(livingEntity).getItem() == ItemRegistry.WHEEL.get()) && !(sourceentity instanceof Player) && (new Object() {
            public boolean checkGamemode() {
                if (entity instanceof ServerPlayer serverPlayer) {
                    return serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                } else if (entity.level().isClientSide() && entity instanceof Player player) {
                    return Minecraft.getInstance().getConnection().getPlayerInfo(player.getGameProfile().getId()) != null && Minecraft.getInstance().getConnection().getPlayerInfo(player.getGameProfile().getId()).getGameMode() == GameType.CREATIVE;
                } else {
                    return false;
                }
            }
        }).checkGamemode()) {
            Vec3 _center = new Vec3(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ());

            for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, (new AABB(_center, _center)).inflate(4.5F), (e) -> true).stream().sorted(Comparator.comparingDouble((_entcnd) -> _entcnd.distanceToSqr(_center))).toList()) {
                if (entity == entityiterator) {
                    if (entity instanceof ServerPlayer _player) _player.setGameMode(GameType.SURVIVAL);

                    if (entity instanceof Player _player) {
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("The divine power of an Enlightened being has stripped you of your power!!!"), false);
                        }
                    }

                    ItemStack var16;
                    if (sourceentity instanceof LivingEntity _entGetArmor) {
                        var16 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var16 = ItemStack.EMPTY;
                    }

                    Item var12 = var16.getItem();
                    if (var12 instanceof WheelItem) {
                        if (sourceentity instanceof LivingEntity _entGetArmor) {
                            var16 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        }

                        var16.getOrCreateTag().putString("geckoAnim", "rotate");
                    }

                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.HOSTILE, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.HOSTILE, 1.0F, 1.0F, false);
                        }
                    }
                }
            }

        }
    }
}