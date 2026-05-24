package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;

import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

@EventBusSubscriber
public class SlayMahoragasanProcedure {

    @SubscribeEvent
    public static void onRightClickEntity(PlayerInteractEvent.EntityInteract event) {
        if (event.getHand() == event.getEntity().getUsedItemHand()) {
            execute(event.getLevel(), event.getTarget(), event.getEntity());
        }
    }

    private static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
        if (entity != null && sourceentity != null) {
            if (world.getLevelData().getGameRules().getBoolean(CustomGameRulesRegister.ALLOW_ENLIGHTMENT)) {
                Object var10000 = ItemRegistry.WHEEL_HELMET.get();
                ItemStack var10001;
                if (sourceentity instanceof LivingEntity) {
                    LivingEntity _livEnt = (LivingEntity)sourceentity;
                    var10001 = _livEnt.getMainHandItem();
                } else {
                    var10001 = ItemStack.EMPTY;
                }

                if (var10000 == var10001.getItem()) {
                    Item var16 = ItemStack.EMPTY.getItem();
                    if (entity instanceof LivingEntity _entGetArmor) {
                        var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var10001 = ItemStack.EMPTY;
                    }

                    if (var16 == var10001.getItem()) {
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            _player.getInventory().armor.set(3, new ItemStack(ItemRegistry.WHEEL_HELMET.get()));
                            _player.getInventory().setChanged();
                        } else if (entity instanceof LivingEntity) {
                            LivingEntity _living = (LivingEntity)entity;
                            _living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ItemRegistry.WHEEL_HELMET.get()));
                        }

                        Object var17 = ItemRegistry.WHEEL_HELMET.get();
                        if (entity instanceof LivingEntity) {
                            LivingEntity _entGetArmor = (LivingEntity)entity;
                            var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var10001 = ItemStack.EMPTY;
                        }

                        if (var17 == var10001.getItem()) {
                            ItemStack var18;
                            if (sourceentity instanceof LivingEntity) {
                                LivingEntity _livEnt = (LivingEntity)sourceentity;
                                var18 = _livEnt.getMainHandItem();
                            } else {
                                var18 = ItemStack.EMPTY;
                            }

                            var18.shrink(1);
                            if (sourceentity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)sourceentity;
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, false, false));
                                }
                            }

                            if (sourceentity instanceof ServerPlayer) {
                                ServerPlayer _player = (ServerPlayer)sourceentity;
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:forbidden_ritual"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }
                        }
                    }
                }
            }

        }
    }
}
