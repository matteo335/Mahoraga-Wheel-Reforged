package net.matteo.mahoraga_reforged.procedures;


import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event.Result;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.eventbus.api.Event;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap.Types;

@EventBusSubscriber
public class Adapt2aProcedure {

    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            execute(event, event.getEntity().level(), event.getSource(), event.getEntity());
        }
    }

    private static void execute(Event event,LevelAccessor world, DamageSource damagesource, Entity entity) {
        if (damagesource != null && entity != null) {
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (entity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem()) {
                if (damagesource.is(DamageTypes.MOB_PROJECTILE)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobprojectileadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for mob projectile damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.085 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobprojectileadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt > (double)600.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for mob projectile damage!"), false);
                                }
                            }

                            ItemStack var213;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var213 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var213 = ItemStack.EMPTY;
                            }

                            Item var180 = var213.getItem();
                            if (var180 instanceof WheelItem armor) {
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity _entGetArmor) {
                                        var213 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var213 = ItemStack.EMPTY;
                                    }

                                    var213.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.085 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobprojectileadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt > (double)3600.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for mob projectile damage!"), false);
                                }
                            }

                            ItemStack var211;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var211 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var211 = ItemStack.EMPTY;
                            }

                            Item var179 = var211.getItem();
                            if (var179 instanceof WheelItem armor) {
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity _entGetArmor) {
                                        var211 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var211 = ItemStack.EMPTY;
                                    }

                                    var211.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.085 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobprojectileadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt > (double)12000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for mob projectile damage!"), false);
                                }
                            }

                            ItemStack var209;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var209 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var209 = ItemStack.EMPTY;
                            }

                            Item var178 = var209.getItem();
                            if (var178 instanceof WheelItem armor) {
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity _entGetArmor) {
                                        var209 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var209 = ItemStack.EMPTY;
                                    }

                                    var209.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.085 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobprojectileadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt > (double)48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for mob projectile damage!"), false);
                                }
                            }

                            ItemStack var207;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var207 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var207 = ItemStack.EMPTY;
                            }

                            Item var177 = var207.getItem();
                            if (var177 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var177;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var207 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var207 = ItemStack.EMPTY;
                                    }

                                    var207.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.085 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobprojectileadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt > (double)120000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for mob projectile damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer) {
                                ServerPlayer _player = (ServerPlayer)entity;
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }

                            ItemStack var205;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var205 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var205 = ItemStack.EMPTY;
                            }

                            Item var176 = var205.getItem();
                            if (var176 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var176;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var205 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var205 = ItemStack.EMPTY;
                                    }

                                    var205.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt >= (double)120000.0F) {
                        if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }
                    }
                }

                if (damagesource.is(DamageTypes.ON_FIRE)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.onfireadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for burning damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.onfireadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt > (double)600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for burning damage!"), false);
                                }
                            }

                            ItemStack var223;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var223 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var223 = ItemStack.EMPTY;
                            }

                            Item var186 = var223.getItem();
                            if (var186 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var186;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var223 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var223 = ItemStack.EMPTY;
                                    }

                                    var223.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.onfireadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt > (double)3600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for burning damage!"), false);
                                }
                            }

                            ItemStack var221;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var221 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var221 = ItemStack.EMPTY;
                            }

                            Item var185 = var221.getItem();
                            if (var185 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var185;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var221 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var221 = ItemStack.EMPTY;
                                    }

                                    var221.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.onfireadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt > (double)12000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for burning damage!"), false);
                                }
                            }

                            ItemStack var219;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var219 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var219 = ItemStack.EMPTY;
                            }

                            Item var184 = var219.getItem();
                            if (var184 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var184;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var219 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var219 = ItemStack.EMPTY;
                                    }

                                    var219.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.onfireadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt > (double)48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for burning damage!"), false);
                                }
                            }

                            ItemStack var217;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var217 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var217 = ItemStack.EMPTY;
                            }

                            Item var183 = var217.getItem();
                            if (var183 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var183;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var217 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var217 = ItemStack.EMPTY;
                                    }

                                    var217.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.onfireadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt > (double)120000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for burning damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer) {
                                ServerPlayer _player = (ServerPlayer)entity;
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }

                            ItemStack var215;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var215 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var215 = ItemStack.EMPTY;
                            }

                            Item var182 = var215.getItem();
                            if (var182 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var182;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var215 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var215 = ItemStack.EMPTY;
                                    }

                                    var215.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt >= (double)120000.0F) {
                        if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }
                    }
                }

                if (damagesource.is(DamageTypes.FELL_OUT_OF_WORLD)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outofworldadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for nihilism damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outofworldadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt > (double)600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for nihilism damage!"), false);
                                }
                            }

                            ItemStack var235;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var235 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var235 = ItemStack.EMPTY;
                            }

                            Item var194 = var235.getItem();
                            if (var194 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var194;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var235 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var235 = ItemStack.EMPTY;
                                    }

                                    var235.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outofworldadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt > (double)3600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for nihilism damage!"), false);
                                }
                            }

                            ItemStack var233;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var233 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var233 = ItemStack.EMPTY;
                            }

                            Item var193 = var233.getItem();
                            if (var193 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var193;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var233 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var233 = ItemStack.EMPTY;
                                    }

                                    var233.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outofworldadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt > (double)12000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for nihilism damage!"), false);
                                }
                            }

                            ItemStack var231;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var231 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var231 = ItemStack.EMPTY;
                            }

                            Item var192 = var231.getItem();
                            if (var192 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var192;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var231 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var231 = ItemStack.EMPTY;
                                    }

                                    var231.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outofworldadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt > (double)48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for nihilism damage!"), false);
                                }
                            }

                            ItemStack var229;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var229 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var229 = ItemStack.EMPTY;
                            }

                            Item var191 = var229.getItem();
                            if (var191 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var191;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var229 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var229 = ItemStack.EMPTY;
                                    }

                                    var229.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outofworldadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt > (double)120000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for nihilism damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer) {
                                ServerPlayer _player = (ServerPlayer)entity;
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }

                            ItemStack var227;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var227 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var227 = ItemStack.EMPTY;
                            }

                            Item var190 = var227.getItem();
                            if (var190 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var190;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var227 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var227 = ItemStack.EMPTY;
                                    }

                                    var227.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt >= (double)120000.0F) {
                        if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        if (entity.getY() < (double)-65.0F) {
                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }

                            ItemStack var225;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var225 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var225 = ItemStack.EMPTY;
                            }

                            Item var187 = var225.getItem();
                            if (var187 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var187;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var225 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var225 = ItemStack.EMPTY;
                                    }

                                    var225.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, (int)entity.getX(), (int)entity.getZ()) >= -63 && world.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, (int)entity.getX(), (int)entity.getZ()) < 320) {
                                entity.teleportTo(entity.getX(), (double)world.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, (int)entity.getX(), (int)entity.getZ()), entity.getZ());
                                if (entity instanceof ServerPlayer) {
                                    ServerPlayer _serverPlayer = (ServerPlayer)entity;
                                    _serverPlayer.connection.teleport(entity.getX(), (double)world.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, (int)entity.getX(), (int)entity.getZ()), entity.getZ(), entity.getYRot(), entity.getXRot());
                                }
                            } else {
                                if (entity instanceof ServerPlayer) {
                                    ServerPlayer _player = (ServerPlayer)entity;
                                    if (!_player.level().isClientSide()) {
                                        ResourceKey<Level> destinationType = Level.OVERWORLD;
                                        if (_player.level().dimension() == destinationType) {
                                            return;
                                        }

                                        ServerLevel nextLevel = _player.server.getLevel(destinationType);
                                        if (nextLevel != null) {
                                            _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                                            _player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
                                            _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                                            for(MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                                                _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
                                            }

                                            _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                                        }
                                    }
                                }

                                entity.teleportTo((double)world.getLevelData().getXSpawn(), (double)world.getLevelData().getYSpawn(), (double)world.getLevelData().getZSpawn());
                                if (entity instanceof ServerPlayer) {
                                    ServerPlayer _serverPlayer = (ServerPlayer)entity;
                                    _serverPlayer.connection.teleport((double)world.getLevelData().getXSpawn(), (double)world.getLevelData().getYSpawn(), (double)world.getLevelData().getZSpawn(), entity.getYRot(), entity.getXRot());
                                }
                            }
                        }
                    }
                }

                if (damagesource.is(DamageTypes.OUTSIDE_BORDER)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outsideborderadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for border damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outsideborderadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt > (double)600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for border damage!"), false);
                                }
                            }

                            ItemStack var237;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var237 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var237 = ItemStack.EMPTY;
                            }

                            Item var195 = var237.getItem();
                            if (var195 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var195;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var237 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var237 = ItemStack.EMPTY;
                                    }

                                    var237.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outsideborderadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt > (double)3600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for border damage!"), false);
                                }
                            }

                            ItemStack var239;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var239 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var239 = ItemStack.EMPTY;
                            }

                            Item var196 = var239.getItem();
                            if (var196 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var196;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var239 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var239 = ItemStack.EMPTY;
                                    }

                                    var239.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outsideborderadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt > (double)12000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for border damage!"), false);
                                }
                            }

                            ItemStack var241;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var241 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var241 = ItemStack.EMPTY;
                            }

                            Item var197 = var241.getItem();
                            if (var197 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var197;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var241 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var241 = ItemStack.EMPTY;
                                    }

                                    var241.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outsideborderadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt > (double)48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for border damage!"), false);
                                }
                            }

                            ItemStack var243;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var243 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var243 = ItemStack.EMPTY;
                            }

                            Item var198 = var243.getItem();
                            if (var198 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var198;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var243 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var243 = ItemStack.EMPTY;
                                    }

                                    var243.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outsideborderadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt > (double)120000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for border damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer) {
                                ServerPlayer _player = (ServerPlayer)entity;
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }

                            ItemStack var245;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var245 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var245 = ItemStack.EMPTY;
                            }

                            Item var200 = var245.getItem();
                            if (var200 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var200;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var245 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var245 = ItemStack.EMPTY;
                                    }

                                    var245.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt >= (double)120000.0F) {
                        if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }
                    }
                }
            }

        }
    }
}