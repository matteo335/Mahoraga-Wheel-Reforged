package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;

import static net.matteo.mahoraga_reforged.registries.ItemRegistry.WHEEL_HELMET;

import net.matteo.mahoraga_reforged.network.Variables;
import net.matteo.mahoraga_reforged.utils.CuriosUtils;

import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event.Result;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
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
public class Adapt1cProcedure {

    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        execute(event, event.getEntity().level(), event.getSource(), event.getEntity());
    }

    private static void execute(Event event, LevelAccessor world, DamageSource damagesource, LivingEntity entity) {
        if (entity.getItemBySlot(EquipmentSlot.HEAD).getItem() == WHEEL_HELMET.get() || CuriosUtils.getStack(entity).getItem() == WHEEL_HELMET.get()) {
            if (damagesource.is(DamageTypes.GENERIC)) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for normal damage!"), false);
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.06 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for normal damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));


                    double _setval = (double) Math.round(1.06 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for normal damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.06 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for normal damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.06 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for normal damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.06 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for normal damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                    }
                }
            }

            if (damagesource.is(DamageTypes.GENERIC_KILL)) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.generickilladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for god damage!"), false);
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.6 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.generickilladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for god damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.6 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.generickilladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for god damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.6 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.generickilladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for god damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.6 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.generickilladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for god damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.6 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.generickilladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for god damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                    }
                }
            }

            if (damagesource.is(DamageTypes.HOT_FLOOR)) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.hotflooradapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for magmal damage!"), false);
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.hotflooradapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for magmal damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.hotflooradapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for magmal damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.hotflooradapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for magmal damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.hotflooradapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for magmal damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.hotflooradapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for magmal damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                    }
                }
            }

            if (damagesource.is(DamageTypes.IN_FIRE)) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.infireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for flame damage!"), false);
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.infireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for flame damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.infireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for flame damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));


                    double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.infireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for flame damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.infireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for flame damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.infireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for flame damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt >= (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0, false, false));



                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                    }
                }
            }

            if (damagesource.is(DamageTypes.INDIRECT_MAGIC)) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.indirectmagicadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for indirect-magic damage!"), false);
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.indirectmagicadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for indirect-magic damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.indirectmagicadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for indirect-magic damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.indirectmagicadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for indirect-magic damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.indirectmagicadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for indirect-magic damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.indirectmagicadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for indirect-magic damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                    }
                }
            }

            if (damagesource.is(DamageTypes.IN_WALL)) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.inwalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for suffocation damage!"), false);
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.inwalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for suffocation damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.inwalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for suffocation damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.inwalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for suffocation damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));


                    double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.inwalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for suffocation damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.inwalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for suffocation damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                    }
                }
            }

            if (damagesource.is(DamageTypes.LAVA)) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lavaadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for lava damage!"), false);
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lavaadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for lava damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lavaadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for lava damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                        
                    

                    double _setval = (double) Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lavaadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for lava damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                        
                    

                    double _setval = (double) Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lavaadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for lava damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                        
                    

                    double _setval = (double) Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lavaadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            if (!player.level().isClientSide()) {
                                player.displayClientMessage(Component.literal("Full adaptation gained for lava damage!"), false);
                            }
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                }
            }

            if (damagesource.is(DamageTypes.LIGHTNING_BOLT)) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lightningadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });

                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for lightning damage!"), false);
                    }

                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.09 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lightningadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for lightning damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));


                    double _setval = (double) Math.round(1.09 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lightningadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for lightning damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));


                    double _setval = (double) Math.round(1.09 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lightningadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for lightning damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));


                    double _setval = (double) Math.round(1.09 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lightningadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for lightning damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));


                    double _setval = (double) Math.round(1.09 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt);
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lightningadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for lightning damage!"), false);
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
                } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt >= (double) 120000.0F) {
                    if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                }
            }
        }

        if (damagesource.is(DamageTypes.MAGIC)) {
            if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt < 1.0F) {
                double _setval = 1.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.magicadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                if (entity instanceof Player player) {
                    player.displayClientMessage(Component.literal("Adaptation initiated for magic damage!"), false);
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt < (double) 600.0F) {
                double _setval = (double) Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt);
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.magicadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt > (double) 600.0F) {
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation 1 gained for magic damage!"), false);
                    }

                    if (world instanceof Level level) {
                        level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt < (double) 3600.0F) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));


                double _setval = (double) Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt);
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.magicadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt > (double) 3600.0F) {
                    if (entity instanceof Player player) {
                        if (!player.level().isClientSide()) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for magic damage!"), false);
                        }
                    }

                    if (world instanceof Level level) {
                        if (!level.isClientSide()) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt < (double) 12000.0F) {

                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));


                double _setval = (double) Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt);
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.magicadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt > (double) 12000.0F) {

                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation 3 gained for magic damage!"), false);
                    }

                    if (world instanceof Level level) {
                        level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt < (double) 48000.0F) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));


                double _setval = (double) Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt);
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.magicadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt > (double) 48000.0F) {
                    if (entity instanceof Player player) {
                        if (!player.level().isClientSide()) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for magic damage!"), false);
                        }
                    }

                    if (world instanceof Level level) {
                        level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt < (double) 120000.0F) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                double _setval = (double) Math.round(1.05 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt);
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.magicadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt > (double) 120000.0F) {
                    if (entity instanceof Player player) {
                        if (!player.level().isClientSide()) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for magic damage!"), false);
                        }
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
                        if (!level.isClientSide()) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                }
            } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt >= (double) 120000.0F) {
                if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                    if (event != null && event.isCancelable()) {
                        event.setCanceled(true);
                    } else if (event != null && event.hasResult()) {
                        event.setResult(Result.DENY);
                    }
                } else
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
            }
        }
    }
}