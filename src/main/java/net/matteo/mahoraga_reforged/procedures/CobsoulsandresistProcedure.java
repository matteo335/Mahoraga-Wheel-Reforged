package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.MahoragaReforged;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class CobsoulsandresistProcedure {
    public static void execute(LevelAccessor world, Entity entity) {
        if (entity != null) {
            if (Blocks.COBWEB == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() + 1.0F, entity.getZ())).getBlock() || Blocks.COBWEB == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).getBlock()) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt >= (double) 50000.0F) {
                    if (entity instanceof LivingEntity _entity) {
                        if (!_entity.level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 5, 9, false, false));
                        }
                    }

                    for (Direction directioniterator : Direction.values()) {
                        if (Blocks.COBWEB == world.getBlockState(BlockPos.containing((double) directioniterator.getStepX() + entity.getX(), (double) directioniterator.getStepY() + entity.getY(), (double) directioniterator.getStepZ() + entity.getZ())).getBlock()) {
                            BlockPos _bp = BlockPos.containing((double) directioniterator.getStepX() + entity.getX(), (double) directioniterator.getStepY() + entity.getY(), (double) directioniterator.getStepZ() + entity.getZ());
                            BlockState _bs = Blocks.AIR.defaultBlockState();
                            BlockEntity _be = world.getBlockEntity(_bp);
                            CompoundTag _bnbt = null;
                            if (_be != null) {
                                _bnbt = _be.saveWithFullMetadata();
                                _be.setRemoved();
                            }

                            world.setBlock(_bp, _bs, 3);
                            if (_bnbt != null) {
                                _be = world.getBlockEntity(_bp);
                                if (_be != null) {
                                    _be.load(_bnbt);
                                }
                            }
                        }
                    }
                }

                if (Blocks.COBWEB == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() + 1.0F, entity.getZ())).getBlock()) {
                    BlockPos _bp = BlockPos.containing(entity.getX(), entity.getY() + 1.0F, entity.getZ());
                    BlockState _bs = Blocks.AIR.defaultBlockState();
                    BlockEntity _be = world.getBlockEntity(_bp);
                    CompoundTag _bnbt = null;
                    if (_be != null) {
                        _bnbt = _be.saveWithFullMetadata();
                        _be.setRemoved();
                    }

                    world.setBlock(_bp, _bs, 3);
                    if (_bnbt != null) {
                        _be = world.getBlockEntity(_bp);
                        if (_be != null) {
                            _be.load(_bnbt);
                        }
                    }

                    ItemStack var10000;
                    if (entity instanceof LivingEntity _entGetArmor) {
                        var10000 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var10000 = ItemStack.EMPTY;
                    }

                    Item _entGetArmor = var10000.getItem();
                    if (_entGetArmor instanceof WheelItem armor) {
                        if (armor instanceof GeoItem) {
                            if (entity instanceof LivingEntity livingEntity) {
                                var10000 = livingEntity.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var10000 = ItemStack.EMPTY;
                            }

                            var10000.getOrCreateTag().putString("geckoAnim", "rotate");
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

                if (Blocks.COBWEB == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).getBlock()) {
                    BlockPos _bp = BlockPos.containing(entity.getX(), entity.getY(), entity.getZ());
                    BlockState _bs = Blocks.AIR.defaultBlockState();
                    BlockEntity _be = world.getBlockEntity(_bp);
                    CompoundTag _bnbt = null;
                    if (_be != null) {
                        _bnbt = _be.saveWithFullMetadata();
                        _be.setRemoved();
                    }

                    world.setBlock(_bp, _bs, 3);
                    if (_bnbt != null) {
                        _be = world.getBlockEntity(_bp);
                        if (_be != null) {
                            _be.load(_bnbt);
                        }
                    }

                    ItemStack var203;
                    if (entity instanceof LivingEntity _entGetArmor) {
                        var203 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var203 = ItemStack.EMPTY;
                    }

                    Item _entGetArmor = var203.getItem();
                    if (_entGetArmor instanceof WheelItem armor) {
                        if (armor instanceof GeoItem) {
                            if (entity instanceof LivingEntity livingEntity) {
                                var203 = livingEntity.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var203 = ItemStack.EMPTY;
                            }

                            var203.getOrCreateTag().putString("geckoAnim", "rotate");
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
            } else {
                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 5, 2, false, false));
                    }
                }

                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt >= 1.0F) {
                    double _setval = 1.0F + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.sweetberryadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                } else {
                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.sweetberryadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player _player) {
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Substance similarity to sweetberry bush slowing phenomenon detected. Inferentially adapting to sweetberry damage..."), false);
                        }
                    }
                }
            }
        }

        if (Blocks.SWEET_BERRY_BUSH == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() + 1.0F, entity.getZ())).getBlock() || Blocks.SWEET_BERRY_BUSH == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).getBlock()) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt >= (double) 120000.0F) {
                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 5, 9, false, false));
                    }
                }

                for (Direction directioniterator : Direction.values()) {
                    if (Blocks.SWEET_BERRY_BUSH == world.getBlockState(BlockPos.containing((double) directioniterator.getStepX() + entity.getX(), (double) directioniterator.getStepY() + entity.getY(), (double) directioniterator.getStepZ() + entity.getZ())).getBlock()) {
                        world.setBlock(BlockPos.containing((double) directioniterator.getStepX() + entity.getX(), (double) directioniterator.getStepY() + entity.getY(), (double) directioniterator.getStepZ() + entity.getZ()), Blocks.AIR.defaultBlockState(), 3);
                    }
                }

                if (Blocks.SWEET_BERRY_BUSH == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).getBlock()) {
                    world.setBlock(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), Blocks.AIR.defaultBlockState(), 3);
                }

                if (Blocks.SWEET_BERRY_BUSH == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() + 1.0F, entity.getZ())).getBlock()) {
                    world.setBlock(BlockPos.containing(entity.getX(), entity.getY() + 1.0F, entity.getZ()), Blocks.AIR.defaultBlockState(), 3);
                }
            } else {
                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 5, 2, false, false));
                    }
                }

                ItemStack var205;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var205 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var205 = ItemStack.EMPTY;
                }

                Item _entGetArmor = var205.getItem();
                if (_entGetArmor instanceof WheelItem armor) {
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity livingEntity) {
                            var205 = livingEntity.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var205 = ItemStack.EMPTY;
                        }

                        var205.getOrCreateTag().putString("geckoAnim", "rotate");
                    }
                }
            }
        }

        int var207;
        if (entity instanceof Player _plr) {
            var207 = _plr.getFoodData().getFoodLevel();
        } else {
            var207 = 0;
        }

        if (var207 <= 6) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt == 0.0F) {
                if (123 == Mth.nextInt(RandomSource.create(), 1, 480)) {
                    ItemStack var208;
                    if (entity instanceof LivingEntity _entGetArmor) {
                        var208 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var208 = ItemStack.EMPTY;
                    }

                    Item var189 = var208.getItem();
                    if (var189 instanceof WheelItem armor) {
                        if (armor instanceof GeoItem) {
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var208 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var208 = ItemStack.EMPTY;
                            }

                            var208.getOrCreateTag().putString("geckoAnim", "rotate");
                        }
                    }

                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }

                    entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.STARVE)), -0.01F);
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt >= (double) 120000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt < (double) 150000.0F) {
                if (entity instanceof Player _player) {
                    _player.getFoodData().setFoodLevel(7);
                }

                ItemStack var216;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var216 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var216 = ItemStack.EMPTY;
                }

                Item var193 = var216.getItem();
                if (var193 instanceof WheelItem armor) {
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var216 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var216 = ItemStack.EMPTY;
                        }

                        var216.getOrCreateTag().putString("geckoAnim", "rotate");
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt >= (double) 150000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt < (double) 480000.0F) {
                if (entity instanceof Player _player) {
                    _player.getFoodData().setFoodLevel(12);
                }

                ItemStack var214;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var214 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var214 = ItemStack.EMPTY;
                }

                Item var192 = var214.getItem();
                if (var192 instanceof WheelItem armor) {
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var214 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var214 = ItemStack.EMPTY;
                        }

                        var214.getOrCreateTag().putString("geckoAnim", "rotate");
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt >= (double) 480000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt < (double) 1000000.0F) {
                if (entity instanceof Player _player) {
                    _player.getFoodData().setFoodLevel(16);
                }

                ItemStack var212;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var212 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var212 = ItemStack.EMPTY;
                }

                Item var191 = var212.getItem();
                if (var191 instanceof WheelItem armor) {
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var212 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var212 = ItemStack.EMPTY;
                        }

                        var212.getOrCreateTag().putString("geckoAnim", "rotate");
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt >= (double) 1000000.0F) {
                if (entity instanceof Player _player) {
                    _player.getFoodData().setFoodLevel(20);
                }

                ItemStack var210;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var210 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var210 = ItemStack.EMPTY;
                }

                Item var190 = var210.getItem();
                if (var190 instanceof WheelItem armor) {
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var210 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var210 = ItemStack.EMPTY;
                        }

                        var210.getOrCreateTag().putString("geckoAnim", "rotate");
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
        }

        if (Blocks.SOUL_SOIL != world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - (double) 0.5F, entity.getZ())).getBlock() && Blocks.SOUL_SOIL != world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - 1.0F, entity.getZ())).getBlock()) {
            if (Blocks.SOUL_SAND == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - (double) 0.5F, entity.getZ())).getBlock() || Blocks.SOUL_SAND == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - 1.0F, entity.getZ())).getBlock()) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt < (double) 75000.0F) {
                    MahoragaReforged.queueServerWork(150, () -> {
                        if (Blocks.SOUL_SAND == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - (double) 0.5F, entity.getZ())).getBlock() || Blocks.SOUL_SAND == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - 1.0F, entity.getZ())).getBlock()) {
                            if (entity instanceof LivingEntity _entity) {
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3, 4, false, false));
                                }
                            }

                            ItemStack var10000;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var10000 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var10000 = ItemStack.EMPTY;
                            }

                            Item patt19440$temp = var10000.getItem();
                            if (patt19440$temp instanceof WheelItem) {
                                WheelItem armor = (WheelItem) patt19440$temp;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity) entity;
                                        var10000 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var10000 = ItemStack.EMPTY;
                                    }

                                    var10000.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }
                        }

                    });
                } else {
                    if (entity instanceof LivingEntity _entity) {
                        if (!_entity.level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3, 8, false, false));
                        }
                    }

                    ItemStack var220;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var220 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var220 = ItemStack.EMPTY;
                    }

                    Item var170 = var220.getItem();
                    if (var170 instanceof WheelItem) {
                        WheelItem armor = (WheelItem) var170;
                        if (armor instanceof GeoItem) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity) entity;
                                var220 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var220 = ItemStack.EMPTY;
                            }

                            var220.getOrCreateTag().putString("geckoAnim", "rotate");
                        }
                    }
                }
            }
        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt < (double) 75000.0F) {
            MahoragaReforged.queueServerWork(150, () -> {
                if (Blocks.SOUL_SOIL == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - (double) 0.5F, entity.getZ())).getBlock() || Blocks.SOUL_SOIL == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - 1.0F, entity.getZ())).getBlock()) {
                    if (entity instanceof LivingEntity _entity) {
                        if (!_entity.level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3, 2, false, false));
                        }
                    }

                    ItemStack var10000;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var10000 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var10000 = ItemStack.EMPTY;
                    }

                    Item patt17557$temp = var10000.getItem();
                    if (patt17557$temp instanceof WheelItem) {
                        WheelItem armor = (WheelItem) patt17557$temp;
                        if (armor instanceof GeoItem) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity) entity;
                                var10000 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var10000 = ItemStack.EMPTY;
                            }

                            var10000.getOrCreateTag().putString("geckoAnim", "rotate");
                        }
                    }
                }

            });
        } else {
            if (entity instanceof LivingEntity _entity) {
                if (!_entity.level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3, 6, false, false));
                }
            }

            ItemStack var218;
            if (entity instanceof LivingEntity) {
                LivingEntity _entGetArmor = (LivingEntity) entity;
                var218 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var218 = ItemStack.EMPTY;
            }

            Item var169 = var218.getItem();
            if (var169 instanceof WheelItem) {
                WheelItem armor = (WheelItem) var169;
                if (armor instanceof GeoItem) {
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var218 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var218 = ItemStack.EMPTY;
                    }

                    var218.getOrCreateTag().putString("geckoAnim", "rotate");
                }
            }
        }

        if (entity.isInWaterRainOrBubble()) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 480000.0F) {
                label1066:
                {
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt212 = (LivingEntity) entity;
                        if (_livEnt212.hasEffect(MobEffects.WATER_BREATHING)) {
                            break label1066;
                        }
                    }

                    ItemStack var222;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var222 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var222 = ItemStack.EMPTY;
                    }

                    Item var194 = var222.getItem();
                    if (var194 instanceof WheelItem) {
                        WheelItem armor = (WheelItem) var194;
                        if (armor instanceof GeoItem) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity) entity;
                                var222 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var222 = ItemStack.EMPTY;
                            }

                            var222.getOrCreateTag().putString("geckoAnim", "rotate");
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

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 333, 0, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 4, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 333, 5, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 333, 1, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 2, 0, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 2, 1, false, false));
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 120000.0F) {
                label1068:
                {
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt225 = (LivingEntity) entity;
                        if (_livEnt225.hasEffect(MobEffects.WATER_BREATHING)) {
                            break label1068;
                        }
                    }

                    ItemStack var224;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var224 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var224 = ItemStack.EMPTY;
                    }

                    Item var195 = var224.getItem();
                    if (var195 instanceof WheelItem) {
                        WheelItem armor = (WheelItem) var195;
                        if (armor instanceof GeoItem) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity) entity;
                                var224 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var224 = ItemStack.EMPTY;
                            }

                            var224.getOrCreateTag().putString("geckoAnim", "rotate");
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

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 333, 0, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 4, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 333, 5, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 333, 0, false, false));
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 48000.0F) {
                label1069:
                {
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt236 = (LivingEntity) entity;
                        if (_livEnt236.hasEffect(MobEffects.DOLPHINS_GRACE)) {
                            break label1069;
                        }
                    }

                    ItemStack var226;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var226 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var226 = ItemStack.EMPTY;
                    }

                    Item var196 = var226.getItem();
                    if (var196 instanceof WheelItem) {
                        WheelItem armor = (WheelItem) var196;
                        if (armor instanceof GeoItem) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity) entity;
                                var226 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var226 = ItemStack.EMPTY;
                            }

                            var226.getOrCreateTag().putString("geckoAnim", "rotate");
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

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 3, false, false));
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 12000.0F) {
                label1070:
                {
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt244 = (LivingEntity) entity;
                        if (_livEnt244.hasEffect(MobEffects.DOLPHINS_GRACE)) {
                            break label1070;
                        }
                    }

                    ItemStack var228;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var228 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var228 = ItemStack.EMPTY;
                    }

                    Item var197 = var228.getItem();
                    if (var197 instanceof WheelItem) {
                        WheelItem armor = (WheelItem) var197;
                        if (armor instanceof GeoItem) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity) entity;
                                var228 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var228 = ItemStack.EMPTY;
                            }

                            var228.getOrCreateTag().putString("geckoAnim", "rotate");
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

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 2, false, false));
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 3600.0F) {
                label1071:
                {
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt252 = (LivingEntity) entity;
                        if (_livEnt252.hasEffect(MobEffects.DOLPHINS_GRACE)) {
                            break label1071;
                        }
                    }

                    ItemStack var230;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var230 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var230 = ItemStack.EMPTY;
                    }

                    Item var198 = var230.getItem();
                    if (var198 instanceof WheelItem) {
                        WheelItem armor = (WheelItem) var198;
                        if (armor instanceof GeoItem) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity) entity;
                                var230 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var230 = ItemStack.EMPTY;
                            }

                            var230.getOrCreateTag().putString("geckoAnim", "rotate");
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

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 1, false, false));
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 600.0F) {
                label1072:
                {
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt260 = (LivingEntity) entity;
                        if (_livEnt260.hasEffect(MobEffects.DOLPHINS_GRACE)) {
                            break label1072;
                        }
                    }

                    ItemStack var232;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var232 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var232 = ItemStack.EMPTY;
                    }

                    Item var199 = var232.getItem();
                    if (var199 instanceof WheelItem) {
                        WheelItem armor = (WheelItem) var199;
                        if (armor instanceof GeoItem) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity) entity;
                                var232 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var232 = ItemStack.EMPTY;
                            }

                            var232.getOrCreateTag().putString("geckoAnim", "rotate");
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

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 0, false, false));
                    }
                }
            }
        }

        if (entity.isInLava() && ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).lavaadapt >= (double) 120000.0F) {
            label1073:
            {
                if (entity instanceof LivingEntity) {
                    LivingEntity _livEnt269 = (LivingEntity) entity;
                    if (_livEnt269.hasEffect(MobEffects.FIRE_RESISTANCE)) {
                        break label1073;
                    }
                }

                ItemStack var234;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var234 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var234 = ItemStack.EMPTY;
                }

                Item var200 = var234.getItem();
                if (var200 instanceof WheelItem) {
                    WheelItem armor = (WheelItem) var200;
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var234 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var234 = ItemStack.EMPTY;
                        }

                        var234.getOrCreateTag().putString("geckoAnim", "rotate");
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

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1280, 0, false, false));
                    }
                }
            }

            if (entity instanceof LivingEntity _entity) {
                if (!_entity.level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3, 7, false, false));
                }
            }
        }

        if (entity.isOnFire() && ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).onfireadapt >= (double) 120000.0F) {
            ItemStack var236;
            if (entity instanceof LivingEntity) {
                LivingEntity _entGetArmor = (LivingEntity) entity;
                var236 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var236 = ItemStack.EMPTY;
            }

            Item var178 = var236.getItem();
            if (var178 instanceof WheelItem) {
                WheelItem armor = (WheelItem) var178;
                if (armor instanceof GeoItem) {
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var236 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var236 = ItemStack.EMPTY;
                    }

                    var236.getOrCreateTag().putString("geckoAnim", "rotate");
                }
            }

            entity.clearFire();
        }

        if (entity.isInWall() && ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).inwalladapt >= (double) 120000.0F) {
            ItemStack var238;
            if (entity instanceof LivingEntity) {
                LivingEntity _entGetArmor = (LivingEntity) entity;
                var238 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var238 = ItemStack.EMPTY;
            }

            Item var179 = var238.getItem();
            if (var179 instanceof WheelItem) {
                WheelItem armor = (WheelItem) var179;
                if (armor instanceof GeoItem) {
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var238 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var238 = ItemStack.EMPTY;
                    }

                    var238.getOrCreateTag().putString("geckoAnim", "rotate");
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

            BlockPos _pos = BlockPos.containing(entity.getX(), entity.getY() + (double) entity.getBbHeight(), entity.getZ());
            Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(entity.getX(), entity.getY() + (double) entity.getBbHeight(), entity.getZ()), (BlockEntity) null);
            world.destroyBlock(_pos, false);
        }

        if ((world.getBlockState(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).getBlock() == Blocks.FIRE || world.getBlockState(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).getBlock() == Blocks.SOUL_FIRE) && ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).infireadapt >= (double) 120000.0F) {
            ItemStack var240;
            if (entity instanceof LivingEntity) {
                LivingEntity _entGetArmor = (LivingEntity) entity;
                var240 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var240 = ItemStack.EMPTY;
            }

            Item var180 = var240.getItem();
            if (var180 instanceof WheelItem) {
                WheelItem armor = (WheelItem) var180;
                if (armor instanceof GeoItem) {
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var240 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var240 = ItemStack.EMPTY;
                    }

                    var240.getOrCreateTag().putString("geckoAnim", "rotate");
                }
            }

            world.setBlock(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), Blocks.AIR.defaultBlockState(), 3);
        }

        if ((world.getBlockState(BlockPos.containing(entity.getX(), 1.0F + entity.getY(), entity.getZ())).getBlock() == Blocks.FIRE || world.getBlockState(BlockPos.containing(entity.getX(), 1.0F + entity.getY(), entity.getZ())).getBlock() == Blocks.SOUL_FIRE) && ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).infireadapt >= (double) 120000.0F) {
            ItemStack var242;
            if (entity instanceof LivingEntity) {
                LivingEntity _entGetArmor = (LivingEntity) entity;
                var242 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var242 = ItemStack.EMPTY;
            }

            Item var181 = var242.getItem();
            if (var181 instanceof WheelItem) {
                WheelItem armor = (WheelItem) var181;
                if (armor instanceof GeoItem) {
                    if (entity instanceof LivingEntity) {
                        LivingEntity _entGetArmor = (LivingEntity) entity;
                        var242 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var242 = ItemStack.EMPTY;
                    }

                    var242.getOrCreateTag().putString("geckoAnim", "rotate");
                }
            }

            world.setBlock(BlockPos.containing(entity.getX(), 1.0F + entity.getY(), entity.getZ()), Blocks.AIR.defaultBlockState(), 3);
        }

        if ((Blocks.POWDER_SNOW == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - (double) 0.5F, entity.getZ())).getBlock() || Blocks.POWDER_SNOW == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - 1.0F, entity.getZ())).getBlock()) && ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).freezeadapt >= (double) 120000.0F) {
            if (Blocks.POWDER_SNOW == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - (double) 0.5F, entity.getZ())).getBlock()) {
                ItemStack var244;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var244 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var244 = ItemStack.EMPTY;
                }

                Item var182 = var244.getItem();
                if (var182 instanceof WheelItem) {
                    WheelItem armor = (WheelItem) var182;
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var244 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var244 = ItemStack.EMPTY;
                        }

                        var244.getOrCreateTag().putString("geckoAnim", "rotate");
                    }
                }

                world.setBlock(BlockPos.containing(entity.getX(), entity.getY() - (double) 0.5F, entity.getZ()), Blocks.SNOW_BLOCK.defaultBlockState(), 3);
                if (world instanceof Level) {
                    Level _level = (Level) world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (Blocks.POWDER_SNOW == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - 1.0F, entity.getZ())).getBlock()) {
                ItemStack var246;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var246 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var246 = ItemStack.EMPTY;
                }

                Item var183 = var246.getItem();
                if (var183 instanceof WheelItem) {
                    WheelItem armor = (WheelItem) var183;
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var246 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var246 = ItemStack.EMPTY;
                        }

                        var246.getOrCreateTag().putString("geckoAnim", "rotate");
                    }
                }

                world.setBlock(BlockPos.containing(entity.getX(), entity.getY() - 1.0F, entity.getZ()), Blocks.SNOW_BLOCK.defaultBlockState(), 3);
                if (world instanceof Level) {
                    Level _level = (Level) world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt >= (double) 120000.0F) {
            entity.setTicksFrozen(0);
        }

        if (8 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newdarkadapt < (double) 150000.0F) {
                double _setval = (double) 0.5F + ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).newdarkadapt;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newdarkadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

            if (8 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())) && ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).newdarkadapt >= (double) 120000.0F) {
                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false));
                    }
                }

                ItemStack var256;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var256 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var256 = ItemStack.EMPTY;
                }

                Item var188 = var256.getItem();
                if (var188 instanceof WheelItem) {
                    WheelItem armor = (WheelItem) var188;
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var256 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var256 = ItemStack.EMPTY;
                        }

                        var256.getOrCreateTag().putString("geckoAnim", "rotate");
                    }
                }
            } else if (6 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())) && ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).newdarkadapt >= (double) 48000.0F) {
                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false));
                    }
                }

                ItemStack var254;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var254 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var254 = ItemStack.EMPTY;
                }

                Item var187 = var254.getItem();
                if (var187 instanceof WheelItem) {
                    WheelItem armor = (WheelItem) var187;
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var254 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var254 = ItemStack.EMPTY;
                        }

                        var254.getOrCreateTag().putString("geckoAnim", "rotate");
                    }
                }
            } else if (4 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())) && ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).newdarkadapt >= (double) 12000.0F) {
                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false));
                    }
                }

                ItemStack var252;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var252 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var252 = ItemStack.EMPTY;
                }

                Item var186 = var252.getItem();
                if (var186 instanceof WheelItem) {
                    WheelItem armor = (WheelItem) var186;
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var252 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var252 = ItemStack.EMPTY;
                        }

                        var252.getOrCreateTag().putString("geckoAnim", "rotate");
                    }
                }
            } else if (2 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())) && ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).newdarkadapt >= (double) 3600.0F) {
                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false));
                    }
                }

                ItemStack var250;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var250 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var250 = ItemStack.EMPTY;
                }

                Item var185 = var250.getItem();
                if (var185 instanceof WheelItem) {
                    WheelItem armor = (WheelItem) var185;
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var250 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var250 = ItemStack.EMPTY;
                        }

                        var250.getOrCreateTag().putString("geckoAnim", "rotate");
                    }
                }
            } else if (0 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())) && ((Variables.PlayerVariables) entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).newdarkadapt >= (double) 600.0F) {
                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false));
                    }
                }

                ItemStack var248;
                if (entity instanceof LivingEntity _entGetArmor) {
                    var248 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var248 = ItemStack.EMPTY;
                }

                Item var184 = var248.getItem();
                if (var184 instanceof WheelItem) {
                    WheelItem armor = (WheelItem) var184;
                    if (armor instanceof GeoItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var248 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var248 = ItemStack.EMPTY;
                        }

                        var248.getOrCreateTag().putString("geckoAnim", "rotate");
                    }
                }
            }
        }

    }
}