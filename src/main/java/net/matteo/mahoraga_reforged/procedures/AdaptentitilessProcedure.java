package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.eventbus.api.Event;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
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
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;

@Mod.EventBusSubscriber
public class AdaptentitilessProcedure {

    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            execute(event, event.getEntity().level(), event.getSource(), event.getEntity(), event.getSource().getEntity(), (double)event.getAmount());
        }

    }

    private static void execute(Event event, LevelAccessor world, DamageSource damagesource, Entity entity, Entity sourceentity, double amount) {
        if (damagesource != null && entity != null && sourceentity != null) {
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (entity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem() && (damagesource.is(DamageTypes.PLAYER_ATTACK) || damagesource.is(DamageTypes.MOB_ATTACK) || damagesource.is(DamageTypes.MOB_ATTACK_NO_AGGRO))) {
                ItemStack var331;
                if (sourceentity instanceof LivingEntity) {
                    LivingEntity _livEnt = (LivingEntity)sourceentity;
                    var331 = _livEnt.getMainHandItem();
                } else {
                    var331 = ItemStack.EMPTY;
                }

                if (var331.getItem() instanceof SwordItem) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericswordadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for sword damage! The process seems substantially slower than other adaptations..."), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt < (double)3600.0F) {
                        double _setval = (double)Math.round(1.025 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericswordadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt > (double)3600.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for sword damage!"), false);
                                }
                            }

                            if (entity instanceof LivingEntity _entGetArmor) {
                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var331 = ItemStack.EMPTY;
                            }

                            Item var17 = var331.getItem();
                            if (var17 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var17;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var331 = ItemStack.EMPTY;
                                    }

                                    var331.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), (SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt < (double)36000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.025 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericswordadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt > (double)36000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for sword damage!"), false);
                                }
                            }

                            if (entity instanceof LivingEntity _entGetArmor) {
                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var331 = ItemStack.EMPTY;
                            }

                            Item var287 = var331.getItem();
                            if (var287 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var287;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var331 = ItemStack.EMPTY;
                                    }

                                    var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt < (double)108000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.025 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericswordadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt > (double)108000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for sword damage!"), false);
                                }
                            }

                            if (entity instanceof LivingEntity _entGetArmor) {
                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var331 = ItemStack.EMPTY;
                            }

                            Item var288 = var331.getItem();
                            if (var288 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var288;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var331 = ItemStack.EMPTY;
                                    }

                                    var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt < (double)324000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.025 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericswordadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt > (double)324000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for sword damage!"), false);
                                }
                            }

                            if (entity instanceof LivingEntity _entGetArmor) {
                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var331 = ItemStack.EMPTY;
                            }

                            Item var289 = var331.getItem();
                            if (var289 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var289;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var331 = ItemStack.EMPTY;
                                    }

                                    var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt < (double)720000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.025 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericswordadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt > (double)720000.0F) {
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

                            if (entity instanceof LivingEntity _entGetArmor) {
                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var331 = ItemStack.EMPTY;
                            }

                            Item var291 = var331.getItem();
                            if (var291 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var291;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var331 = ItemStack.EMPTY;
                                    }

                                    var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt >= (double)720000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Event.Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }
                    }
                } else {
                    if (sourceentity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)sourceentity;
                        var331 = _livEnt.getMainHandItem();
                    } else {
                        var331 = ItemStack.EMPTY;
                    }

                    if (var331.getItem() instanceof PickaxeItem) {
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt < 1.0F) {
                            double _setval = 1.0F;
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.genericpickadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation initiated for pickaxe damage! The process is slightly slower than normal..."), false);
                                }
                            }
                        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt < (double)1200.0F) {
                            double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt);
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.genericpickadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt > (double)1200.0F) {
                                if (entity instanceof Player) {
                                    Player _player = (Player)entity;
                                    if (!_player.level().isClientSide()) {
                                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for pickaxe damage!"), false);
                                    }
                                }

                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                    var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var331 = ItemStack.EMPTY;
                                }

                                Item var292 = var331.getItem();
                                if (var292 instanceof WheelItem) {
                                    WheelItem armor = (WheelItem)var292;
                                    if (armor instanceof GeoItem) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                            var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            var331 = ItemStack.EMPTY;
                                        }

                                        var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt < (double)6000.0F) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)entity;
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                                }
                            }

                            double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt);
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.genericpickadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt > (double)6000.0F) {
                                if (entity instanceof Player) {
                                    Player _player = (Player)entity;
                                    if (!_player.level().isClientSide()) {
                                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for pickaxe damage!"), false);
                                    }
                                }

                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                    var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var331 = ItemStack.EMPTY;
                                }

                                Item var293 = var331.getItem();
                                if (var293 instanceof WheelItem) {
                                    WheelItem armor = (WheelItem)var293;
                                    if (armor instanceof GeoItem) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                            var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            var331 = ItemStack.EMPTY;
                                        }

                                        var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt < (double)18000.0F) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)entity;
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                }
                            }

                            double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt);
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.genericpickadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt > (double)18000.0F) {
                                if (entity instanceof Player) {
                                    Player _player = (Player)entity;
                                    if (!_player.level().isClientSide()) {
                                        _player.displayClientMessage(Component.literal("Adaptation 3 gained for pickaxe damage!"), false);
                                    }
                                }

                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                    var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var331 = ItemStack.EMPTY;
                                }

                                Item var294 = var331.getItem();
                                if (var294 instanceof WheelItem) {
                                    WheelItem armor = (WheelItem)var294;
                                    if (armor instanceof GeoItem) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                            var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            var331 = ItemStack.EMPTY;
                                        }

                                        var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt < (double)60000.0F) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)entity;
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                }
                            }

                            double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt);
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.genericpickadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt > (double)60000.0F) {
                                if (entity instanceof Player) {
                                    Player _player = (Player)entity;
                                    if (!_player.level().isClientSide()) {
                                        _player.displayClientMessage(Component.literal("Adaptation 4 gained for pickaxe damage!"), false);
                                    }
                                }

                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                    var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var331 = ItemStack.EMPTY;
                                }

                                Item var295 = var331.getItem();
                                if (var295 instanceof WheelItem) {
                                    WheelItem armor = (WheelItem)var295;
                                    if (armor instanceof GeoItem) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                            var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            var331 = ItemStack.EMPTY;
                                        }

                                        var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt < (double)144000.0F) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)entity;
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                }
                            }

                            double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt);
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.genericpickadapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt > (double)144000.0F) {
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

                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                    var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var331 = ItemStack.EMPTY;
                                }

                                Item var297 = var331.getItem();
                                if (var297 instanceof WheelItem) {
                                    WheelItem armor = (WheelItem)var297;
                                    if (armor instanceof GeoItem) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                            var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            var331 = ItemStack.EMPTY;
                                        }

                                        var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt >= (double)144000.0F) {
                            if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                                if (event != null && event.isCancelable()) {
                                    event.setCanceled(true);
                                } else if (event != null && event.hasResult()) {
                                    event.setResult(Event.Result.DENY);
                                }
                            } else if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)entity;
                                if (!_entity.level().isClientSide()) {
                                    _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                }
                            }
                        }
                    } else {
                        if (sourceentity instanceof LivingEntity) {
                            LivingEntity _livEnt = (LivingEntity)sourceentity;
                            var331 = _livEnt.getMainHandItem();
                        } else {
                            var331 = ItemStack.EMPTY;
                        }

                        if (var331.getItem() instanceof ShovelItem) {
                          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt < 1.0F) {
                                double _setval = 1.0F;
                                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                    capability.genericshoveladapt = _setval;
                                    capability.syncPlayerVariables(entity);
                                });
                                if (entity instanceof Player) {
                                    Player _player = (Player)entity;
                                    if (!_player.level().isClientSide()) {
                                        _player.displayClientMessage(Component.literal("Adaptation initiated for shovel damage! The process is slightly slower than normal..."), false);
                                    }
                                }
                            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt < (double)1200.0F) {
                                double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt);
                                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                    capability.genericshoveladapt = _setval;
                                    capability.syncPlayerVariables(entity);
                                });
                              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt > (double)1200.0F) {
                                    if (entity instanceof Player) {
                                        Player _player = (Player)entity;
                                        if (!_player.level().isClientSide()) {
                                            _player.displayClientMessage(Component.literal("Adaptation 1 gained for shovel damage!"), false);
                                        }
                                    }

                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var331 = ItemStack.EMPTY;
                                    }

                                    Item var298 = var331.getItem();
                                    if (var298 instanceof WheelItem) {
                                        WheelItem armor = (WheelItem)var298;
                                        if (armor instanceof GeoItem) {
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var331 = ItemStack.EMPTY;
                                            }

                                            var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt < (double)6000.0F) {
                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entity = (LivingEntity)entity;
                                    if (!_entity.level().isClientSide()) {
                                        _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                                    }
                                }

                                double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt);
                                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                    capability.genericshoveladapt = _setval;
                                    capability.syncPlayerVariables(entity);
                                });
                              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt > (double)6000.0F) {
                                    if (entity instanceof Player) {
                                        Player _player = (Player)entity;
                                        if (!_player.level().isClientSide()) {
                                            _player.displayClientMessage(Component.literal("Adaptation 2 gained for shovel damage!"), false);
                                        }
                                    }

                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var331 = ItemStack.EMPTY;
                                    }

                                    Item var299 = var331.getItem();
                                    if (var299 instanceof WheelItem) {
                                        WheelItem armor = (WheelItem)var299;
                                        if (armor instanceof GeoItem) {
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var331 = ItemStack.EMPTY;
                                            }

                                            var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt < (double)18000.0F) {
                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entity = (LivingEntity)entity;
                                    if (!_entity.level().isClientSide()) {
                                        _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                    }
                                }

                                double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt);
                                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                    capability.genericshoveladapt = _setval;
                                    capability.syncPlayerVariables(entity);
                                });
                              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt > (double)18000.0F) {
                                    if (entity instanceof Player) {
                                        Player _player = (Player)entity;
                                        if (!_player.level().isClientSide()) {
                                            _player.displayClientMessage(Component.literal("Adaptation 3 gained for shovel damage!"), false);
                                        }
                                    }

                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var331 = ItemStack.EMPTY;
                                    }

                                    Item var300 = var331.getItem();
                                    if (var300 instanceof WheelItem) {
                                        WheelItem armor = (WheelItem)var300;
                                        if (armor instanceof GeoItem) {
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var331 = ItemStack.EMPTY;
                                            }

                                            var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt < (double)60000.0F) {
                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entity = (LivingEntity)entity;
                                    if (!_entity.level().isClientSide()) {
                                        _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                    }
                                }

                                double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt);
                                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                    capability.genericshoveladapt = _setval;
                                    capability.syncPlayerVariables(entity);
                                });
                              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt > (double)60000.0F) {
                                    if (entity instanceof Player) {
                                        Player _player = (Player)entity;
                                        if (!_player.level().isClientSide()) {
                                            _player.displayClientMessage(Component.literal("Adaptation 4 gained for shovel damage!"), false);
                                        }
                                    }

                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var331 = ItemStack.EMPTY;
                                    }

                                    Item var301 = var331.getItem();
                                    if (var301 instanceof WheelItem) {
                                        WheelItem armor = (WheelItem)var301;
                                        if (armor instanceof GeoItem) {
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var331 = ItemStack.EMPTY;
                                            }

                                            var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt < (double)144000.0F) {
                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entity = (LivingEntity)entity;
                                    if (!_entity.level().isClientSide()) {
                                        _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                    }
                                }

                                double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt);
                                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                    capability.genericshoveladapt = _setval;
                                    capability.syncPlayerVariables(entity);
                                });
                              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt > (double)144000.0F) {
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

                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var331 = ItemStack.EMPTY;
                                    }

                                    Item var303 = var331.getItem();
                                    if (var303 instanceof WheelItem) {
                                        WheelItem armor = (WheelItem)var303;
                                        if (armor instanceof GeoItem) {
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var331 = ItemStack.EMPTY;
                                            }

                                            var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt >= (double)144000.0F) {
                                if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                                    if (event != null && event.isCancelable()) {
                                        event.setCanceled(true);
                                    } else if (event != null && event.hasResult()) {
                                        event.setResult(Event.Result.DENY);
                                    }
                                } else if (entity instanceof LivingEntity) {
                                    LivingEntity _entity = (LivingEntity)entity;
                                    if (!_entity.level().isClientSide()) {
                                        _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                    }
                                }
                            }
                        } else {
                            if (sourceentity instanceof LivingEntity) {
                                LivingEntity _livEnt = (LivingEntity)sourceentity;
                                var331 = _livEnt.getMainHandItem();
                            } else {
                                var331 = ItemStack.EMPTY;
                            }

                            if (var331.getItem() instanceof HoeItem) {
                              if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt < 1.0F) {
                                    double _setval = 1.0F;
                                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                        capability.generichoeadapt = _setval;
                                        capability.syncPlayerVariables(entity);
                                    });
                                    if (entity instanceof Player) {
                                        Player _player = (Player)entity;
                                        if (!_player.level().isClientSide()) {
                                            _player.displayClientMessage(Component.literal("Adaptation initiated for hoe damage! The process is slightly slower than normal..."), false);
                                        }
                                    }
                                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt < (double)1200.0F) {
                                    double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt);
                                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                        capability.generichoeadapt = _setval;
                                        capability.syncPlayerVariables(entity);
                                    });
                                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt > (double)1200.0F) {
                                        if (entity instanceof Player) {
                                            Player _player = (Player)entity;
                                            if (!_player.level().isClientSide()) {
                                                _player.displayClientMessage(Component.literal("Adaptation 1 gained for hoe damage!"), false);
                                            }
                                        }

                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                            var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            var331 = ItemStack.EMPTY;
                                        }

                                        Item var304 = var331.getItem();
                                        if (var304 instanceof WheelItem) {
                                            WheelItem armor = (WheelItem)var304;
                                            if (armor instanceof GeoItem) {
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                                    var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                } else {
                                                    var331 = ItemStack.EMPTY;
                                                }

                                                var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt < (double)6000.0F) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entity = (LivingEntity)entity;
                                        if (!_entity.level().isClientSide()) {
                                            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                                        }
                                    }

                                    double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt);
                                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                        capability.generichoeadapt = _setval;
                                        capability.syncPlayerVariables(entity);
                                    });
                                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt > (double)6000.0F) {
                                        if (entity instanceof Player) {
                                            Player _player = (Player)entity;
                                            if (!_player.level().isClientSide()) {
                                                _player.displayClientMessage(Component.literal("Adaptation 2 gained for hoe damage!"), false);
                                            }
                                        }

                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                            var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            var331 = ItemStack.EMPTY;
                                        }

                                        Item var305 = var331.getItem();
                                        if (var305 instanceof WheelItem) {
                                            WheelItem armor = (WheelItem)var305;
                                            if (armor instanceof GeoItem) {
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                                    var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                } else {
                                                    var331 = ItemStack.EMPTY;
                                                }

                                                var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt < (double)18000.0F) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entity = (LivingEntity)entity;
                                        if (!_entity.level().isClientSide()) {
                                            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                        }
                                    }

                                    double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt);
                                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                        capability.generichoeadapt = _setval;
                                        capability.syncPlayerVariables(entity);
                                    });
                                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt > (double)18000.0F) {
                                        if (entity instanceof Player) {
                                            Player _player = (Player)entity;
                                            if (!_player.level().isClientSide()) {
                                                _player.displayClientMessage(Component.literal("Adaptation 3 gained for hoe damage!"), false);
                                            }
                                        }

                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                            var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            var331 = ItemStack.EMPTY;
                                        }

                                        Item var306 = var331.getItem();
                                        if (var306 instanceof WheelItem) {
                                            WheelItem armor = (WheelItem)var306;
                                            if (armor instanceof GeoItem) {
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                                    var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                } else {
                                                    var331 = ItemStack.EMPTY;
                                                }

                                                var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt < (double)60000.0F) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entity = (LivingEntity)entity;
                                        if (!_entity.level().isClientSide()) {
                                            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                        }
                                    }

                                    double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt);
                                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                        capability.generichoeadapt = _setval;
                                        capability.syncPlayerVariables(entity);
                                    });
                                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt > (double)60000.0F) {
                                        if (entity instanceof Player) {
                                            Player _player = (Player)entity;
                                            if (!_player.level().isClientSide()) {
                                                _player.displayClientMessage(Component.literal("Adaptation 4 gained for hoe damage!"), false);
                                            }
                                        }

                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                            var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            var331 = ItemStack.EMPTY;
                                        }

                                        Item var307 = var331.getItem();
                                        if (var307 instanceof WheelItem) {
                                            WheelItem armor = (WheelItem)var307;
                                            if (armor instanceof GeoItem) {
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                                    var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                } else {
                                                    var331 = ItemStack.EMPTY;
                                                }

                                                var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt < (double)144000.0F) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entity = (LivingEntity)entity;
                                        if (!_entity.level().isClientSide()) {
                                            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                        }
                                    }

                                    double _setval = (double)Math.round(1.068 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt);
                                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                        capability.generichoeadapt = _setval;
                                        capability.syncPlayerVariables(entity);
                                    });
                                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt > (double)144000.0F) {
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

                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                            var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            var331 = ItemStack.EMPTY;
                                        }

                                        Item var309 = var331.getItem();
                                        if (var309 instanceof WheelItem) {
                                            WheelItem armor = (WheelItem)var309;
                                            if (armor instanceof GeoItem) {
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                                    var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                } else {
                                                    var331 = ItemStack.EMPTY;
                                                }

                                                var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt >= (double)144000.0F) {
                                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                                        if (event != null && event.isCancelable()) {
                                            event.setCanceled(true);
                                        } else if (event != null && event.hasResult()) {
                                            event.setResult(Event.Result.DENY);
                                        }
                                    } else if (entity instanceof LivingEntity) {
                                        LivingEntity _entity = (LivingEntity)entity;
                                        if (!_entity.level().isClientSide()) {
                                            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                        }
                                    }
                                }
                            } else {
                                if (sourceentity instanceof LivingEntity) {
                                    LivingEntity _livEnt = (LivingEntity)sourceentity;
                                    var331 = _livEnt.getMainHandItem();
                                } else {
                                    var331 = ItemStack.EMPTY;
                                }

                                if (var331.getItem() instanceof AxeItem) {
                                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt < 1.0F) {
                                        double _setval = 1.0F;
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericaxeadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                        if (entity instanceof Player) {
                                            Player _player = (Player)entity;
                                            if (!_player.level().isClientSide()) {
                                                _player.displayClientMessage(Component.literal("Adaptation initiated for axe damage! The process seems slower than other adaptations..."), false);
                                            }
                                        }
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt < (double)1800.0F) {
                                        double _setval = (double)Math.round(1.045 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt);
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericaxeadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt > (double)1800.0F) {
                                            if (entity instanceof Player) {
                                                Player _player = (Player)entity;
                                                if (!_player.level().isClientSide()) {
                                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for axe damage!"), false);
                                                }
                                            }

                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var331 = ItemStack.EMPTY;
                                            }

                                            Item var310 = var331.getItem();
                                            if (var310 instanceof WheelItem) {
                                                WheelItem armor = (WheelItem)var310;
                                                if (armor instanceof GeoItem) {
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var331 = ItemStack.EMPTY;
                                                    }

                                                    var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt < (double)18000.0F) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entity = (LivingEntity)entity;
                                            if (!_entity.level().isClientSide()) {
                                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                                            }
                                        }

                                        double _setval = (double)Math.round(1.045 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt);
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericaxeadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt > (double)18000.0F) {
                                            if (entity instanceof Player) {
                                                Player _player = (Player)entity;
                                                if (!_player.level().isClientSide()) {
                                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for axe damage!"), false);
                                                }
                                            }

                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var331 = ItemStack.EMPTY;
                                            }

                                            Item var311 = var331.getItem();
                                            if (var311 instanceof WheelItem) {
                                                WheelItem armor = (WheelItem)var311;
                                                if (armor instanceof GeoItem) {
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var331 = ItemStack.EMPTY;
                                                    }

                                                    var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt < (double)72000.0F) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entity = (LivingEntity)entity;
                                            if (!_entity.level().isClientSide()) {
                                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                            }
                                        }

                                        double _setval = (double)Math.round(1.045 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt);
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericaxeadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt > (double)72000.0F) {
                                            if (entity instanceof Player) {
                                                Player _player = (Player)entity;
                                                if (!_player.level().isClientSide()) {
                                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for axe damage!"), false);
                                                }
                                            }

                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var331 = ItemStack.EMPTY;
                                            }

                                            Item var312 = var331.getItem();
                                            if (var312 instanceof WheelItem) {
                                                WheelItem armor = (WheelItem)var312;
                                                if (armor instanceof GeoItem) {
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var331 = ItemStack.EMPTY;
                                                    }

                                                    var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt < (double)180000.0F) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entity = (LivingEntity)entity;
                                            if (!_entity.level().isClientSide()) {
                                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                            }
                                        }

                                        double _setval = (double)Math.round(1.045 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt);
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericaxeadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt > (double)180000.0F) {
                                            if (entity instanceof Player) {
                                                Player _player = (Player)entity;
                                                if (!_player.level().isClientSide()) {
                                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for axe damage!"), false);
                                                }
                                            }

                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var331 = ItemStack.EMPTY;
                                            }

                                            Item var313 = var331.getItem();
                                            if (var313 instanceof WheelItem) {
                                                WheelItem armor = (WheelItem)var313;
                                                if (armor instanceof GeoItem) {
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var331 = ItemStack.EMPTY;
                                                    }

                                                    var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt < (double)510000.0F) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entity = (LivingEntity)entity;
                                            if (!_entity.level().isClientSide()) {
                                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                            }
                                        }

                                        double _setval = (double)Math.round(1.045 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt);
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericaxeadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt > (double)510000.0F) {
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

                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var331 = ItemStack.EMPTY;
                                            }

                                            Item var315 = var331.getItem();
                                            if (var315 instanceof WheelItem) {
                                                WheelItem armor = (WheelItem)var315;
                                                if (armor instanceof GeoItem) {
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                                        var331 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var331 = ItemStack.EMPTY;
                                                    }

                                                    var331.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt >= (double)510000.0F) {
                                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                                            if (event != null && event.isCancelable()) {
                                                event.setCanceled(true);
                                            } else if (event != null && event.hasResult()) {
                                                event.setResult(Event.Result.DENY);
                                            }
                                        } else if (entity instanceof LivingEntity) {
                                            LivingEntity _entity = (LivingEntity)entity;
                                            if (!_entity.level().isClientSide()) {
                                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                            }
                                        }
                                    }
                                } else {
                                    Item var386 = Blocks.AIR.asItem();
                                    if (sourceentity instanceof LivingEntity) {
                                        LivingEntity _livEnt = (LivingEntity)sourceentity;
                                        var10001 = _livEnt.getMainHandItem();
                                    } else {
                                        var10001 = ItemStack.EMPTY;
                                    }

                                    if (var386 == var10001.getItem()) {
                                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt < 1.0F) {
                                            double _setval = 1.0F;
                                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                capability.mobattackadapt = _setval;
                                                capability.syncPlayerVariables(entity);
                                            });
                                            if (entity instanceof Player) {
                                                Player _player = (Player)entity;
                                                if (!_player.level().isClientSide()) {
                                                    _player.displayClientMessage(Component.literal("Adaptation initiated for mob damage! It is a strange and slow process..."), false);
                                                }
                                            }
                                        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt < (double)10000.0F) {
                                            double _setval = (double)Math.round(1.04 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt);
                                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                capability.mobattackadapt = _setval;
                                                capability.syncPlayerVariables(entity);
                                            });
                                          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt > (double)10000.0F) {
                                                if (entity instanceof Player) {
                                                    Player _player = (Player)entity;
                                                    if (!_player.level().isClientSide()) {
                                                        _player.displayClientMessage(Component.literal("Adaptation 1 gained for mob damage!"), false);
                                                    }
                                                }

                                                ItemStack var387;
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                                    var387 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                } else {
                                                    var387 = ItemStack.EMPTY;
                                                }

                                                Item var316 = var387.getItem();
                                                if (var316 instanceof WheelItem) {
                                                    WheelItem armor = (WheelItem)var316;
                                                    if (armor instanceof GeoItem) {
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                                            var387 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                        } else {
                                                            var387 = ItemStack.EMPTY;
                                                        }

                                                        var387.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt < (double)60000.0F) {
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entity = (LivingEntity)entity;
                                                if (!_entity.level().isClientSide()) {
                                                    _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                                                }
                                            }

                                            double _setval = (double)Math.round(1.03 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt);
                                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                capability.mobattackadapt = _setval;
                                                capability.syncPlayerVariables(entity);
                                            });
                                          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt > (double)60000.0F) {
                                                if (entity instanceof Player) {
                                                    Player _player = (Player)entity;
                                                    if (!_player.level().isClientSide()) {
                                                        _player.displayClientMessage(Component.literal("Adaptation 2 gained for mob damage!"), false);
                                                    }
                                                }

                                                ItemStack var389;
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                                    var389 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                } else {
                                                    var389 = ItemStack.EMPTY;
                                                }

                                                Item var317 = var389.getItem();
                                                if (var317 instanceof WheelItem) {
                                                    WheelItem armor = (WheelItem)var317;
                                                    if (armor instanceof GeoItem) {
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                                            var389 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                        } else {
                                                            var389 = ItemStack.EMPTY;
                                                        }

                                                        var389.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt < (double)150000.0F) {
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entity = (LivingEntity)entity;
                                                if (!_entity.level().isClientSide()) {
                                                    _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                                }
                                            }

                                            double _setval = (double)Math.round(1.02 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt);
                                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                capability.mobattackadapt = _setval;
                                                capability.syncPlayerVariables(entity);
                                            });
                                          if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt > (double)150000.0F) {
                                                if (entity instanceof Player) {
                                                    Player _player = (Player)entity;
                                                    if (!_player.level().isClientSide()) {
                                                        _player.displayClientMessage(Component.literal("Quasi-Maximal Adaptation (3) gained for mob damage! Further adaptation will be mob specific"), false);
                                                    }
                                                }

                                                ItemStack var391;
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                                    var391 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                } else {
                                                    var391 = ItemStack.EMPTY;
                                                }

                                                Item var318 = var391.getItem();
                                                if (var318 instanceof WheelItem) {
                                                    WheelItem armor = (WheelItem)var318;
                                                    if (armor instanceof GeoItem) {
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                                            var391 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                        } else {
                                                            var391 = ItemStack.EMPTY;
                                                        }

                                                        var391.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                        } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt >= (double)150000.0F) {
                                            String var393 = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).acquiredimmunity;
                                            String var408 = ForgeRegistries.ENTITY_TYPES.getKey(sourceentity.getType()).toString();
                                            if (var393.contains("_|_" + var408 + "_|_")) {
                                                if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                                                    if (event != null && event.isCancelable()) {
                                                        event.setCanceled(true);
                                                    } else if (event != null && event.hasResult()) {
                                                        event.setResult(Event.Result.DENY);
                                                    }
                                                } else if (entity instanceof LivingEntity) {
                                                    LivingEntity _entity = (LivingEntity)entity;
                                                    if (!_entity.level().isClientSide()) {
                                                        _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                                    }
                                                }
                                            } else {
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _entity = (LivingEntity)entity;
                                                    if (!_entity.level().isClientSide()) {
                                                        _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                                    }
                                                }

                                                if (Math.min((double)15.0F, Math.ceil(amount / (double)2.0F)) >= (double) Mth.nextInt(RandomSource.create(), 1, 70)) {
                                                    if (entity instanceof Player) {
                                                        Player _player = (Player)entity;
                                                        if (!_player.level().isClientSide()) {
                                                            _player.displayClientMessage(Component.literal("Complete adaptation gained for " + sourceentity.getDisplayName().getString() + "!"), false);
                                                        }
                                                    }

                                                    var393 = entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).acquiredimmunity;
                                                    String _setval = var393 + "_|_" + ForgeRegistries.ENTITY_TYPES.getKey(sourceentity.getType()).toString() + "_|_";
                                                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                        capability.acquiredimmunity = _setval;
                                                        capability.syncPlayerVariables(entity);
                                                    });
                                                    ItemStack var395;
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                                        var395 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var395 = ItemStack.EMPTY;
                                                    }

                                                    Item var319 = var395.getItem();
                                                    if (var319 instanceof WheelItem) {
                                                        WheelItem armor = (WheelItem)var319;
                                                        if (armor instanceof GeoItem) {
                                                            if (entity instanceof LivingEntity) {
                                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                                var395 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                            } else {
                                                                var395 = ItemStack.EMPTY;
                                                            }

                                                            var395.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                            }

                                            double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt);
                                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                capability.genericitemadapt = _setval;
                                                capability.syncPlayerVariables(entity);
                                            });
                                        }
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt < 1.0F) {
                                        double _setval = 1.0F;
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericitemadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                        if (entity instanceof Player) {
                                            Player _player = (Player)entity;
                                            if (!_player.level().isClientSide()) {
                                                _player.displayClientMessage(Component.literal("Adaptation initiated for item damage!"), false);
                                            }
                                        }
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt < (double)600.0F) {
                                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt);
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericitemadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt > (double)600.0F) {
                                            if (entity instanceof Player) {
                                                Player _player = (Player)entity;
                                                if (!_player.level().isClientSide()) {
                                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for item damage!"), false);
                                                }
                                            }

                                            ItemStack var397;
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var397 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var397 = ItemStack.EMPTY;
                                            }

                                            Item var320 = var397.getItem();
                                            if (var320 instanceof WheelItem) {
                                                WheelItem armor = (WheelItem)var320;
                                                if (armor instanceof GeoItem) {
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                                        var397 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var397 = ItemStack.EMPTY;
                                                    }

                                                    var397.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt < (double)3600.0F) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entity = (LivingEntity)entity;
                                            if (!_entity.level().isClientSide()) {
                                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                                            }
                                        }

                                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt);
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericitemadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt > (double)3600.0F) {
                                            if (entity instanceof Player) {
                                                Player _player = (Player)entity;
                                                if (!_player.level().isClientSide()) {
                                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for item damage!"), false);
                                                }
                                            }

                                            ItemStack var399;
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var399 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var399 = ItemStack.EMPTY;
                                            }

                                            Item var321 = var399.getItem();
                                            if (var321 instanceof WheelItem) {
                                                WheelItem armor = (WheelItem)var321;
                                                if (armor instanceof GeoItem) {
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                                        var399 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var399 = ItemStack.EMPTY;
                                                    }

                                                    var399.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt < (double)12000.0F) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entity = (LivingEntity)entity;
                                            if (!_entity.level().isClientSide()) {
                                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                            }
                                        }

                                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt);
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericitemadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt > (double)12000.0F) {
                                            if (entity instanceof Player) {
                                                Player _player = (Player)entity;
                                                if (!_player.level().isClientSide()) {
                                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for item damage!"), false);
                                                }
                                            }

                                            ItemStack var401;
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var401 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var401 = ItemStack.EMPTY;
                                            }

                                            Item var322 = var401.getItem();
                                            if (var322 instanceof WheelItem) {
                                                WheelItem armor = (WheelItem)var322;
                                                if (armor instanceof GeoItem) {
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                                        var401 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var401 = ItemStack.EMPTY;
                                                    }

                                                    var401.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt < (double)48000.0F) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entity = (LivingEntity)entity;
                                            if (!_entity.level().isClientSide()) {
                                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                            }
                                        }

                                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt);
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericitemadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt > (double)48000.0F) {
                                            if (entity instanceof Player) {
                                                Player _player = (Player)entity;
                                                if (!_player.level().isClientSide()) {
                                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for item damage!"), false);
                                                }
                                            }

                                            ItemStack var403;
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var403 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var403 = ItemStack.EMPTY;
                                            }

                                            Item var323 = var403.getItem();
                                            if (var323 instanceof WheelItem) {
                                                WheelItem armor = (WheelItem)var323;
                                                if (armor instanceof GeoItem) {
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                                        var403 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var403 = ItemStack.EMPTY;
                                                    }

                                                    var403.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt < (double)120000.0F) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entity = (LivingEntity)entity;
                                            if (!_entity.level().isClientSide()) {
                                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                            }
                                        }

                                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt);
                                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                            capability.genericitemadapt = _setval;
                                            capability.syncPlayerVariables(entity);
                                        });
                                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt > (double)120000.0F) {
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

                                            ItemStack var405;
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)entity;
                                                var405 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var405 = ItemStack.EMPTY;
                                            }

                                            Item var325 = var405.getItem();
                                            if (var325 instanceof WheelItem) {
                                                WheelItem armor = (WheelItem)var325;
                                                if (armor instanceof GeoItem) {
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                                        var405 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var405 = ItemStack.EMPTY;
                                                    }

                                                    var405.getOrCreateTag().putString("geckoAnim", "rotate");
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
                                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt >= (double)120000.0F) {
                                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                                            if (event != null && event.isCancelable()) {
                                                event.setCanceled(true);
                                            } else if (event != null && event.hasResult()) {
                                                event.setResult(Event.Result.DENY);
                                            }
                                        } else if (entity instanceof LivingEntity) {
                                            LivingEntity _entity = (LivingEntity)entity;
                                            if (!_entity.level().isClientSide()) {
                                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

        }
    }
}