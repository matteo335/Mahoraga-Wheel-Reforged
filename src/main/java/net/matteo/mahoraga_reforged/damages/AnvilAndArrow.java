package net.matteo.mahoraga_reforged.damages;

import static net.matteo.mahoraga_reforged.capabilities.Variables.PLAYER_VARIABLES_CAPABILITY;

import net.matteo.mahoraga_reforged.capabilities.Variables;
import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.utils.ModUtils;

import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.TickTask;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;

@SuppressWarnings({"removal", "ConstantConditions"})
public class AnvilAndArrow {

    public AnvilAndArrow(Event event, LevelAccessor world, DamageSource damage, LivingEntity entity) {
        if (damage.is(DamageTypes.FALLING_ANVIL)) {
            double anvil_adapt = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt);

            if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt < 1.0F) {
                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.anviladapt = 1.0;
                    capability.syncPlayerVariables(entity);
                });
                if (entity instanceof Player player) {
                    player.displayClientMessage(Component.literal("Adaptation initiated for anvil damage!"), false);
                }
            } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt < (double) 600.0F) {
                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.anviladapt = anvil_adapt;
                    capability.syncPlayerVariables(entity);
                });
                if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt > (double) 600.0F) {
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation 1 gained for anvil damage!"), false);
                    }

                    if (world instanceof Level level) {
                        level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt < (double) 3600.0F) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));


                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.anviladapt = anvil_adapt;
                    capability.syncPlayerVariables(entity);
                });
                if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt > (double) 3600.0F) {
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation 2 gained for anvil damage!"), false);
                    }

                    if (world instanceof Level level) {
                        level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            } else if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt < (double) 12000.0F) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));


                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.anviladapt = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt);
                    capability.syncPlayerVariables(entity);
                });
                if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt > (double) 12000.0F) {
                    if (entity instanceof Player player) {
                        if (!player.level().isClientSide()) {
                            player.displayClientMessage(Component.literal("Adaptation 3 gained for anvil damage!"), false);
                        }
                    }

                    if (world instanceof Level level) {
                        level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            } else if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt < (double) 48000.0F) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.anviladapt = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt);
                    capability.syncPlayerVariables(entity);
                });
                if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt > (double) 48000.0F) {
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation 4 gained for anvil damage!"), false);
                    }

                    if (world instanceof Level level) {
                        level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            } else if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt < (double) 120000.0F) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));


                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.anviladapt = anvil_adapt;
                    capability.syncPlayerVariables(entity);
                });
                if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt > (double) 120000.0F) {
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Full adaptation gained for anvil damage!"), false);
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
            } else if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).anviladapt >= (double) 120000.0F) {
                if (5 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL)) {
                    if (event != null && event.isCancelable()) {
                        event.setCanceled(true);
                    } else if (event != null && event.hasResult()) {
                        event.setResult(Event.Result.DENY);
                    }
                } else {
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
                }
            }
        }

        if (damage.is(DamageTypes.ARROW)) {
            double arrow_adapt = (double) Math.round(1.08 * entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt);

            if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt < 1) {
                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.arrowadapt = 1.0;
                    capability.syncPlayerVariables(entity);
                });
                if (entity instanceof Player player) {
                    player.displayClientMessage(Component.literal("Adaptation initiated for arrow damage!"), false);
                }
            } else if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt < 600) {
                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.arrowadapt = arrow_adapt;
                    capability.syncPlayerVariables(entity);
                });
                if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt > 600) {
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation 1 gained for arrow damage!"), false);
                    }

                    if (world instanceof Level level) {
                        level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            } else if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt < 3600) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, 0, false, false));


                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.arrowadapt = arrow_adapt;
                    capability.syncPlayerVariables(entity);
                });
                if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt > 3600) {
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation 2 gained for arrow damage!"), false);
                    }

                    if (world instanceof Level level) {
                        if (!level.isClientSide()) {
                            level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                }
            } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt < 12000) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(1, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.arrowadapt = arrow_adapt;
                    capability.syncPlayerVariables(entity);
                });
                if ((entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).arrowadapt > 12000) {
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation 3 gained for arrow damage!"), false);
                    }

                    if (world instanceof Level level) {
                        level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt < 48000) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(2, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.arrowadapt = arrow_adapt;
                    capability.syncPlayerVariables(entity);
                });
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt > 48000) {
                    if (entity instanceof Player player) {
                        player.displayClientMessage(Component.literal("Adaptation 4 gained for arrow damage!"), false);
                    }

                    if (world instanceof Level level) {
                        level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt < 120000) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.arrowadapt = arrow_adapt;
                    capability.syncPlayerVariables(entity);
                });
                if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt > 120000.0) {
                    if (entity instanceof Player player) {
                        if (!player.level().isClientSide()) {
                            player.displayClientMessage(Component.literal("Full adaptation gained for arrow damage!"), false);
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
                    world.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                }
            } else if (entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt >= (double) 120000.0F) {
                if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) == 5) {
                    if (event != null && event.isCancelable()) {
                        event.setCanceled(true);
                    } else if (event != null && event.hasResult()) {
                        event.setResult(Event.Result.DENY);
                    }

                    entity.getAttribute(Attributes.KNOCKBACK_RESISTANCE).addTransientModifier(
                            new AttributeModifier("mahoraga_adaptation", 1.0, AttributeModifier.Operation.ADDITION));
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1,
                            Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));

                    entity.level().getServer().tell(new TickTask(entity.level().getServer().getTickCount() + 2, () ->
                            entity.getAttribute(Attributes.KNOCKBACK_RESISTANCE).removeModifier(ModUtils.adaptation_uuid)));
                }
            }
        }
    }
}
