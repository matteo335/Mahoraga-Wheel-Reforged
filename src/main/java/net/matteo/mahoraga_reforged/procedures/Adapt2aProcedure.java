package net.matteo.mahoraga_reforged.procedures;


import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import static net.matteo.mahoraga_reforged.registries.ItemRegistry.WHEEL;
import static net.matteo.mahoraga_reforged.capabilities.Variables.*;
import net.matteo.mahoraga_reforged.utils.CuriosUtils;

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
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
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
import net.minecraft.world.level.levelgen.Heightmap.Types;

@SuppressWarnings("removal")
@EventBusSubscriber
public class Adapt2aProcedure {

    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            execute(event, event.getEntity().level(), event.getSource(), event.getEntity());
        }
    }

    private static void execute(Event event, LevelAccessor world, DamageSource damagesource, LivingEntity entity) {
        if (entity.getItemBySlot(EquipmentSlot.HEAD).getItem() == WHEEL.get() || CuriosUtils.getStack(entity).getItem() == WHEEL.get()) {
            if (damagesource.is(DamageTypes.MOB_PROJECTILE)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobprojectileadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for mob projectile damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.085 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobprojectileadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for mob projectile damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.085 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobprojectileadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for mob projectile damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                    double _setval = (double) Math.round(1.085 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobprojectileadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for mob projectile damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.085 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobprojectileadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for mob projectile damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.085 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobprojectileadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for mob projectile damage!"), false);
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
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).mobprojectileadapt >= (double) 120000.0F) {
                    if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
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

            if (damagesource.is(DamageTypes.ON_FIRE)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.onfireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for burning damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.onfireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for burning damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.onfireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for burning damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.onfireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for burning damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.onfireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for burning damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.onfireadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for burning damage!"), false);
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
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).onfireadapt >= (double) 120000.0F) {
                    if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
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

            if (damagesource.is(DamageTypes.FELL_OUT_OF_WORLD)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outofworldadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation initiated for nihilism damage!"), false);
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outofworldadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for nihilism damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outofworldadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for nihilism damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outofworldadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for nihilism damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outofworldadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for nihilism damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outofworldadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for nihilism damage!"), false);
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
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outofworldadapt >= (double) 120000.0F) {
                    if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
                        if (event != null && event.isCancelable()) {
                            event.setCanceled(true);
                        } else if (event != null && event.hasResult()) {
                            event.setResult(Result.DENY);
                        }
                    } else {
                        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                    }

                    if (entity.getY() < (double) -65.0F) {
                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }

                        if (world.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, (int) entity.getX(), (int) entity.getZ()) >= -63 && world.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, (int) entity.getX(), (int) entity.getZ()) < 320) {
                            entity.teleportTo(entity.getX(), world.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, (int) entity.getX(), (int) entity.getZ()), entity.getZ());
                            if (entity instanceof ServerPlayer player) {
                                player.connection.teleport(entity.getX(), world.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, (int) entity.getX(), (int) entity.getZ()), entity.getZ(), entity.getYRot(), entity.getXRot());
                            }
                        } else {
                            if (entity instanceof ServerPlayer player) {
                                if (!player.level().isClientSide()) {
                                    ResourceKey<Level> destinationType = Level.OVERWORLD;
                                    if (player.level().dimension() == destinationType) {
                                        return;
                                    }

                                    ServerLevel nextLevel = player.server.getLevel(destinationType);
                                    if (nextLevel != null) {
                                        player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                                        player.teleportTo(nextLevel, player.getX(), player.getY(), player.getZ(), player.getYRot(), player.getXRot());
                                        player.connection.send(new ClientboundPlayerAbilitiesPacket(player.getAbilities()));

                                        for (MobEffectInstance _effectinstance : player.getActiveEffects()) {
                                            player.connection.send(new ClientboundUpdateMobEffectPacket(player.getId(), _effectinstance));
                                        }

                                        player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                                    }
                                }
                            }

                            entity.teleportTo(world.getLevelData().getXSpawn(), world.getLevelData().getYSpawn(), world.getLevelData().getZSpawn());
                            if (entity instanceof ServerPlayer player) {
                                
                                player.connection.teleport((double) world.getLevelData().getXSpawn(), world.getLevelData().getYSpawn(), world.getLevelData().getZSpawn(), entity.getYRot(), entity.getXRot());
                            }
                        }
                    }
                }
            }

            if (damagesource.is(DamageTypes.OUTSIDE_BORDER)) {
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt < 1.0F) {
                    double _setval = 1.0F;
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outsideborderadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof Player player) {
                        
                        if (!player.level().isClientSide()) {
                            player.displayClientMessage(Component.literal("Adaptation initiated for border damage!"), false);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt < (double) 600.0F) {
                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outsideborderadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt > (double) 600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 1 gained for border damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt < (double) 3600.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outsideborderadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt > (double) 3600.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 2 gained for border damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt < (double) 12000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outsideborderadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt > (double) 12000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for border damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt < (double) 48000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outsideborderadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt > (double) 48000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Adaptation 4 gained for border damage!"), false);
                        }

                        if (world instanceof Level level) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                    }
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt < (double) 120000.0F) {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    double _setval = (double) Math.round(1.2 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt);
                    entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outsideborderadapt = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt > (double) 120000.0F) {
                        if (entity instanceof Player player) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for border damage!"), false);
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
                } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).outsideborderadapt >= (double) 120000.0F) {
                    if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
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