package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.capabilities.Variables;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;

public class ToggleAdaptOnKeyReleasedProcedure {
    public static void execute(LevelAccessor world, Entity entity) {
        if (entity != null) {
            if (world.getLevelData().getGameRules().getBoolean(CustomGameRulesRegister.CAN_ADAPT_TO_BLOCK_BREAKING)) {
                if (entity.isShiftKeyDown()) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).toggleAdaptUnarmed) {
                        boolean _setval = false;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.toggleAdaptUnarmed = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Unarmed-Damage Adaptation Deactivated"), false);
                            }
                        }
                    } else {
                        boolean _setval = true;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.toggleAdaptUnarmed = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Unarmed-Damage Adaptation Activated"), false);
                            }
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).toggleAdaptBlocks) {
                    boolean _setval = false;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.toggleAdaptBlocks = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Block-breaking Adaptation Deactivated"), false);
                        }
                    }
                } else {
                    boolean _setval = true;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.toggleAdaptBlocks = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Block-breaking Adaptation Activated"), false);
                        }
                    }
                }
            } else if (entity instanceof Player _player) {
                if (!_player.level().isClientSide()) {
                    _player.displayClientMessage(Component.literal("Game-rule for this WIP adaptation is currently disabled!"), true);
                }
            }

        }
    }
}