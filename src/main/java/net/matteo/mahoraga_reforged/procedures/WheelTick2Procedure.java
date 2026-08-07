package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.capabilities.Variables;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

@SuppressWarnings("removal")
public class WheelTick2Procedure {
    public static void execute(LevelAccessor world, LivingEntity entity) {
        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide())
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for stalagmite damage!"), false);

                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for stalagmite damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for stalagmite damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for stalagmite damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for stalagmite damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.stalagmiteadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for sonic damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for sonic damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for sonic damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for sonic damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for sonic damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.sonicboomadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for player explosion damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for player explosion damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for player explosion damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for player explosion damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for player explosion damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.playerexplosionadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for main-character damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for main-character damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for main-character damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for main-character damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for main-character damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.playerattackadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for border damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for border damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for border damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for border damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for border damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.outsideborderadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for nihilism damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for nihilism damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for nihilism damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for nihilism damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for nihilism damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.outofworldadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for burning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for burning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for burning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for burning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for burning damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.onfireadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for projectile mob damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for projectile mob damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for projectile mob damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for projectile mob damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for projectile mob damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.mobprojectileadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for accidental mob damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for accidental mob damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for accidental mob damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for accidental mob damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for accidental mob damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.mobattnoaggroadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt == (double) (100 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for mob damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt == (double) (600 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for mob damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt == (double) (1500 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Quasi-Maximal Adaptation (3) gained for mob damage! Further adaptation will be mob specific"), false);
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

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.mobattackadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for magic damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for magic damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for magic damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for magic damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for magic damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.magicadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for lightning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for lightning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for lightning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for lightning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for lightning damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.lightningadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for lava damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for lava damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for lava damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for lava damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for lava damage!"), false);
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

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.lavaadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

    }
}

