package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.MahoragaReforged;
import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event.Result;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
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

@SuppressWarnings("removal")
@EventBusSubscriber
public class Adapt1aProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            execute(event, event.getEntity().level(), event.getSource(), event.getEntity());
        }

    }

    private static void execute(Event event, LevelAccessor world, DamageSource damagesource, Entity entity) {
        if (damagesource != null && entity != null) {
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (entity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem()) {
                if (!(entity instanceof Player)) {
                    if (entity.getPersistentData().getString("8WheelAdaptations").contains("|" + damagesource + "|")) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 5, 0, false, false));
                            }
                        }

                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 3, 4, false, false));
                            }
                        }
                    } else {
                        MahoragaReforged.queueServerWork(Mth.nextInt(RandomSource.create(), 600, 2400), () -> {
                            if (!entity.getPersistentData().getString("8WheelAdaptations").contains("|" + damagesource + "|")) {
                                CompoundTag tag = entity.getPersistentData();
                                String var10002 = entity.getPersistentData().getString("8WheelAdaptations");
                                tag.putString("8WheelAdaptations", var10002 + "|" + damagesource + "|");

                                if (world instanceof Level _level) {
                                    if (!_level.isClientSide()) {
                                        _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                    } else {
                                        _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                    }
                                }

                                if (entity instanceof LivingEntity _entity) {
                                    if (!_entity.level().isClientSide()) {
                                        _entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 50, 0, false, false));
                                    }
                                }
                            }

                        });
                    }
                }

                if (damagesource.is(DamageTypes.FALLING_ANVIL)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.anviladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for anvil damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.anviladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt > (double)600.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.anviladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt > (double)3600.0F) {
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
                        }
                    } else if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.anviladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt > (double)12000.0F) {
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
                        }
                    } else if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.anviladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt > (double)48000.0F) {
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
                        }
                    } else if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.anviladapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt > (double)120000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for anvil damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer _player) {
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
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
                    } else if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt >= (double)120000.0F) {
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

                if (damagesource.is(DamageTypes.ARROW)) {
                    if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.arrowadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for arrow damage!"), false);
                            }
                        }
                    } else if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.arrowadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt > (double)600.0F) {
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
                        }
                    } else if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.arrowadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt > (double)3600.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.arrowadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if ((entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt > (double)12000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.arrowadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt > (double)48000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.arrowadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt > (double)120000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for arrow damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer _player) {
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt >= (double)120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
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

                if (damagesource.is(DamageTypes.BAD_RESPAWN_POINT)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.badrespawnadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for Intentional Game Design damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).badrespawnadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.badrespawnadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt > (double)600.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for Intentional Game Design damage!"), false);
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).badrespawnadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.badrespawnadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt > (double)3600.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).badrespawnadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.badrespawnadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt > (double)12000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).badrespawnadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.badrespawnadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt > (double)48000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).badrespawnadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.badrespawnadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt > (double)120000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for Intentional Game Design damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer _player) {
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt >= (double)120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                            }
                        }
                    }
                }

                if (damagesource.is(DamageTypes.CACTUS)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.cactusadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for cactus damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).cactusadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.cactusadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt > (double)600.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt));
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.cactusadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt > (double)3600.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for cactus damage!"), false);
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.cactusadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt > (double)12000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.cactusadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt > (double)48000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.cactusadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt > (double)120000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for cactus damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer _player) {
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt >= (double)120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                            }
                        }
                    }
                }

                if (damagesource.is(DamageTypes.CRAMMING)) {
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for crush damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt > (double)600.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt > (double)3600.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt > (double)12000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity livingEntity) {
                            if (!livingEntity.level().isClientSide()) {
                                livingEntity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt > (double)48000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for crush damage!"), false);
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        if (entity instanceof ServerPlayer _player) {
                            Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                            AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                            if (!_ap.isDone()) {
                                for(String criteria : _ap.getRemainingCriteria()) {
                                    _player.getAdvancements().award(_adv, criteria);
                                }
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt > (double)120000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for crush damage!"), false);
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt >= (double)120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                            }
                        }
                    }
                }

                if (damagesource.is(DamageTypes.DRAGON_BREATH)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dragonbreathadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for dragon-breath damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dragonbreathadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt > (double)600.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dragonbreathadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt > (double)3600.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dragonbreathadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt > (double)12000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dragonbreathadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt > (double)48000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dragonbreathadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt > (double)120000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for dragon-breath damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer _player) {
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt >= (double)120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                            }
                        }
                    }
                }

                if (damagesource.is(DamageTypes.DROWN)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.drownadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for drown damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.drownadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt > (double)600.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for drown damage!"), false);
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.drownadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt > (double)3600.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for drown damage!"), false);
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.drownadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt > (double)12000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for drown damage!"), false);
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.drownadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt > (double)48000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for drown damage!"), false);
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.drownadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt > (double)120000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for drown damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer _player) {
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt >= (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 600, 0));
                            }
                        }

                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 600, 3));
                            }
                        }

                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 600, 3));
                            }
                        }

                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                            }
                        }
                    }
                }

                if (damagesource.is(DamageTypes.DRY_OUT)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dryoutadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for dehydration damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dryoutadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt > (double)600.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dryoutadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt > (double)3600.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dryoutadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt > (double)12000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dryoutadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt > (double)48000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dryoutadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt > (double)120000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for dehydration damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer _player) {
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt >= (double)120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                            }
                        }
                    }
                }

                if (damagesource.is(DamageTypes.EXPLOSION)) {
                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt < 1.0F) {
                        entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.PLAYER_EXPLOSION)), -0.01F);
                    }

                  if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.explosionadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for explosion damage!"), false);
                            }
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt < (double)600.0F) {
                        double _setval = (double)Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.explosionadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt > (double)600.0F) {
                            if (entity instanceof Player _player) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt < (double)3600.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.explosionadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt > (double)3600.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt < (double)12000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.explosionadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt > (double)12000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt < (double)48000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.explosionadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt > (double)48000.0F) {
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
                        }
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                            }
                        }

                        double _setval = (double)Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.explosionadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                      if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt > (double)120000.0F) {
                            if (entity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for explosion damage!"), false);
                                }
                            }

                            if (entity instanceof ServerPlayer _player) {
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for(String criteria : _ap.getRemainingCriteria()) {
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt >= (double)120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                            }
                        }
                    }
                }
            }
        }
    }
}
