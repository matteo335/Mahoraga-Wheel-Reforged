package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event.Result;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.eventbus.api.Event;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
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

@EventBusSubscriber
public class Adapt3bProcedure {

    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            execute(event, event.getEntity().level(), event.getSource(), event.getEntity(), (double)event.getAmount());
        }
    }

    private static void execute(Event event, LevelAccessor world, DamageSource damagesource, Entity entity, double amount) {
        if (damagesource != null && entity != null) {
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (entity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem()) {
                if (damagesource.is(DamageTypes.WITHER)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witheradapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for wither damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witheradapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt > (double)600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for wither damage!"), false);
                                }
                            }

                            ItemStack var181;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var181 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var181 = ItemStack.EMPTY;
                            }

                            Item var158 = var181.getItem();
                            if (var158 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var158;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var181 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var181 = ItemStack.EMPTY;
                                    }

                                    var181.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.07 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witheradapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt > (double)3600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for wither damage!"), false);
                                }
                            }

                            ItemStack var179;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var179 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var179 = ItemStack.EMPTY;
                            }

                            Item var157 = var179.getItem();
                            if (var157 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var157;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var179 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var179 = ItemStack.EMPTY;
                                    }

                                    var179.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.06 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witheradapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt > (double)12000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for wither damage!"), false);
                                }
                            }

                            ItemStack var177;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var177 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var177 = ItemStack.EMPTY;
                            }

                            Item var156 = var177.getItem();
                            if (var156 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var156;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var177 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var177 = ItemStack.EMPTY;
                                    }

                                    var177.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witheradapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt > (double)48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for wither damage!"), false);
                                }
                            }

                            ItemStack var175;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var175 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var175 = ItemStack.EMPTY;
                            }

                            Item var155 = var175.getItem();
                            if (var155 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var155;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var175 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var175 = ItemStack.EMPTY;
                                    }

                                    var175.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.04 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witheradapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt > (double)120000.0F) {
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

                            ItemStack var173;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var173 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var173 = ItemStack.EMPTY;
                            }

                            Item var154 = var173.getItem();
                            if (var154 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var154;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var173 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var173 = ItemStack.EMPTY;
                                    }

                                    var173.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt >= (double)120000.0F) {
                        if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }
                    }
                }

                if (damagesource.is(DamageTypes.WITHER_SKULL)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witherskulladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for wither-skull damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.07 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witherskulladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt > (double)600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for wither-skull damage!"), false);
                                }
                            }

                            ItemStack var191;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var191 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var191 = ItemStack.EMPTY;
                            }

                            Item var164 = var191.getItem();
                            if (var164 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var164;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var191 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var191 = ItemStack.EMPTY;
                                    }

                                    var191.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.06 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witherskulladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt > (double)3600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for wither-skull damage!"), false);
                                }
                            }

                            ItemStack var189;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var189 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var189 = ItemStack.EMPTY;
                            }

                            Item var163 = var189.getItem();
                            if (var163 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var163;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var189 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var189 = ItemStack.EMPTY;
                                    }

                                    var189.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witherskulladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt > (double)12000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for wither-skull damage!"), false);
                                }
                            }

                            ItemStack var187;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var187 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var187 = ItemStack.EMPTY;
                            }

                            Item var162 = var187.getItem();
                            if (var162 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var162;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var187 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var187 = ItemStack.EMPTY;
                                    }

                                    var187.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.04 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witherskulladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt > (double)48000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for wither-skull damage!"), false);
                                }
                            }

                            ItemStack var185;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var185 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var185 = ItemStack.EMPTY;
                            }

                            Item var161 = var185.getItem();
                            if (var161 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var161;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var185 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var185 = ItemStack.EMPTY;
                                    }

                                    var185.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.03 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witherskulladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt > (double)120000.0F) {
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

                            ItemStack var183;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var183 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var183 = ItemStack.EMPTY;
                            }

                            Item var160 = var183.getItem();
                            if (var160 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var160;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var183 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var183 = ItemStack.EMPTY;
                                    }

                                    var183.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt >= (double)120000.0F) {
                        if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }
                    }
                }

                if (!damagesource.is(DamageTypes.FALLING_ANVIL) && !damagesource.is(DamageTypes.ARROW) && !damagesource.is(DamageTypes.BAD_RESPAWN_POINT) && !damagesource.is(DamageTypes.CACTUS) && !damagesource.is(DamageTypes.CRAMMING) && !damagesource.is(DamageTypes.DRAGON_BREATH) && !damagesource.is(DamageTypes.DROWN) && !damagesource.is(DamageTypes.DRY_OUT) && !damagesource.is(DamageTypes.EXPLOSION) && !damagesource.is(DamageTypes.FALL) && !damagesource.is(DamageTypes.FALLING_BLOCK) && !damagesource.is(DamageTypes.FALLING_STALACTITE) && !damagesource.is(DamageTypes.FIREBALL) && !damagesource.is(DamageTypes.FIREWORKS) && !damagesource.is(DamageTypes.FLY_INTO_WALL) && !damagesource.is(DamageTypes.FREEZE) && !damagesource.is(DamageTypes.GENERIC) && !damagesource.is(DamageTypes.GENERIC_KILL) && !damagesource.is(DamageTypes.HOT_FLOOR) && !damagesource.is(DamageTypes.IN_FIRE) && !damagesource.is(DamageTypes.IN_WALL) && !damagesource.is(DamageTypes.INDIRECT_MAGIC) && !damagesource.is(DamageTypes.LAVA) && !damagesource.is(DamageTypes.LIGHTNING_BOLT) && !damagesource.is(DamageTypes.MAGIC) && !damagesource.is(DamageTypes.MOB_ATTACK) && !damagesource.is(DamageTypes.MOB_ATTACK_NO_AGGRO) && !damagesource.is(DamageTypes.MOB_PROJECTILE) && !damagesource.is(DamageTypes.ON_FIRE) && !damagesource.is(DamageTypes.FELL_OUT_OF_WORLD) && !damagesource.is(DamageTypes.OUTSIDE_BORDER) && !damagesource.is(DamageTypes.PLAYER_ATTACK) && !damagesource.is(DamageTypes.PLAYER_EXPLOSION) && !damagesource.is(DamageTypes.SONIC_BOOM) && !damagesource.is(DamageTypes.STALAGMITE) && !damagesource.is(DamageTypes.STARVE) && !damagesource.is(DamageTypes.STING) && !damagesource.is(DamageTypes.SWEET_BERRY_BUSH) && !damagesource.is(DamageTypes.THORNS) && !damagesource.is(DamageTypes.THROWN) && !damagesource.is(DamageTypes.TRIDENT) && !damagesource.is(DamageTypes.UNATTRIBUTED_FIREBALL) && !damagesource.is(DamageTypes.WITHER) && !damagesource.is(DamageTypes.WITHER_SKULL)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L5customadapt.contains("_|_" + damagesource + "_|_")) {
                        if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L4customadapt.contains("_|_" + damagesource + "_|_")) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        if (1 == Mth.nextInt(RandomSource.create(), 1, (int)Math.round(Math.max(1.0F, (double)25.0F - amount / (double)2.0F)))) {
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

                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Specialised damage source fully interpretted and completely diminished. Adaptation V acquired for \"" + damagesource + "\" damage!"), false);
                                }
                            }

                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)entity;
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 25, 4, false, false));
                                }
                            }

                            String var206 = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L5customadapt;
                            String _setval = var206 + "_|_" + damagesource + "_|_";
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.L5customadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                            ItemStack var207;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var207 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var207 = ItemStack.EMPTY;
                            }

                            Item var170 = var207.getItem();
                            if (var170 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var170;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var207 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var207 = ItemStack.EMPTY;
                                    }

                                    var207.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L3customadapt.contains("_|_" + damagesource + "_|_")) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        if (1 == Mth.nextInt(RandomSource.create(), 1, (int)Math.round(Math.max(1.0F, (double)20.0F - amount / (double)2.0F)))) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Complex analysis complete. Adaptation IV acquired for specialised damage: \"" + damagesource + "\" ..."), false);
                                }
                            }

                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)entity;
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 22, 4, false, false));
                                }
                            }

                            String var193 = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L4customadapt;
                            String _setval = var193 + "_|_" + damagesource + "_|_";
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.L4customadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                            ItemStack var194;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var194 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var194 = ItemStack.EMPTY;
                            }

                            Item var165 = var194.getItem();
                            if (var165 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var165;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var194 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var194 = ItemStack.EMPTY;
                                    }

                                    var194.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L2customadapt.contains("_|_" + damagesource + "_|_")) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        if (1 == Mth.nextInt(RandomSource.create(), 1, (int)Math.round(Math.max(1.0F, (double)15.0F - amount / (double)2.0F)))) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Detailed analysis complete. Adaptation III acquired for specialised damage source: \"" + damagesource + "\" ..."), false);
                                }
                            }

                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)entity;
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 19, 4, false, false));
                                }
                            }

                            String var196 = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L3customadapt;
                            String _setval = var196 + "_|_" + damagesource + "_|_";
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.L3customadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                            ItemStack var197;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var197 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var197 = ItemStack.EMPTY;
                            }

                            Item var166 = var197.getItem();
                            if (var166 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var166;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var197 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var197 = ItemStack.EMPTY;
                                    }

                                    var197.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L1customadapt.contains("_|_" + damagesource + "_|_")) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        if (1 == Mth.nextInt(RandomSource.create(), 1, (int)Math.round(Math.max(1.0F, (double)10.0F - amount / (double)2.0F)))) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Basic analysis complete. Adaptation II acquired for specialised damage source: \"" + damagesource + "\" ..."), false);
                                }
                            }

                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)entity;
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 16, 4, false, false));
                                }
                            }

                            String var199 = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L2customadapt;
                            String _setval = var199 + "_|_" + damagesource + "_|_";
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.L2customadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                            ItemStack var200;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var200 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var200 = ItemStack.EMPTY;
                            }

                            Item var167 = var200.getItem();
                            if (var167 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var167;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var200 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var200 = ItemStack.EMPTY;
                                    }

                                    var200.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L0customadapt.contains("_|_" + damagesource + "_|_")) {
                        if (1 == Mth.nextInt(RandomSource.create(), 1, (int)Math.round(Math.max(1.0F, (double)5.0F - amount / (double)2.0F)))) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Rudimentary analysis complete. Adaptation I acquired for \"" + damagesource + "\" damage..."), false);
                                }
                            }

                            String var202 = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L1customadapt;
                            String _setval = var202 + "_|_" + damagesource + "_|_";
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.L1customadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                            ItemStack var203;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var203 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var203 = ItemStack.EMPTY;
                            }

                            Item var168 = var203.getItem();
                            if (var168 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var168;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var203 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var203 = ItemStack.EMPTY;
                                    }

                                    var203.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)entity;
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 13, 4, false, false));
                                }
                            }
                        }
                    } else {
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("New specialised damage-type detected. Atemporal adaptation process initiated for \"" + damagesource + "\" damage..."), false);
                            }
                        }

                        String var205 = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).L0customadapt;
                        String _setval = var205 + "_|_" + damagesource + "_|_";
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.L0customadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                }

                if (damagesource.is(DamageTypes.ON_FIRE)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt >= (double)120000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.infireadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Advancing completed \"burning damage\" adaptation into more general adaptation: flame damage"), false);
                            }
                        }
                    }
                } else if (damagesource.is(DamageTypes.IN_FIRE)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt >= (double)120000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.onfireadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Advancing completed \"flame damage\" adaptation into more specified adaptation: burning damage"), false);
                            }
                        }
                    }

                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt >= (double)120000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.lavaadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Advancing completed \"flame damage\" adaptation into more general adaptation: lava damage"), false);
                            }
                        }
                    }
                } else if (damagesource.is(DamageTypes.LAVA)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt >= (double)120000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.infireadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Advancing completed \"lava damage\" adaptation into more specified adaptation: flame damage"), false);
                            }
                        }
                    }
                } else if (damagesource.is(DamageTypes.FALL)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt >= (double)120000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outofworldadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Advancing completed \"fall damage\" adaptation by expanding interpretation. Now adapting to: void damage"), false);
                            }
                        }
                    }
                } else if (damagesource.is(DamageTypes.FELL_OUT_OF_WORLD)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt >= (double)120000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.falladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Advancing completed \"void damage\" adaptation by narrowing interpretation. Now adapting to: fall damage"), false);
                            }
                        }
                    }
                } else if (damagesource.is(DamageTypes.DROWN)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double)120000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.inwalladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Advancing completed \"drown damage\" adaptation by generalising asphyxiation. Now adapting to: suffocation damage"), false);
                            }
                        }
                    }
                } else if (damagesource.is(DamageTypes.IN_WALL) && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt >= (double)120000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.drownadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Advancing completed \"suffocation damage\" adaptation by generalising asphyxiation. Now adapting to: drown damage"), false);
                        }
                    }
                }

                if (damagesource.is(DamageTypes.FALLING_ANVIL)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt >= (double)120000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingblockadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Advancing completed anvil damage into general \"falling block damage\"."), false);
                            }
                        }
                    }
                } else if (damagesource.is(DamageTypes.FALLING_BLOCK) && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt >= (double)120000.0F && entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.anviladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Advancing completed 'falling block' damage into specific form 'anvil' damage adaptation."), false);
                        }
                    }
                }
            }

        }
    }
}