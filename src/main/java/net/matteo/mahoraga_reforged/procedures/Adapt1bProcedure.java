package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event.Result;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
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
import net.minecraft.world.level.block.Blocks;

@EventBusSubscriber
public class Adapt1bProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            execute(event, event.getEntity().level(), event.getSource(), event.getEntity());
        }
    }

    private static void execute(Event event, LevelAccessor world, DamageSource damagesource, Entity entity) {
        if (damagesource != null && entity != null) {
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (entity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem()) {
                if (damagesource.is(DamageTypes.FALL)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.falladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for fall damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt < (double) 600.0F) {
                        double _setval = (double) Math.round(1.04 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.falladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt > (double) 600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for fall damage!"), false);
                                }
                            }

                            ItemStack var346;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var346 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var346 = ItemStack.EMPTY;
                            }

                            Item var294 = var346.getItem();
                            if (var294 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var294;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var346 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var346 = ItemStack.EMPTY;
                                    }

                                    var346.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt < (double) 3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.04 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.falladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt > (double) 3600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for fall damage!"), false);
                                }
                            }

                            ItemStack var344;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var344 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var344 = ItemStack.EMPTY;
                            }

                            Item var293 = var344.getItem();
                            if (var293 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var293;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var344 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var344 = ItemStack.EMPTY;
                                    }

                                    var344.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt < (double) 12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.04 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.falladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt > (double) 12000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for fall damage!"), false);
                                }
                            }

                            ItemStack var342;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var342 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var342 = ItemStack.EMPTY;
                            }

                            Item var292 = var342.getItem();
                            if (var292 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var292;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var342 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var342 = ItemStack.EMPTY;
                                    }

                                    var342.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt < (double) 48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.04 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.falladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt > (double) 48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for fall damage!"), false);
                                }
                            }

                            ItemStack var340;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var340 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var340 = ItemStack.EMPTY;
                            }

                            Item var291 = var340.getItem();
                            if (var291 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var291;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var340 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var340 = ItemStack.EMPTY;
                                    }

                                    var340.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt < (double) 120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.04 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.falladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt > (double) 120000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for fall damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer _player) {
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for (String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }

                            ItemStack var338;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var338 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var338 = ItemStack.EMPTY;
                            }

                            Item var290 = var338.getItem();
                            if (var290 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var290;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var338 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var338 = ItemStack.EMPTY;
                                    }

                                    var338.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt >= (double) 120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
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

                if (damagesource.is(DamageTypes.FALLING_BLOCK)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingblockadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for debris damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt < (double) 600.0F) {
                        double _setval = (double) Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingblockadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt > (double) 600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for debris damage!"), false);
                                }
                            }

                            ItemStack var356;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var356 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var356 = ItemStack.EMPTY;
                            }

                            Item var300 = var356.getItem();
                            if (var300 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var300;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var356 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var356 = ItemStack.EMPTY;
                                    }

                                    var356.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt < (double) 3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingblockadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt > (double) 3600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for debris damage!"), false);
                                }
                            }

                            ItemStack var354;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var354 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var354 = ItemStack.EMPTY;
                            }

                            Item var299 = var354.getItem();
                            if (var299 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var299;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var354 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var354 = ItemStack.EMPTY;
                                    }

                                    var354.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt < (double) 12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingblockadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt > (double) 12000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for debris damage!"), false);
                                }
                            }

                            ItemStack var352;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var352 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var352 = ItemStack.EMPTY;
                            }

                            Item var298 = var352.getItem();
                            if (var298 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var298;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var352 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var352 = ItemStack.EMPTY;
                                    }

                                    var352.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt < (double) 48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingblockadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt > (double) 48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for debris damage!"), false);
                                }
                            }

                            ItemStack var350;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var350 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var350 = ItemStack.EMPTY;
                            }

                            Item var297 = var350.getItem();
                            if (var297 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var297;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var350 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var350 = ItemStack.EMPTY;
                                    }

                                    var350.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt < (double) 120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingblockadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt > (double) 120000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for debris damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer) {
                                ServerPlayer _player = (ServerPlayer) entity;
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for (String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }

                            ItemStack var348;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var348 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var348 = ItemStack.EMPTY;
                            }

                            Item var296 = var348.getItem();
                            if (var296 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var296;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var348 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var348 = ItemStack.EMPTY;
                                    }

                                    var348.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt >= (double) 120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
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

                if (damagesource.is(DamageTypes.FALLING_STALACTITE)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingstaladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player) entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for stalactite damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt < (double) 600.0F) {
                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingstaladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt > (double) 600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for stalactite damage!"), false);
                                }
                            }

                            ItemStack var366;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var366 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var366 = ItemStack.EMPTY;
                            }

                            Item var306 = var366.getItem();
                            if (var306 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var306;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var366 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var366 = ItemStack.EMPTY;
                                    }

                                    var366.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt < (double) 3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingstaladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt > (double) 3600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for stalactite damage!"), false);
                                }
                            }

                            ItemStack var364;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var364 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var364 = ItemStack.EMPTY;
                            }

                            Item var305 = var364.getItem();
                            if (var305 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var305;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var364 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var364 = ItemStack.EMPTY;
                                    }

                                    var364.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt < (double) 12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingstaladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt > (double) 12000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for stalactite damage!"), false);
                                }
                            }

                            ItemStack var362;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var362 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var362 = ItemStack.EMPTY;
                            }

                            Item var304 = var362.getItem();
                            if (var304 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var304;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var362 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var362 = ItemStack.EMPTY;
                                    }

                                    var362.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt < (double) 48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingstaladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt > (double) 48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for stalactite damage!"), false);
                                }
                            }

                            ItemStack var360;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var360 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var360 = ItemStack.EMPTY;
                            }

                            Item var303 = var360.getItem();
                            if (var303 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var303;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var360 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var360 = ItemStack.EMPTY;
                                    }

                                    var360.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt < (double) 120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingstaladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt > (double) 120000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for stalactite damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer) {
                                ServerPlayer _player = (ServerPlayer) entity;
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for (String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }

                            ItemStack var358;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var358 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var358 = ItemStack.EMPTY;
                            }

                            Item var302 = var358.getItem();
                            if (var302 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var302;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var358 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var358 = ItemStack.EMPTY;
                                    }

                                    var358.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt >= (double) 120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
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

                if (damagesource.is(DamageTypes.FIREBALL)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireballadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player) entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for fireball damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt < (double) 600.0F) {
                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireballadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt > (double) 600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for fireball damage!"), false);
                                }
                            }

                            ItemStack var376;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var376 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var376 = ItemStack.EMPTY;
                            }

                            Item var312 = var376.getItem();
                            if (var312 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var312;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var376 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var376 = ItemStack.EMPTY;
                                    }

                                    var376.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt < (double) 3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireballadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt > (double) 3600.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for fireball damage!"), false);
                                }
                            }

                            ItemStack var374;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var374 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var374 = ItemStack.EMPTY;
                            }

                            Item var311 = var374.getItem();
                            if (var311 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var311;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var374 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var374 = ItemStack.EMPTY;
                                    }

                                    var374.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt < (double) 12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireballadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt > (double) 12000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for fireball damage!"), false);
                                }
                            }

                            ItemStack var372;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var372 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var372 = ItemStack.EMPTY;
                            }

                            Item var310 = var372.getItem();
                            if (var310 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var310;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var372 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var372 = ItemStack.EMPTY;
                                    }

                                    var372.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt < (double) 48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireballadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt > (double) 48000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for fireball damage!"), false);
                                }
                            }

                            ItemStack var370;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var370 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var370 = ItemStack.EMPTY;
                            }

                            Item var309 = var370.getItem();
                            if (var309 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var309;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var370 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var370 = ItemStack.EMPTY;
                                    }

                                    var370.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt < (double) 120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireballadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt > (double) 120000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for fireball damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer _player) {
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for (String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }

                            ItemStack var368;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var368 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var368 = ItemStack.EMPTY;
                            }

                            Item var308 = var368.getItem();
                            if (var308 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var308;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var368 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var368 = ItemStack.EMPTY;
                                    }

                                    var368.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt >= (double) 120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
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

                if (damagesource.is(DamageTypes.FIREWORKS)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireworkadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for firework damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt < (double) 600.0F) {
                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireworkadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt > (double) 600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for firework damage!"), false);
                                }
                            }

                            ItemStack var386;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var386 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var386 = ItemStack.EMPTY;
                            }

                            Item var318 = var386.getItem();
                            if (var318 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var318;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var386 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var386 = ItemStack.EMPTY;
                                    }

                                    var386.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt < (double) 3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireworkadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt > (double) 3600.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for firework damage!"), false);
                                }
                            }

                            ItemStack var384;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var384 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var384 = ItemStack.EMPTY;
                            }

                            Item var317 = var384.getItem();
                            if (var317 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var317;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var384 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var384 = ItemStack.EMPTY;
                                    }

                                    var384.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt < (double) 12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireworkadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt > (double) 12000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide())
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for firework damage!"), false);
                            }

                            ItemStack var382;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var382 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var382 = ItemStack.EMPTY;
                            }

                            Item var316 = var382.getItem();
                            if (var316 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var316;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var382 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var382 = ItemStack.EMPTY;
                                    }

                                    var382.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt < (double) 48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireworkadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt > (double) 48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for firework damage!"), false);
                                }
                            }

                            ItemStack var380;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var380 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var380 = ItemStack.EMPTY;
                            }

                            Item var315 = var380.getItem();
                            if (var315 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var315;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var380 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var380 = ItemStack.EMPTY;
                                    }

                                    var380.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt < (double) 120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireworkadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt > (double) 120000.0F) {
                            if (entity instanceof Player _player && !_player.level().isClientSide())
                                _player.displayClientMessage(Component.literal("Full adaptation gained for firework damage!"), false);

                            if (entity instanceof ServerPlayer) {
                                ServerPlayer _player = (ServerPlayer) entity;
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for (String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }

                            ItemStack var378;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var378 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var378 = ItemStack.EMPTY;
                            }

                            Item var314 = var378.getItem();
                            if (var314 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var314;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var378 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var378 = ItemStack.EMPTY;
                                    }

                                    var378.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt >= (double) 120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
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

                if (damagesource.is(DamageTypes.FLY_INTO_WALL)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.flyintowalladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player) entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for velocity damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt < (double) 600.0F) {
                        double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.flyintowalladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt > (double) 600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for velocity damage!"), false);
                                }
                            }

                            ItemStack var396;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var396 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var396 = ItemStack.EMPTY;
                            }

                            Item var324 = var396.getItem();
                            if (var324 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var324;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var396 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var396 = ItemStack.EMPTY;
                                    }

                                    var396.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt < (double) 3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.flyintowalladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt > (double) 3600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for velocity damage!"), false);
                                }
                            }

                            ItemStack var394;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var394 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var394 = ItemStack.EMPTY;
                            }

                            Item var323 = var394.getItem();
                            if (var323 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var323;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var394 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var394 = ItemStack.EMPTY;
                                    }

                                    var394.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt < (double) 12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.flyintowalladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt > (double) 12000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for velocity damage!"), false);
                                }
                            }

                            ItemStack var392;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var392 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var392 = ItemStack.EMPTY;
                            }

                            Item var322 = var392.getItem();
                            if (var322 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var322;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var392 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var392 = ItemStack.EMPTY;
                                    }

                                    var392.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt < (double) 48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.flyintowalladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt > (double) 48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for velocity damage!"), false);
                                }
                            }

                            ItemStack var390;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var390 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var390 = ItemStack.EMPTY;
                            }

                            Item var321 = var390.getItem();
                            if (var321 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var321;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var390 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var390 = ItemStack.EMPTY;
                                    }

                                    var390.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt < (double) 120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.flyintowalladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt > (double) 120000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for velocity damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer) {
                                ServerPlayer _player = (ServerPlayer) entity;
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for (String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }

                            ItemStack var388;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var388 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var388 = ItemStack.EMPTY;
                            }

                            Item var320 = var388.getItem();
                            if (var320 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var320;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var388 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var388 = ItemStack.EMPTY;
                                    }

                                    var388.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt >= (double) 120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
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

                if (damagesource.is(DamageTypes.FREEZE)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.freezeadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player) entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for freeze damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt < (double) 600.0F) {
                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.freezeadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt > (double) 600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for freeze damage!"), false);
                                }
                            }

                            ItemStack var398;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var398 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var398 = ItemStack.EMPTY;
                            }

                            Item var325 = var398.getItem();
                            if (var325 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var325;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var398 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var398 = ItemStack.EMPTY;
                                    }

                                    var398.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt < (double) 3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.freezeadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt > (double) 3600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for freeze damage!"), false);
                                }
                            }

                            ItemStack var400;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var400 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var400 = ItemStack.EMPTY;
                            }

                            Item var326 = var400.getItem();
                            if (var326 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var326;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var400 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var400 = ItemStack.EMPTY;
                                    }

                                    var400.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt < (double) 12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.freezeadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt > (double) 12000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for freeze damage!"), false);
                                }
                            }

                            ItemStack var402;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var402 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var402 = ItemStack.EMPTY;
                            }

                            Item var327 = var402.getItem();
                            if (var327 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var327;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var402 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var402 = ItemStack.EMPTY;
                                    }

                                    var402.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt < (double) 48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.freezeadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt > (double) 48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for freeze damage!"), false);
                                }
                            }

                            ItemStack var404;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var404 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var404 = ItemStack.EMPTY;
                            }

                            Item var328 = var404.getItem();
                            if (var328 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var328;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var404 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var404 = ItemStack.EMPTY;
                                    }

                                    var404.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt < (double) 120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.freezeadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt > (double) 120000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player) entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for freeze damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer) {
                                ServerPlayer _player = (ServerPlayer) entity;
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for (String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }

                            ItemStack var406;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var406 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var406 = ItemStack.EMPTY;
                            }

                            Item var330 = var406.getItem();
                            if (var330 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var330;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var406 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var406 = ItemStack.EMPTY;
                                    }

                                    var406.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt >= (double) 120000.0F) {
                        for (Direction directioniterator : Direction.values()) {
                            if (Blocks.POWDER_SNOW == world.getBlockState(BlockPos.containing((double) directioniterator.getStepX() + entity.getX(), entity.getY() + (double) directioniterator.getStepY(), (double) directioniterator.getStepZ() + entity.getZ())).getBlock()) {
                                world.destroyBlock(BlockPos.containing((double) directioniterator.getStepX() + entity.getX(), entity.getY() + (double) directioniterator.getStepY(), (double) directioniterator.getStepZ() + entity.getZ()), false);
                            }
                        }

                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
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