package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import static net.matteo.mahoraga_reforged.capabilities.Variables.*;
import static net.matteo.mahoraga_reforged.registries.ItemRegistry.WHEEL;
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
import net.minecraft.core.Direction;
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
import net.minecraft.world.level.block.Blocks;

@EventBusSubscriber

@SuppressWarnings("removal")
public class Adapt1bProcedure {

    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        execute(event, event.getEntity().level(), event.getSource(), event.getEntity());
    }

    private static void execute(Event event, LevelAccessor world, DamageSource damagesource, LivingEntity entity) {
        if (entity.getItemBySlot(EquipmentSlot.HEAD).getItem() == WHEEL.get() || CuriosUtils.getStack(entity).getItem() == WHEEL.get()) {

            if (damagesource.is(DamageTypes.FALL)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.falladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for fall damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.04 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.falladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for fall damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.04 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.falladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for fall damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.04 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.falladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for fall damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.04 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.falladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for fall damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.04 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.falladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for fall damage!"), false);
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
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).falladapt >= (double) 120000.0F) {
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

            if (damagesource.is(DamageTypes.FALLING_BLOCK)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingblockadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for debris damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingblockadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for debris damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingblockadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for debris damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingblockadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for debris damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingblockadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for debris damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingblockadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for debris damage!"), false);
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
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingblockadapt >= (double) 120000.0F) {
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

            if (damagesource.is(DamageTypes.FALLING_STALACTITE)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingstaladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for stalactite damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingstaladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for stalactite damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingstaladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for stalactite damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingstaladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for stalactite damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingstaladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for stalactite damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingstaladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for stalactite damage!"), false);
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
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fallingstaladapt >= (double) 120000.0F) {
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

            if (damagesource.is(DamageTypes.FIREBALL)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireballadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for fireball damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireballadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for fireball damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireballadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for fireball damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireballadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for fireball damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireballadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for fireball damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireballadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for fireball damage!"), false);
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
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireballadapt >= (double) 120000.0F) {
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

            if (damagesource.is(DamageTypes.FIREWORKS)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireworkadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for firework damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireworkadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for firework damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireworkadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for firework damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireworkadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for firework damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireworkadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for firework damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireworkadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for firework damage!"), false);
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
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).fireworkadapt >= (double) 120000.0F) {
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

            if (damagesource.is(DamageTypes.FLY_INTO_WALL)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.flyintowalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for velocity damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.1 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.flyintowalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for velocity damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.flyintowalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for velocity damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.flyintowalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for velocity damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.flyintowalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for velocity damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.1 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.flyintowalladapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for velocity damage!"), false);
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
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).flyintowalladapt >= (double) 120000.0F) {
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

            if (damagesource.is(DamageTypes.FREEZE)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.freezeadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for freeze damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.freezeadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for freeze damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.freezeadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for freeze damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.freezeadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for freeze damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.freezeadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for freeze damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.freezeadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for freeze damage!"), false);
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
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).freezeadapt >= (double) 120000.0F) {
                    for (Direction directioniterator : Direction.values()) {
                        if (Blocks.POWDER_SNOW == world.getBlockState(BlockPos.containing((double) directioniterator.getStepX() + entity.getX(), entity.getY() + (double) directioniterator.getStepY(), (double) directioniterator.getStepZ() + entity.getZ())).getBlock()) {
                            world.destroyBlock(BlockPos.containing((double) directioniterator.getStepX() + entity.getX(), entity.getY() + (double) directioniterator.getStepY(), (double) directioniterator.getStepZ() + entity.getZ()), false);
                        }
                    }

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
        }
    }
}