package net.matteo.mahoraga_reforged.procedures;

import static net.matteo.mahoraga_reforged.registries.ItemRegistry.WHEEL_HELMET;
import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.network.Variables;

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
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

@SuppressWarnings("removal")
public class WheelTick4Procedure {
    public static void execute(LevelAccessor world, LivingEntity entity) {
        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player) {
                    Player _player = (Player) entity;
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for explosion damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for explosion damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for explosion damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for explosion damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for explosion damage!"), false);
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

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.explosionadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for dehydration damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for dehydration damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for dehydration damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for dehydration damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for dehydration damage!"), false);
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

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.dryoutadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for drowning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for drowning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for drowning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for drowning damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for drowning damage!"), false);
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

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.drownadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for dragon-breath damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for dragon-breath damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for dragon-breath damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for dragon-breath damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for dragon-breath damage!"), false);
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
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
                    }
                }
            }

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.dragonbreathadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for crush damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for crush damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for crush damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for crush damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for crush damage!"), false);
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

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.crammingadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for cactus damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for cactus damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for cactus damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for cactus damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for cactus damage!"), false);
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

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.cactusadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for Intentional Game Design (bed go boom) damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for Intentional Game Design damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for Intentional Game Design damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for Intentional Game Design damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for Intentional Game Design damage!"), false);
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

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.badrespawnadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for arrow damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for arrow damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for arrow damage!"), false);
                    }
                }
                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for arrow damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for arrow damage!"), false);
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

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.arrowadapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt <= (double) (12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt == (double) (6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for anvil damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt == (double) (36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for anvil damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt == (double) (120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for anvil damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt == (double) (480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for anvil damage!"), false);
                    }
                }

                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    } else {
                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt == (double) (1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                if (entity instanceof Player _player) {
                    if (!_player.level().isClientSide()) {
                        _player.displayClientMessage(Component.literal("Full adaptation gained for anvil damage!"), false);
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

            double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt + 1.0F;
            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                capability.anviladapt = _setval;
                capability.syncPlayerVariables(entity);
            });
        }

        if (world.getLevelData().getGameRules().getBoolean(CustomGameRulesRegister.KEEP_GOLDEN_WHEEL) && EnchantmentHelper.getItemEnchantmentLevel(Enchantments.VANISHING_CURSE, WHEEL_HELMET.get().getDefaultInstance()) == 0) {
            WHEEL_HELMET.get().getDefaultInstance().enchant(Enchantments.VANISHING_CURSE, 1);
        }
    }
}
