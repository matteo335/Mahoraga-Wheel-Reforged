package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.MahoragaReforged;
import net.matteo.mahoraga_reforged.network.Variables;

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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class CobsoulsandresistProcedure {

    public static void execute(LevelAccessor world, LivingEntity entity) {
        if (Blocks.COBWEB == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() + 1.0F, entity.getZ())).getBlock() || Blocks.COBWEB == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).getBlock()) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt >= (double) 50000.0F) {
                //if (!entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 5, 9, false, false));
                //}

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

                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                }
            } else {
                //if (!entity.level().isClientSide() {
                entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 5, 2, false, false));
                //}


                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt >= 1.0F) {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.sweetberryadapt += 1.0F;
                        capability.syncPlayerVariables(entity);
                        MahoragaReforged.LOGGER.info(capability.sweetberryadapt);
                    });
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.sweetberryadapt = 1.0F;
                        capability.syncPlayerVariables(entity);
                        MahoragaReforged.LOGGER.info(capability.sweetberryadapt);
                    });

                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Substance similarity to sweetberry bush slowing phenomenon detected. Inferentially adapting to sweetberry damage..."), false);
                    }
                }
            }
        }

        if (Blocks.SWEET_BERRY_BUSH == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() + 1.0F, entity.getZ())).getBlock() || Blocks.SWEET_BERRY_BUSH == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).getBlock()) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt >= (double) 120000.0F) {
                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 5, 9, false, false));
                //}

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
                //  if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 5, 2, false, false));
                //}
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

                if (world instanceof Level _level) {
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
                            //if (!_entity.level().isClientSide()) {
                            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3, 4, false, false));
                            //}
                        }

                    });
                } else {
                    //if (!_entity.level().isClientSide()) {
                    entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3, 8, false, false));
                    //}
                }
            }
        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt < (double) 75000.0F) {
            MahoragaReforged.queueServerWork(150, () -> {
                if (Blocks.SOUL_SOIL == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - (double) 0.5F, entity.getZ())).getBlock() || Blocks.SOUL_SOIL == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - 1.0F, entity.getZ())).getBlock()) {
                    //  if (!_entity.level().isClientSide()) {
                    entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3, 2, false, false));
                    //}
                }

            });
        } else { //check local history
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3, 6, false, false));

        }

        if (entity.isInWaterRainOrBubble()) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 480000.0F) {
                if (!entity.hasEffect(MobEffects.WATER_BREATHING)) {

                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                }

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 333, 0, false, false));
                //}

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 4, false, false));
                //}

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 333, 5, false, false));
                //}

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 333, 1, false, false));
                //}

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 2, 0, false, false));
                //}

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 2, 1, false, false));
                //}
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 120000.0F) {
                if (!entity.hasEffect(MobEffects.WATER_BREATHING)) {

                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                }

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 333, 0, false, false));
                //}

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 4, false, false));
                //}

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 333, 5, false, false));
                //}

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 333, 0, false, false));
                //}
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 48000.0F) {
                if (!entity.hasEffect(MobEffects.DOLPHINS_GRACE)) {

                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                }

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 3, false, false));
                //}
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 12000.0F) {
                if (!entity.hasEffect(MobEffects.DOLPHINS_GRACE)) {

                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                }

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 2, false, false));
                //}
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 3600.0F) {
                if (!entity.hasEffect(MobEffects.DOLPHINS_GRACE)) {

                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                }

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 1, false, false));
                //}
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double) 600.0F) {
                if (!entity.hasEffect(MobEffects.DOLPHINS_GRACE)) {

                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                }

                // if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 333, 0, false, false));
                //}
            }
        }

        if (entity.isInLava() && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt >= (double) 120000.0F) {
            if (!entity.hasEffect(MobEffects.FIRE_RESISTANCE)) {
                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }

                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1280, 0, false, false));
                //}
            }

            //if (!_entity.level().isClientSide()) {
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3, 7, false, false));
            //}
        }

        if (entity.isOnFire() && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).

                orElse(new Variables.PlayerVariables()).onfireadapt >= (double) 120000.0F) {
            entity.clearFire();
        }

        if (entity.isInWall() && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).

                orElse(new Variables.PlayerVariables()).inwalladapt >= (double) 120000.0F) {
            if (world instanceof Level _level) {
                if (!_level.isClientSide()) {
                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                } else {
                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                }
            }

            BlockPos _pos = BlockPos.containing(entity.getX(), entity.getY() + (double) entity.getBbHeight(), entity.getZ());
            Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(entity.getX(), entity.getY() + (double) entity.getBbHeight(), entity.getZ()), null);
            world.destroyBlock(_pos, false);
        }

        if ((world.getBlockState(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).

                getBlock() == Blocks.FIRE || world.getBlockState(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).

                getBlock() == Blocks.SOUL_FIRE) && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).

                orElse(new Variables.PlayerVariables()).infireadapt >= (double) 120000.0F) {
            world.setBlock(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), Blocks.AIR.defaultBlockState(), 3);
        }

        if ((world.getBlockState(BlockPos.containing(entity.getX(), 1.0F + entity.getY(), entity.getZ())).

                getBlock() == Blocks.FIRE || world.getBlockState(BlockPos.containing(entity.getX(), 1.0F + entity.getY(), entity.getZ())).

                getBlock() == Blocks.SOUL_FIRE) && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).

                orElse(new Variables.PlayerVariables()).infireadapt >= (double) 120000.0F) {

            world.setBlock(BlockPos.containing(entity.getX(), 1.0F + entity.getY(), entity.getZ()), Blocks.AIR.defaultBlockState(), 3);
        }

        if ((Blocks.POWDER_SNOW == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - (double) 0.5F, entity.getZ())).

                getBlock() ||
                Blocks.POWDER_SNOW == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - 1.0F, entity.getZ())).getBlock())
                && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt >= (double) 120000.0F) {

            if (Blocks.POWDER_SNOW == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - (double) 0.5F, entity.getZ())).getBlock()) {
                world.setBlock(BlockPos.containing(entity.getX(), entity.getY() - (double) 0.5F, entity.getZ()), Blocks.SNOW_BLOCK.defaultBlockState(), 3);
                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (Blocks.POWDER_SNOW == world.getBlockState(BlockPos.containing(entity.getX(), entity.getY() - 1.0F, entity.getZ())).getBlock()) {
                world.setBlock(BlockPos.containing(entity.getX(), entity.getY() - 1.0F, entity.getZ()), Blocks.SNOW_BLOCK.defaultBlockState(), 3);
                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).

                orElse(new Variables.PlayerVariables()).freezeadapt >= (double) 120000.0F) {
            entity.setTicksFrozen(0);
        }

        if (8 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newdarkadapt < (double) 150000.0F) {
                double _setval = (double) 0.5F + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null)
                        .orElse(new Variables.PlayerVariables()).newdarkadapt;

                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newdarkadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

            if (8 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())) && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newdarkadapt >= (double) 120000.0F) {
                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false));
                //}
            } else if (6 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())) && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newdarkadapt >= (double) 48000.0F) {
                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false));
                //}
            } else if (4 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())) && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newdarkadapt >= (double) 12000.0F) {
                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false));
                //}
            } else if (2 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())) && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newdarkadapt >= (double) 3600.0F) {
                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false));
                //}
            } else if (0 >= world.getMaxLocalRawBrightness(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())) && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newdarkadapt >= (double) 600.0F) {
                //if (!_entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false));
                //}
            }
        }
    }
}