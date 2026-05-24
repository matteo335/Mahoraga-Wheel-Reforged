package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import net.minecraftforge.registries.ForgeRegistries;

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

public class WheelTick2Procedure {
    public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
        if (entity != null) {
          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for stalagmite damage!"), false);
                        }
                    }

                    Item var225 = itemstack.getItem();
                    if (var225 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var225;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for stalagmite damage!"), false);
                        }
                    }

                    Item var224 = itemstack.getItem();
                    if (var224 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var224;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for stalagmite damage!"), false);
                        }
                    }

                    Item var223 = itemstack.getItem();
                    if (var223 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var223;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for stalagmite damage!"), false);
                        }
                    }

                    Item var222 = itemstack.getItem();
                    if (var222 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var222;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for stalagmite damage!"), false);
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.stalagmiteadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for sonic damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for sonic damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for sonic damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for sonic damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for sonic damage!"), false);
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.sonicboomadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for player explosion damage!"), false);
                        }
                    }

                    Item var237 = itemstack.getItem();
                    if (var237 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var237;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for player explosion damage!"), false);
                        }
                    }

                    Item var236 = itemstack.getItem();
                    if (var236 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var236;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for player explosion damage!"), false);
                        }
                    }

                    Item var235 = itemstack.getItem();
                    if (var235 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var235;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for player explosion damage!"), false);
                        }
                    }

                    Item var234 = itemstack.getItem();
                    if (var234 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var234;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for player explosion damage!"), false);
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

                    Item var233 = itemstack.getItem();
                    if (var233 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var233;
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.playerexplosionadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for main-character damage!"), false);
                        }
                    }

                    Item var243 = itemstack.getItem();
                    if (var243 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var243;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for main-character damage!"), false);
                        }
                    }

                    Item var242 = itemstack.getItem();
                    if (var242 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var242;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for main-character damage!"), false);
                        }
                    }

                    Item var241 = itemstack.getItem();
                    if (var241 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var241;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for main-character damage!"), false);
                        }
                    }

                    Item var240 = itemstack.getItem();
                    if (var240 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var240;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for main-character damage!"), false);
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

                    Item var239 = itemstack.getItem();
                    if (var239 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var239;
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.playerattackadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for border damage!"), false);
                        }
                    }

                    Item var249 = itemstack.getItem();
                    if (var249 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var249;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for border damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for border damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for border damage!"), false);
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
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for border damage!"), false);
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

                    Item var245 = itemstack.getItem();
                    if (var245 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var245;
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.outsideborderadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for nihilism damage!"), false);
                        }
                    }

                    Item var255 = itemstack.getItem();
                    if (var255 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var255;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for nihilism damage!"), false);
                        }
                    }

                    Item var254 = itemstack.getItem();
                    if (var254 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var254;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for nihilism damage!"), false);
                        }
                    }

                    Item var253 = itemstack.getItem();
                    if (var253 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var253;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for nihilism damage!"), false);
                        }
                    }

                    Item var252 = itemstack.getItem();
                    if (var252 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var252;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for nihilism damage!"), false);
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

                    Item var251 = itemstack.getItem();
                    if (var251 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var251;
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.outofworldadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for burning damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for burning damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for burning damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for burning damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for burning damage!"), false);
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

                    Item var257 = itemstack.getItem();
                    if (var257 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var257;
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.onfireadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for projectile mob damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for projectile mob damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for projectile mob damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for projectile mob damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for projectile mob damage!"), false);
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.mobprojectileadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for accidental mob damage!"), false);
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
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for accidental mob damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for accidental mob damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for accidental mob damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for accidental mob damage!"), false);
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

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.mobattnoaggroadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt == (double)(100 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for mob damage!"), false);
                        }
                    }

                    Item var274 = itemstack.getItem();
                    if (var274 instanceof WheelItem) {
                        WheelItem armor = (WheelItem)var274;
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt == (double)(600 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for mob damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt == (double)(1500 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Quasi-Maximal Adaptation (3) gained for mob damage! Further adaptation will be mob specific"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.mobattackadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for magic damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for magic damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for magic damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for magic damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for magic damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.magicadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for lightning damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for lightning damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for lightning damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for lightning damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for lightning damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.lightningadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt >= 1.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt <= (double)(12000 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt == (double)(6 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for lava damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt == (double)(36 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for lava damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt == (double)(120 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for lava damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt == (double)(480 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for lava damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt == (double)(1200 * world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR))) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Full adaptation gained for lava damage!"), false);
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
                }

                double _setval = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt + 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.lavaadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
            }

        }
    }
}
