package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.MahoragaReforged;
import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.utils.CuriosUtils;
import net.matteo.mahoraga_reforged.damages.AnvilAndArrow;

import static net.matteo.mahoraga_reforged.registries.ItemRegistry.WHEEL;
import static net.matteo.mahoraga_reforged.capabilities.Variables.*;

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
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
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

    private static void execute(Event event, LevelAccessor world, DamageSource damagesource, LivingEntity entity) {
        if (entity.getItemBySlot(EquipmentSlot.HEAD).getItem() == WHEEL.get() || CuriosUtils.getStack(entity).getItem() == WHEEL.get()) {
            if (!(entity instanceof Player)) {
                if (entity.getPersistentData().getString("8WheelAdaptations").contains("|" + damagesource + "|")) {
                    entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 5, 0, false, false));
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 3, 4, false, false));
                } else {
                    MahoragaReforged.queueServerWork(Mth.nextInt(RandomSource.create(), 600, 2400), () -> {
                        if (!entity.getPersistentData().getString("8WheelAdaptations").contains("|" + damagesource + "|")) {
                            CompoundTag tag = entity.getPersistentData();
                            String var10002 = entity.getPersistentData().getString("8WheelAdaptations");
                            tag.putString("8WheelAdaptations", var10002 + "|" + damagesource.toString() + "|");

                            if (world instanceof Level level) {
                                level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                            }
                            entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 50, 0, false, false));
                        }
                    });
                }
            }

            new AnvilAndArrow(event, world, damagesource, entity);

            if (damagesource.is(DamageTypes.BAD_RESPAWN_POINT)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.badrespawnadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for Intentional Game Design damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.badrespawnadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for Intentional Game Design damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.badrespawnadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for Intentional Game Design damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.badrespawnadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for Intentional Game Design damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.badrespawnadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for Intentional Game Design damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.badrespawnadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for Intentional Game Design damage!"), false);
                        }

                        if (entity instanceof ServerPlayer player) {
                            Advancement _adv = player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                            AdvancementProgress _ap = player.getAdvancements().getOrStartProgress(_adv);
                            if (!_ap.isDone()) {
                                for (String criteria : _ap.getRemainingCriteria()) {
                                    player.getAdvancements().award(_adv, criteria);
                                }
                            }
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).badrespawnadapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                    }
                }
            }

            if (damagesource.is(DamageTypes.CACTUS)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.cactusadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for cactus damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.cactusadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for cactus damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.08 * (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt));
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.cactusadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for cactus damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.cactusadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for cactus damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.cactusadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for cactus damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.cactusadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for cactus damage!"), false);
                        }

                        if (entity instanceof ServerPlayer player) {
                            Advancement _adv = player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                            AdvancementProgress _ap = player.getAdvancements().getOrStartProgress(_adv);
                            if (!_ap.isDone()) {
                                for (String criteria : _ap.getRemainingCriteria()) {
                                    player.getAdvancements().award(_adv, criteria);
                                }
                            }
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).cactusadapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                    }
                }

                if (damagesource.is(DamageTypes.CRAMMING)) {
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt < 1.0F) {
                        double _setval = 1.0F;
                        entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation initiated for crush damage!"), false);
                        }
                    } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt < (double) 600.0F) {
                        double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt);
                        entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt > (double) 600.0F) {
                            if (entity instanceof Player player) {
                                player.displayClientMessage(Component.literal("Adaptation 1 gained for crush damage!"), false);
                            }

                            if (world instanceof Level level) {
                                level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                            }
                        }
                    } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt < (double) 3600.0F) {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                        double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt);
                        entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt > (double) 3600.0F) {
                            if (entity instanceof Player player) {
                                player.displayClientMessage(Component.literal("Adaptation 2 gained for crush damage!"), false);
                            }

                            if (world instanceof Level level) {
                                level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                            }
                        }
                    } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt < (double) 12000.0F) {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                        double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt);
                        entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt > (double) 12000.0F) {
                            if (entity instanceof Player player) {
                                player.displayClientMessage(Component.literal("Adaptation 3 gained for crush damage!"), false);
                            }

                            if (world instanceof Level level) {
                                level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                            }
                        }
                    } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt < (double) 48000.0F) {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                        double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt);
                        entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt > (double) 48000.0F) {
                            if (entity instanceof Player player) {
                                player.displayClientMessage(Component.literal("Adaptation 4 gained for crush damage!"), false);
                            }

                            if (world instanceof Level level) {
                                level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.NEUTRAL, 1.0F, 1.0F);
                            }
                        }
                    } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt < (double) 120000.0F) {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                        if (entity instanceof ServerPlayer player) {
                            Advancement _adv = player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                            AdvancementProgress _ap = player.getAdvancements().getOrStartProgress(_adv);
                            if (!_ap.isDone()) {
                                for (String criteria : _ap.getRemainingCriteria()) {
                                    player.getAdvancements().award(_adv, criteria);
                                }
                            }
                        }

                        double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt);
                        entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt > (double) 120000.0F) {
                            if (entity instanceof Player player) {
                                player.displayClientMessage(Component.literal("Full adaptation gained for crush damage!"), false);
                            }

                            if (world instanceof Level level) {
                                level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                            }
                        }
                    } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).crammingadapt >= (double) 120000.0F) {
                        if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                            if (event != null && event.isCancelable()) {
                                event.setCanceled(true);
                            } else if (event != null && event.hasResult()) {
                                event.setResult(Result.DENY);
                            }
                        } else {
                            entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                        }
                    }
                }
            }

            if (damagesource.is(DamageTypes.DRAGON_BREATH)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dragonbreathadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for dragon-breath damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dragonbreathadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for dragon-breath damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dragonbreathadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for dragon-breath damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dragonbreathadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for dragon-breath damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dragonbreathadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for dragon-breath damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dragonbreathadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for dragon-breath damage!"), false);
                        }

                        if (entity instanceof ServerPlayer player) {
                            Advancement _adv = player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                            AdvancementProgress _ap = player.getAdvancements().getOrStartProgress(_adv);
                            if (!_ap.isDone()) {
                                for (String criteria : _ap.getRemainingCriteria()) {
                                    player.getAdvancements().award(_adv, criteria);
                                }
                            }
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dragonbreathadapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                    }
                }
            }

            if (damagesource.is(DamageTypes.DROWN)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt < 1.0F) {
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.drownadapt = 1.0F;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for drown damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt < (double) 600.0F) {
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.drownadapt = (double) Math.round(1.05 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt);
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for drown damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.drownadapt = (double) Math.round(1.05 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt);
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for drown damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.05 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.drownadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for drown damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt > (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.05 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.drownadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for drown damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.05 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.drownadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for drown damage!"), false);
                        }

                        if (entity instanceof ServerPlayer player) {
                            Advancement _adv = player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                            AdvancementProgress _ap = player.getAdvancements().getOrStartProgress(_adv);
                            if (!_ap.isDone()) {
                                for (String criteria : _ap.getRemainingCriteria()) {
                                    player.getAdvancements().award(_adv, criteria);
                                }
                            }
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt >= (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 600, 0));
                    entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 600, 3));
                    entity.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 600, 3));


                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                    }
                }
            }

            if (damagesource.is(DamageTypes.DRY_OUT)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dryoutadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for dehydration damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dryoutadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for dehydration damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dryoutadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for dehydration damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dryoutadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for dehydration damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dryoutadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for dehydration damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dryoutadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for dehydration damage!"), false);
                        }

                        if (entity instanceof ServerPlayer player) {
                            Advancement _adv = player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                            AdvancementProgress _ap = player.getAdvancements().getOrStartProgress(_adv);
                            if (!_ap.isDone()) {
                                for (String criteria : _ap.getRemainingCriteria()) {
                                    player.getAdvancements().award(_adv, criteria);
                                }
                            }
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).dryoutadapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                    }
                }
            }

            if (damagesource.is(DamageTypes.EXPLOSION)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).playerexplosionadapt < 1.0F) {
                    entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.PLAYER_EXPLOSION)), -0.01F);
                }

                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.explosionadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for explosion damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.1 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.explosionadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for explosion damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.explosionadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for explosion damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.explosionadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for explosion damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.explosionadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for explosion damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.explosionadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for explosion damage!"), false);
                        }

                        if (entity instanceof ServerPlayer player) {
                            Advancement _adv = player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:cycle_of_rebirth_and_enlightenment"));
                            AdvancementProgress _ap = player.getAdvancements().getOrStartProgress(_adv);
                            if (!_ap.isDone()) {
                                for (String criteria : _ap.getRemainingCriteria()) {
                                    player.getAdvancements().award(_adv, criteria);
                                }
                            }
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).explosionadapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) - 1), false, false));
                    }
                }
            }
        }
    }
}
