package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.registries.ForgeRegistries;

public class PotionAdaptingProcedure {
    public static void execute(LevelAccessor world, Entity entity) {
        if (entity != null) {
            double amp = 0.0F;
            double length = 0.0F;
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (entity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem()) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt >= (double) 150000.0F) {
                    int var148;
                    if (entity instanceof Player _plr) {
                        var148 = _plr.getFoodData().getFoodLevel();
                    } else {
                        var148 = 0;
                    }

                    if (6 >= var148) {
                        if (world instanceof Level _level) {
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                            } else {
                                _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                            }
                        }

                        ItemStack var113;
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var113 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var113 = ItemStack.EMPTY;
                        }

                        Item var11 = var113.getItem();
                        if (var11 instanceof WheelItem) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity) entity;
                                var113 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var113 = ItemStack.EMPTY;
                            }

                            var113.getOrCreateTag().putString("geckoAnim", "rotate");
                        }

                        if (entity instanceof Player _player) {
                            _player.getFoodData().setFoodLevel(20);
                        }
                    }
                }

                if (entity instanceof LivingEntity _livEnt10) {
                    if (_livEnt10.hasEffect(MobEffects.BAD_OMEN)) {
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt >= (double) Mth.nextInt(RandomSource.create(), 0, 1200000)) {
                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }

                            ItemStack var116;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var116 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var116 = ItemStack.EMPTY;
                            }

                            Item var102 = var116.getItem();
                            if (var102 instanceof WheelItem) {
                                if (entity instanceof LivingEntity _entGetArmor) {
                                    var116 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var116 = ItemStack.EMPTY;
                                }

                                var116.getOrCreateTag().putString("geckoAnim", "rotate");
                            }

                            if (entity instanceof LivingEntity _entity) {
                                _entity.removeEffect(MobEffects.BAD_OMEN);
                            }
                        } else {
                            double _setval = (double) (Math.abs(_livEnt10.getEffect(MobEffects.BAD_OMEN).getAmplifier()) + 1) + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt;
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.potionDEFadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                        }
                    }
                }

                if (entity instanceof LivingEntity _livEnt20) {
                    if (_livEnt20.hasEffect(MobEffects.BLINDNESS)) {
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt >= (double) Mth.nextInt(RandomSource.create(), 0, 1200000)) {
                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }

                            ItemStack var119;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var119 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var119 = ItemStack.EMPTY;
                            }

                            Item var103 = var119.getItem();
                            if (var103 instanceof WheelItem) {
                                if (entity instanceof LivingEntity _entGetArmor) {
                                    var119 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var119 = ItemStack.EMPTY;
                                }

                                var119.getOrCreateTag().putString("geckoAnim", "rotate");
                            }

                            if (entity instanceof LivingEntity _entity) {
                                _entity.removeEffect(MobEffects.BLINDNESS);
                            }
                        } else {
                            double _setval = (double) (Math.abs(_livEnt20.getEffect(MobEffects.BLINDNESS).getAmplifier()) + 1) + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt;
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.potionDEFadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                        }
                    }
                }

                if (entity instanceof LivingEntity _livEnt30) {
                    if (_livEnt30.hasEffect(MobEffects.DARKNESS)) {
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt >= (double) Mth.nextInt(RandomSource.create(), 0, 1200000)) {
                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }

                            ItemStack var122;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var122 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var122 = ItemStack.EMPTY;
                            }

                            Item var104 = var122.getItem();
                            if (var104 instanceof WheelItem armor) {
                                if (entity instanceof LivingEntity _entGetArmor) {
                                    var122 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var122 = ItemStack.EMPTY;
                                }

                                var122.getOrCreateTag().putString("geckoAnim", "rotate");
                            }

                            if (entity instanceof LivingEntity _entity) {
                                _entity.removeEffect(MobEffects.DARKNESS);
                            }
                        } else {
                            double _setval = (double) (Math.abs(_livEnt30.getEffect(MobEffects.DARKNESS).getAmplifier()) + 1) + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt;
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.potionDEFadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                        }
                    }
                }

                if (entity instanceof LivingEntity _livEnt40) {
                    if (_livEnt40.hasEffect(MobEffects.GLOWING)) {
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt >= (double) Mth.nextInt(RandomSource.create(), 0, 1200000)) {
                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }

                            ItemStack var125;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var125 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var125 = ItemStack.EMPTY;
                            }

                            Item var105 = var125.getItem();
                            if (var105 instanceof WheelItem) {
                                if (entity instanceof LivingEntity _entGetArmor) {
                                    var125 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var125 = ItemStack.EMPTY;
                                }

                                var125.getOrCreateTag().putString("geckoAnim", "rotate");
                            }

                            if (entity instanceof LivingEntity _entity) {
                                _entity.removeEffect(MobEffects.GLOWING);
                            }
                        } else {
                            double _setval = (double) (Math.abs(_livEnt40.getEffect(MobEffects.GLOWING).getAmplifier()) + 1) + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt;
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.potionDEFadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                        }
                    }
                }

                if (entity instanceof LivingEntity _livEnt50) {
                    if (_livEnt50.hasEffect(MobEffects.HUNGER)) {
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt >= (double) Mth.nextInt(RandomSource.create(), 0, 1200000)) {
                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }

                            ItemStack var128;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var128 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var128 = ItemStack.EMPTY;
                            }

                            Item var106 = var128.getItem();
                            if (var106 instanceof WheelItem armor) {
                                if (entity instanceof LivingEntity _entGetArmor) {
                                    var128 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var128 = ItemStack.EMPTY;
                                }

                                var128.getOrCreateTag().putString("geckoAnim", "rotate");
                            }

                            if (entity instanceof LivingEntity _entity) {
                                _entity.removeEffect(MobEffects.HUNGER);
                            }
                        } else {
                            double _setval = (double) (Math.abs(_livEnt50.getEffect(MobEffects.HUNGER).getAmplifier()) + 1) + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt;
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.potionDEFadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                        }
                    }
                }

                if (entity instanceof LivingEntity _livEnt60) {
                    if (_livEnt60.hasEffect(MobEffects.DIG_SLOWDOWN)) {
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt >= (double) Mth.nextInt(RandomSource.create(), 0, 1200000)) {
                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }

                            ItemStack var131;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var131 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var131 = ItemStack.EMPTY;
                            }

                            Item var107 = var131.getItem();
                            if (var107 instanceof WheelItem) {
                                if (entity instanceof LivingEntity _entGetArmor) {
                                    var131 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var131 = ItemStack.EMPTY;
                                }

                                var131.getOrCreateTag().putString("geckoAnim", "rotate");
                            }

                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity) entity;
                                _entity.removeEffect(MobEffects.DIG_SLOWDOWN);
                            }
                        } else {
                            double _setval = (double) (Math.abs(_livEnt60.getEffect(MobEffects.DIG_SLOWDOWN).getAmplifier()) + 1) + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt;
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.potionDEFadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                        }
                    }
                }

                if (entity instanceof LivingEntity _livEnt70) {
                    if (_livEnt70.hasEffect(MobEffects.CONFUSION)) {
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt >= (double) Mth.nextInt(RandomSource.create(), 0, 1200000)) {
                            if (world instanceof Level) {
                                Level _level = (Level) world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }

                            ItemStack var134;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var134 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var134 = ItemStack.EMPTY;
                            }

                            Item var108 = var134.getItem();
                            if (var108 instanceof WheelItem) {
                                WheelItem armor = (WheelItem) var108;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var134 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var134 = ItemStack.EMPTY;
                                    }

                                    var134.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity) entity;
                                _entity.removeEffect(MobEffects.CONFUSION);
                            }
                        }
                        double _setval = (double) (Math.abs(_livEnt70.getEffect(MobEffects.CONFUSION).getAmplifier()) + 1) + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.potionDEFadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                }
            }

            if (entity instanceof LivingEntity) {
                LivingEntity _livEnt80 = (LivingEntity) entity;
                if (_livEnt80.hasEffect(MobEffects.POISON)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt >= (double) Mth.nextInt(RandomSource.create(), 0, 1200000)) {
                        if (world instanceof Level) {
                            Level _level = (Level) world;
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                            } else {
                                _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                            }
                        }

                        ItemStack var137;
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var137 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var137 = ItemStack.EMPTY;
                        }

                        Item var109 = var137.getItem();
                        if (var109 instanceof WheelItem) {
                            WheelItem armor = (WheelItem) var109;
                            if (armor instanceof GeoItem) {
                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity) entity;
                                    var137 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var137 = ItemStack.EMPTY;
                                }

                                var137.getOrCreateTag().putString("geckoAnim", "rotate");
                            }
                        }

                        if (entity instanceof LivingEntity) {
                            LivingEntity _entity = (LivingEntity) entity;
                            _entity.removeEffect(MobEffects.POISON);
                        }
                    } else {
                        double _setval = (double) (Math.abs(_livEnt80.getEffect(MobEffects.POISON).getAmplifier()) + 1) + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.potionDEFadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                }
            }

            if (entity instanceof LivingEntity) {
                LivingEntity _livEnt90 = (LivingEntity) entity;
                if (_livEnt90.hasEffect(MobEffects.MOVEMENT_SLOWDOWN)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt >= (double) Mth.nextInt(RandomSource.create(), 0, 1200000)) {
                        if (world instanceof Level) {
                            Level _level = (Level) world;
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                            } else {
                                _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                            }
                        }

                        ItemStack var140;
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var140 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var140 = ItemStack.EMPTY;
                        }

                        Item var110 = var140.getItem();
                        if (var110 instanceof WheelItem) {
                            WheelItem armor = (WheelItem) var110;
                            if (armor instanceof GeoItem) {
                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity) entity;
                                    var140 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var140 = ItemStack.EMPTY;
                                }

                                var140.getOrCreateTag().putString("geckoAnim", "rotate");
                            }
                        }

                        if (entity instanceof LivingEntity) {
                            LivingEntity _entity = (LivingEntity) entity;
                            _entity.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
                        }
                    } else {
                        double _setval = (double) (Math.abs(_livEnt90.getEffect(MobEffects.MOVEMENT_SLOWDOWN).getAmplifier()) + 1) + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.potionDEFadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                }
            }

            if (entity instanceof LivingEntity _livEnt100) {
                if (_livEnt100.hasEffect(MobEffects.WEAKNESS)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt >= (double) Mth.nextInt(RandomSource.create(), 0, 1200000)) {
                        if (world instanceof Level _level) {
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                            } else {
                                _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                            }
                        }

                        ItemStack var143;
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var143 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var143 = ItemStack.EMPTY;
                        }

                        Item var111 = var143.getItem();
                        if (var111 instanceof WheelItem) {
                            WheelItem armor = (WheelItem) var111;
                            if (armor instanceof GeoItem) {
                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity) entity;
                                    var143 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var143 = ItemStack.EMPTY;
                                }

                                var143.getOrCreateTag().putString("geckoAnim", "rotate");
                            }
                        }

                        if (entity instanceof LivingEntity) {
                            LivingEntity _entity = (LivingEntity) entity;
                            _entity.removeEffect(MobEffects.WEAKNESS);
                        }
                    } else {
                        double _setval = (Math.abs(_livEnt100.getEffect(MobEffects.WEAKNESS).getAmplifier() + 1) + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.potionDEFadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                }
            }

            if (entity instanceof LivingEntity _livEnt110) {
                if (_livEnt110.hasEffect(MobEffects.WITHER)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt >= (double) Mth.nextInt(RandomSource.create(), 0, 1200000)) {
                        if (world instanceof Level _level) {
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                            } else {
                                _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                            }
                        }

                        ItemStack var145;
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var145 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var145 = ItemStack.EMPTY;
                        }

                        Item var112 = var145.getItem();
                        if (var112 instanceof WheelItem) {
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var145 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var145 = ItemStack.EMPTY;
                            }

                            var145.getOrCreateTag().putString("geckoAnim", "rotate");
                        }

                        if (entity instanceof LivingEntity _entity) {
                            _entity.removeEffect(MobEffects.WITHER);
                        }
                    } else {
                        double _setval = (double) (Math.abs(_livEnt110.getEffect(MobEffects.WITHER).getAmplifier()) + 1) + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.potionDEFadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                }
            }
        }
    }
}
