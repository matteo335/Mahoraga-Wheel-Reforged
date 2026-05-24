package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.ItemRegistry;

import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;

@EventBusSubscriber
public class EntityH2HProcedure {
    @SubscribeEvent
    public static void onEntityDeath(LivingDeathEvent event) {
        if (event != null && event.getEntity() != null) {
            execute(event.getEntity(), event.getSource().getEntity());
        }
    }

    private static void execute(Entity entity, Entity sourceentity) {
        if (entity != null && sourceentity != null) {
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (entity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem()) {
                if (entity instanceof Monster) {
                    label76: {
                        if (sourceentity instanceof ServerPlayer _plr3) {
                            if (_plr3.level() instanceof ServerLevel && _plr3.getAdvancements().getOrStartProgress(_plr3.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:save_me_mahoraga"))).isDone()) {
                                break label76;
                            }
                        }

                        if (new Object() {
                            public boolean checkGamemode(Entity _ent) {
                                if (_ent instanceof ServerPlayer _serverPlayer) {
                                    return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.SURVIVAL;
                                } else if (_ent.level().isClientSide() && _ent instanceof Player _player) {
                                    return Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.SURVIVAL;
                                } else {
                                    return false;
                                }
                            }
                        }.checkGamemode(sourceentity) && !(entity instanceof Warden) && sourceentity instanceof ServerPlayer _player) {
                            Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:no_longer_potential_man"));
                            AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                            if (!_ap.isDone()) {
                                for(String criteria : _ap.getRemainingCriteria()) {
                                    _player.getAdvancements().award(_adv, criteria);
                                }
                            }
                        }
                    }
                }

                if (entity instanceof Warden) {
                    if (sourceentity instanceof ServerPlayer _plr8) {
                        if (_plr8.level() instanceof ServerLevel && _plr8.getAdvancements().getOrStartProgress(_plr8.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:save_me_mahoraga"))).isDone()) {
                            return;
                        }
                    }

                    if (new Object() {
                        public boolean checkGamemode(Entity _ent) {
                            if (_ent instanceof ServerPlayer _serverPlayer) {
                                return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.SURVIVAL;
                            } else if (_ent.level().isClientSide() && _ent instanceof Player _player) {
                                return Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.SURVIVAL;
                            } else {
                                return false;
                            }
                        }
                    }.checkGamemode(sourceentity) && sourceentity instanceof ServerPlayer _player) {
                        Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:surpassing_gojo"));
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