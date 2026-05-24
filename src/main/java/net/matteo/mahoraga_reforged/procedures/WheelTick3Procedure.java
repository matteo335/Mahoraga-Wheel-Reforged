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

public class WheelTick3Procedure {
    public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
        if (entity != null) {
          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player _player) {
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for indirect magic damage!"), false);
                        }
                    }

                    Item var249 = itemstack.getItem();
                    if (var249 instanceof WheelItem armor) {
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
                        }
                    }

                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player _player) {
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for indirect magic damage!"), false);
                        }
                    }

                    Item var248 = itemstack.getItem();
                    if (var248 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var248;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for indirect magic damage!"), false);
                        }
                    }

                    Item var247 = itemstack.getItem();
                    if (var247 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var247;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for indirect magic damage!"), false);
                        }
                    }

                    Item var246 = itemstack.getItem();
                    if (var246 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var246;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for indirect magic damage!"), false);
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.indirectmagicadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for suffocation damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for suffocation damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for suffocation damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for suffocation damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for suffocation damage!"), false);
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.inwalladapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for flame damage!"), false);
                        }
                    }

                    Item var261 = itemstack.getItem();
                    if (var261 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var261;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for flame damage!"), false);
                        }
                    }

                    Item var260 = itemstack.getItem();
                    if (var260 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var260;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for flame damage!"), false);
                        }
                    }

                    Item var259 = itemstack.getItem();
                    if (var259 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var259;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for flame damage!"), false);
                        }
                    }

                    Item var258 = itemstack.getItem();
                    if (var258 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var258;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for flame damage!"), false);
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
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
                        }
                    }
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.infireadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for magmal damage!"), false);
                        }
                    }

                    Item var267 = itemstack.getItem();
                    if (var267 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var267;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for magmal damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for magmal damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for magmal damage!"), false);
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
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for magmal damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.hotflooradapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for god damage!"), false);
                        }
                    }

                    Item var273 = itemstack.getItem();
                    if (var273 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var273;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
                        }
                    }

                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for god damage!"), false);
                        }
                    }

                    Item var272 = itemstack.getItem();
                    if (var272 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var272;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for god damage!"), false);
                        }
                    }

                    Item var271 = itemstack.getItem();
                    if (var271 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var271;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for god damage!"), false);
                        }
                    }

                    Item var270 = itemstack.getItem();
                    if (var270 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var270;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for god damage!"), false);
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

                    Item var269 = itemstack.getItem();
                    if (var269 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var269;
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.generickilladapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for normal damage!"), false);
                        }
                    }

                    Item var279 = itemstack.getItem();
                    if (var279 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var279;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for normal damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for normal damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for normal damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for normal damage!"), false);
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

                    Item var275 = itemstack.getItem();
                    if (var275 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var275;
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for freeze damage!"), false);
                        }
                    }

                    Item var285 = itemstack.getItem();
                    if (var285 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var285;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for freeze damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for freeze damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for freeze damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for freeze damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.freezeadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for velocity damage!"), false);
                        }
                    }

                    Item var291 = itemstack.getItem();
                    if (var291 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var291;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for velocity damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for velocity damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for velocity damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for velocity damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.flyintowalladapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for firework damage!"), false);
                        }
                    }

                    Item var297 = itemstack.getItem();
                    if (var297 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var297;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for firework damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for firework damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for firework damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for firework damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.fireworkadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for fireball damage!"), false);
                        }
                    }

                    Item var303 = itemstack.getItem();
                    if (var303 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var303;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for fireball damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for fireball damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for fireball damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for fireball damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.fireballadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for fireball damage!"), false);
                        }
                    }

                    Item var309 = itemstack.getItem();
                    if (var309 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var309;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for fireball damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for fireball damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for fireball damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for fireball damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.fireballadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for stalactite damage!"), false);
                        }
                    }

                    Item var315 = itemstack.getItem();
                    if (var315 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var315;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for stalactite damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for stalactite damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for stalactite damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for stalactite damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.fallingstaladapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for block-debris damage!"), false);
                        }
                    }

                    Item var321 = itemstack.getItem();
                    if (var321 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var321;
                        if (armor instanceof GeoItem) {
                            itemstack.getOrCreateTag().putString("geckoAnim", "rotate");
                        }
                    }

                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for block-debris damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for block-debris damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for block-debris damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for block-debris damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.fallingblockadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for fall damage!"), false);
                        }
                    }

                    Item var327 = itemstack.getItem();
                    if (var327 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var327;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for fall damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for fall damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for fall damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for explosion damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.falladapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

        }
    }
}