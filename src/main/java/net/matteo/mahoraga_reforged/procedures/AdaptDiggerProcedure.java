package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.network.Variables;

import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;


@EventBusSubscriber
public class AdaptDiggerProcedure {

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        execute(event.getLevel(), event.getPlayer());
    }


    private static void execute(LevelAccessor world, Entity entity) {
        if (entity != null) {
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (entity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem() && world.getLevelData().getGameRules().getBoolean(CustomGameRulesRegister.CAN_ADAPT_TO_BLOCK_BREAKING)) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock < 1.0F) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Block-breaking adaptation initiated..."), false);
                        }
                    }

                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.newadaptblock = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock < (double)250.0F) {
                    double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock + 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.newadaptblock = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock == (double)250.0F) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Your block-breaking adaptation has exceeded the soft threshold..."), false);
                        }
                    }

                    double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock + 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.newadaptblock = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock < (double)2500.0F) {
                    double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock + 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.newadaptblock = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock == (double)2500.0F) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Your block-breaking adaptation has exceeded the tough threshold..."), false);
                        }
                    }

                    double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock + 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.newadaptblock = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock < (double)7500.0F) {
                    double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock + 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.newadaptblock = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock == (double)7500.0F) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Your block-breaking adaptation has exceeded the adamantine threshold..."), false);
                        }
                    }

                    double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock + 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.newadaptblock = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock < (double)50000.0F) {
                    double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock + 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.newadaptblock = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock == (double)50000.0F) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Your block-breaking adaptation has reached its limit!!!"), false);
                        }
                    }

                    double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).newadaptblock + 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.newadaptblock = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                }
            }

        }
    }
}