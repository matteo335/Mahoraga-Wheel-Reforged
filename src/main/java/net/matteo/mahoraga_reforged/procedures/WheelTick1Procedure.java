package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.registries.ForgeRegistries;

public class WheelTick1Procedure {
    public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
        if (entity != null) {
          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for item damage!"), false);
                        }
                    }

                    Item var266 = itemstack.getItem();
                    if (var266 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var266;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for item damage!"), false);
                        }
                    }

                    Item var265 = itemstack.getItem();
                    if (var265 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var265;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for item damage!"), false);
                        }
                    }

                    Item var264 = itemstack.getItem();
                    if (var264 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var264;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for item damage!"), false);
                        }
                    }

                    Item var263 = itemstack.getItem();
                    if (var263 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var263;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for item damage!"), false);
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

                    Item _adv = itemstack.getItem();
                    if (_adv instanceof WheelItem) {
                        WheelItem armor = (WheelItem)_adv;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericitemadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt == (double)(18 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for axe damage!"), false);
                        }
                    }

                    Item _adv = itemstack.getItem();
                    if (_adv instanceof WheelItem) {
                        WheelItem armor = (WheelItem)_adv;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt == (double)(180 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for axe damage!"), false);
                        }
                    }

                    Item _adv = itemstack.getItem();
                    if (_adv instanceof WheelItem) {
                        WheelItem armor = (WheelItem)_adv;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt == (double)(720 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for axe damage!"), false);
                        }
                    }

                    Item _adv = itemstack.getItem();
                    if (_adv instanceof WheelItem) {
                        WheelItem armor = (WheelItem)_adv;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt == (double)(1800 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for axe damage!"), false);
                        }
                    }

                    Item _adv = itemstack.getItem();
                    if (_adv instanceof WheelItem) {
                        WheelItem armor = (WheelItem)_adv;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt == (double)(5100 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for axe damage!"), false);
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

                    Item _adv = itemstack.getItem();
                    if (_adv instanceof WheelItem) {
                        WheelItem armor = (WheelItem)_adv;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericaxeadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt == (double)(12 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for hoe (the farming kind) damage!"), false);
                        }
                    }

                    Item var278 = itemstack.getItem();
                    if (var278 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var278;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt == (double)(60 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for hoe damage!"), false);
                        }
                    }

                    Item var277 = itemstack.getItem();
                    if (var277 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var277;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt == (double)(180 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for hoe damage!"), false);
                        }
                    }

                    Item var276 = itemstack.getItem();
                    if (var276 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var276;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt == (double)(600 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for hoe damage!"), false);
                        }
                    }

                    Item _adv = itemstack.getItem();
                    if (_adv instanceof WheelItem) {
                        WheelItem armor = (WheelItem)_adv;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt == (double)(1440 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for hoe damage!"), false);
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

                    Item _adv = itemstack.getItem();
                    if (_adv instanceof WheelItem) {
                        WheelItem armor = (WheelItem)_adv;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.generichoeadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt == (double)(12 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for shovel damage!"), false);
                        }
                    }

                    Item var284 = itemstack.getItem();
                    if (var284 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var284;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt == (double)(60 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for shovel damage!"), false);
                        }
                    }

                    Item var283 = itemstack.getItem();
                    if (var283 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var283;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt == (double)(180 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for shovel damage!"), false);
                        }
                    }

                    Item var282 = itemstack.getItem();
                    if (var282 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var282;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt == (double)(600 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for shovel damage!"), false);
                        }
                    }

                    Item var281 = itemstack.getItem();
                    if (var281 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var281;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt == (double)(1440 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for shovel damage!"), false);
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

                    Item var280 = itemstack.getItem();
                    if (var280 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var280;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericshoveladapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt == (double)(12 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for pickaxe damage!"), false);
                        }
                    }

                    Item var290 = itemstack.getItem();
                    if (var290 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var290;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt == (double)(60 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for pickaxe damage!"), false);
                        }
                    }

                    Item var289 = itemstack.getItem();
                    if (var289 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var289;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt == (double)(180 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for pickaxe damage!"), false);
                        }
                    }

                    Item var288 = itemstack.getItem();
                    if (var288 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var288;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt == (double)(600 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for pickaxe damage!"), false);
                        }
                    }

                    Item var287 = itemstack.getItem();
                    if (var287 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var287;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt == (double)(1440 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for pickaxe damage!"), false);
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

                    Item var286 = itemstack.getItem();
                    if (var286 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var286;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericpickadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for sword damage!"), false);
                        }
                    }

                    Item var296 = itemstack.getItem();
                    if (var296 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var296;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt == (double)(360 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for sword damage!"), false);
                        }
                    }

                    Item var295 = itemstack.getItem();
                    if (var295 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var295;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt == (double)(1080 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for sword damage!"), false);
                        }
                    }

                    Item var294 = itemstack.getItem();
                    if (var294 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var294;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt == (double)(3240 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for sword damage!"), false);
                        }
                    }

                    Item var293 = itemstack.getItem();
                    if (var293 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var293;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt == (double)(7200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for sword damage!"), false);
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

                    Item var292 = itemstack.getItem();
                    if (var292 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var292;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericswordadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for wither-skull damage!"), false);
                        }
                    }

                    Item var302 = itemstack.getItem();
                    if (var302 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var302;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for wither-skull damage!"), false);
                        }
                    }

                    Item var301 = itemstack.getItem();
                    if (var301 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var301;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for wither-skull damage!"), false);
                        }
                    }

                    Item var300 = itemstack.getItem();
                    if (var300 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var300;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for wither-skull damage!"), false);
                        }
                    }

                    Item var299 = itemstack.getItem();
                    if (var299 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var299;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for wither-skull damage!"), false);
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

                    Item var298 = itemstack.getItem();
                    if (var298 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var298;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.witherskulladapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for wither damage!"), false);
                        }
                    }

                    Item var308 = itemstack.getItem();
                    if (var308 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var308;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for wither damage!"), false);
                        }
                    }

                    Item var307 = itemstack.getItem();
                    if (var307 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var307;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for wither damage!"), false);
                        }
                    }

                    Item var306 = itemstack.getItem();
                    if (var306 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var306;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for wither damage!"), false);
                        }
                    }

                    Item var305 = itemstack.getItem();
                    if (var305 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var305;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for wither damage!"), false);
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

                    Item var304 = itemstack.getItem();
                    if (var304 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var304;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.witheradapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).unattributedfireballadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).unattributedfireballadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).unattributedfireballadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for specialised fireball damage!"), false);
                        }
                    }

                    Item var314 = itemstack.getItem();
                    if (var314 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var314;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).unattributedfireballadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for specialised fireball damage!"), false);
                        }
                    }

                    Item var313 = itemstack.getItem();
                    if (var313 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var313;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).unattributedfireballadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for specialised fireball damage!"), false);
                        }
                    }

                    Item var312 = itemstack.getItem();
                    if (var312 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var312;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).unattributedfireballadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for specialised fireball damage!"), false);
                        }
                    }

                    Item var311 = itemstack.getItem();
                    if (var311 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var311;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).unattributedfireballadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for specialised fireball damage!"), false);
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

                    Item var310 = itemstack.getItem();
                    if (var310 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var310;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).unattributedfireballadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.unattributedfireballadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).tridentadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).tridentadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).tridentadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for trident damage!"), false);
                        }
                    }

                    Item var320 = itemstack.getItem();
                    if (var320 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var320;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).tridentadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for trident damage!"), false);
                        }
                    }

                    Item var319 = itemstack.getItem();
                    if (var319 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var319;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).tridentadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for trident damage!"), false);
                        }
                    }

                    Item var318 = itemstack.getItem();
                    if (var318 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var318;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).tridentadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for trident damage!"), false);
                        }
                    }

                    Item var317 = itemstack.getItem();
                    if (var317 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var317;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).tridentadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for trident damage!"), false);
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

                    Item var316 = itemstack.getItem();
                    if (var316 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var316;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).tridentadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.tridentadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thrownadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thrownadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thrownadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for throw damage!"), false);
                        }
                    }

                    Item var326 = itemstack.getItem();
                    if (var326 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var326;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thrownadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for throw damage!"), false);
                        }
                    }

                    Item var325 = itemstack.getItem();
                    if (var325 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var325;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thrownadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for thorn damage!"), false);
                        }
                    }

                    Item var324 = itemstack.getItem();
                    if (var324 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var324;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thrownadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for throw damage!"), false);
                        }
                    }

                    Item var323 = itemstack.getItem();
                    if (var323 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var323;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thrownadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for throw damage!"), false);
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

                    Item var322 = itemstack.getItem();
                    if (var322 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var322;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thrownadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.thrownadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thornsadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thornsadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thornsadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for thorn damage!"), false);
                        }
                    }

                    Item var332 = itemstack.getItem();
                    if (var332 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var332;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thornsadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for thorn damage!"), false);
                        }
                    }

                    Item var331 = itemstack.getItem();
                    if (var331 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var331;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thornsadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for thorn damage!"), false);
                        }
                    }

                    Item var330 = itemstack.getItem();
                    if (var330 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var330;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thornsadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for thorn damage!"), false);
                        }
                    }

                    Item var329 = itemstack.getItem();
                    if (var329 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var329;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thornsadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for thorn damage!"), false);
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

                    Item var328 = itemstack.getItem();
                    if (var328 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var328;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thornsadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.thornsadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for berrybush damage!"), false);
                        }
                    }

                    Item var338 = itemstack.getItem();
                    if (var338 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var338;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for berrybush damage!"), false);
                        }
                    }

                    Item var337 = itemstack.getItem();
                    if (var337 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var337;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for berrybush damage!"), false);
                        }
                    }

                    Item var336 = itemstack.getItem();
                    if (var336 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var336;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for berrybush damage!"), false);
                        }
                    }

                    Item var335 = itemstack.getItem();
                    if (var335 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var335;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for berrybush damage!"), false);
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

                    Item var334 = itemstack.getItem();
                    if (var334 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var334;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.sweetberryadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stingadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stingadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stingadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for sting damage!"), false);
                        }
                    }

                    Item var344 = itemstack.getItem();
                    if (var344 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var344;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stingadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for sting damage!"), false);
                        }
                    }

                    Item var343 = itemstack.getItem();
                    if (var343 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var343;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stingadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for sting damage!"), false);
                        }
                    }

                    Item var342 = itemstack.getItem();
                    if (var342 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var342;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stingadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for sting damage!"), false);
                        }
                    }

                    Item var341 = itemstack.getItem();
                    if (var341 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var341;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stingadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for sting damage!"), false);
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

                    Item var340 = itemstack.getItem();
                    if (var340 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var340;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stingadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.stingadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for starve damage!"), false);
                        }
                    }

                    Item var350 = itemstack.getItem();
                    if (var350 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var350;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for starve damage!"), false);
                        }
                    }

                    Item var349 = itemstack.getItem();
                    if (var349 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var349;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for starve damage!"), false);
                        }
                    }

                    Item var348 = itemstack.getItem();
                    if (var348 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var348;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for starve damage!"), false);
                        }
                    }

                    Item var347 = itemstack.getItem();
                    if (var347 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var347;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for starve damage!"), false);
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

                    Item var346 = itemstack.getItem();
                    if (var346 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var346;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.starveadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

        }
    }
}
