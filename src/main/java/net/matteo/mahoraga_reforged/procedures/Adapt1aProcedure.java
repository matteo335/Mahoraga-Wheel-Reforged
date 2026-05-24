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
                                ItemStack var9;
                                if (entity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity)entity;
                                    var9 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var9 = ItemStack.EMPTY;
                                }

                                Item patt3480$temp = var9.getItem();
                                if (patt3480$temp instanceof WheelItem) {
                                    WheelItem armor = (WheelItem)patt3480$temp;
                                    if (armor instanceof GeoItem) {
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _entGetArmor = (LivingEntity)entity;
                                            var9 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            var9 = ItemStack.EMPTY;
                                        }

                                        var9.getOrCreateTag().putString("geckoAnim", "rotate");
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
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for anvil damage!"), false);
                                }
                            }

                            ItemStack var441;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var441 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var441 = ItemStack.EMPTY;
                            }

                            Item var376 = var441.getItem();
                            if (var376 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var376;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var441 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var441 = ItemStack.EMPTY;
                                    }

                                    var441.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for anvil damage!"), false);
                                }
                            }

                            ItemStack var439;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var439 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var439 = ItemStack.EMPTY;
                            }

                            Item var375 = var439.getItem();
                            if (var375 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var375;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var439 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var439 = ItemStack.EMPTY;
                                    }

                                    var439.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for anvil damage!"), false);
                                }
                            }

                            ItemStack var437;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var437 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var437 = ItemStack.EMPTY;
                            }

                            Item var374 = var437.getItem();
                            if (var374 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var374;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var437 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var437 = ItemStack.EMPTY;
                                    }

                                    var437.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for anvil damage!"), false);
                                }
                            }

                            ItemStack var435;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var435 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var435 = ItemStack.EMPTY;
                            }

                            Item var373 = var435.getItem();
                            if (var373 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var373;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var435 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var435 = ItemStack.EMPTY;
                                    }

                                    var435.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for anvil damage!"), false);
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

                            ItemStack var433;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var433 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var433 = ItemStack.EMPTY;
                            }

                            Item var372 = var433.getItem();
                            if (var372 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var372;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var433 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var433 = ItemStack.EMPTY;
                                    }

                                    var433.getOrCreateTag().putString("geckoAnim", "rotate");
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
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for arrow damage!"), false);
                                }
                            }

                            ItemStack var451;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var451 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var451 = ItemStack.EMPTY;
                            }

                            Item var382 = var451.getItem();
                            if (var382 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var382;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var451 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var451 = ItemStack.EMPTY;
                                    }

                                    var451.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for arrow damage!"), false);
                                }
                            }

                            ItemStack var449;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var449 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var449 = ItemStack.EMPTY;
                            }

                            Item var381 = var449.getItem();
                            if (var381 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var381;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var449 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var449 = ItemStack.EMPTY;
                                    }

                                    var449.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for arrow damage!"), false);
                                }
                            }

                            ItemStack var447;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var447 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var447 = ItemStack.EMPTY;
                            }

                            Item var380 = var447.getItem();
                            if (var380 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var380;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var447 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var447 = ItemStack.EMPTY;
                                    }

                                    var447.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for arrow damage!"), false);
                                }
                            }

                            ItemStack var445;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var445 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var445 = ItemStack.EMPTY;
                            }

                            Item var379 = var445.getItem();
                            if (var379 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var379;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var445 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var445 = ItemStack.EMPTY;
                                    }

                                    var445.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for arrow damage!"), false);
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

                            ItemStack var443;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var443 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var443 = ItemStack.EMPTY;
                            }

                            Item var378 = var443.getItem();
                            if (var378 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var378;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var443 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var443 = ItemStack.EMPTY;
                                    }

                                    var443.getOrCreateTag().putString("geckoAnim", "rotate");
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
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for Intentional Game Design damage!"), false);
                                }
                            }

                            ItemStack var461;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var461 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var461 = ItemStack.EMPTY;
                            }

                            Item var388 = var461.getItem();
                            if (var388 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var388;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var461 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var461 = ItemStack.EMPTY;
                                    }

                                    var461.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for Intentional Game Design damage!"), false);
                                }
                            }

                            ItemStack var459;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var459 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var459 = ItemStack.EMPTY;
                            }

                            Item var387 = var459.getItem();
                            if (var387 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var387;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var459 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var459 = ItemStack.EMPTY;
                                    }

                                    var459.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for Intentional Game Design damage!"), false);
                                }
                            }

                            ItemStack var457;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var457 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var457 = ItemStack.EMPTY;
                            }

                            Item var386 = var457.getItem();
                            if (var386 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var386;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var457 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var457 = ItemStack.EMPTY;
                                    }

                                    var457.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for Intentional Game Design damage!"), false);
                                }
                            }

                            ItemStack var455;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var455 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var455 = ItemStack.EMPTY;
                            }

                            Item var385 = var455.getItem();
                            if (var385 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var385;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var455 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var455 = ItemStack.EMPTY;
                                    }

                                    var455.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for Intentional Game Design damage!"), false);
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

                            ItemStack var453;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var453 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var453 = ItemStack.EMPTY;
                            }

                            Item var384 = var453.getItem();
                            if (var384 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var384;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var453 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var453 = ItemStack.EMPTY;
                                    }

                                    var453.getOrCreateTag().putString("geckoAnim", "rotate");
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
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for cactus damage!"), false);
                                }
                            }

                            ItemStack var471;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var471 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var471 = ItemStack.EMPTY;
                            }

                            Item var394 = var471.getItem();
                            if (var394 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var394;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var471 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var471 = ItemStack.EMPTY;
                                    }

                                    var471.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for cactus damage!"), false);
                                }
                            }

                            ItemStack var469;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var469 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var469 = ItemStack.EMPTY;
                            }

                            Item var393 = var469.getItem();
                            if (var393 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var393;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var469 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var469 = ItemStack.EMPTY;
                                    }

                                    var469.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for cactus damage!"), false);
                                }
                            }

                            ItemStack var467;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var467 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var467 = ItemStack.EMPTY;
                            }

                            Item var392 = var467.getItem();
                            if (var392 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var392;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var467 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var467 = ItemStack.EMPTY;
                                    }

                                    var467.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for cactus damage!"), false);
                                }
                            }

                            ItemStack var465;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var465 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var465 = ItemStack.EMPTY;
                            }

                            Item var391 = var465.getItem();
                            if (var391 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var391;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var465 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var465 = ItemStack.EMPTY;
                                    }

                                    var465.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for cactus damage!"), false);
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

                            ItemStack var463;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var463 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var463 = ItemStack.EMPTY;
                            }

                            Item var390 = var463.getItem();
                            if (var390 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var390;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var463 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var463 = ItemStack.EMPTY;
                                    }

                                    var463.getOrCreateTag().putString("geckoAnim", "rotate");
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
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for crush damage!"), false);
                                }
                            }

                            ItemStack var481;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var481 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var481 = ItemStack.EMPTY;
                            }

                            Item var400 = var481.getItem();
                            if (var400 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var400;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var481 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var481 = ItemStack.EMPTY;
                                    }

                                    var481.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained for crush damage!"), false);
                                }
                            }

                            ItemStack var479;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var479 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var479 = ItemStack.EMPTY;
                            }

                            Item var399 = var479.getItem();
                            if (var399 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var399;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var479 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var479 = ItemStack.EMPTY;
                                    }

                                    var479.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 3 gained for crush damage!"), false);
                                }
                            }

                            ItemStack var477;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var477 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var477 = ItemStack.EMPTY;
                            }

                            Item var398 = var477.getItem();
                            if (var398 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var398;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var477 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var477 = ItemStack.EMPTY;
                                    }

                                    var477.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 4 gained for crush damage!"), false);
                                }
                            }

                            ItemStack var475;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var475 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var475 = ItemStack.EMPTY;
                            }

                            Item var397 = var475.getItem();
                            if (var397 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var397;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var475 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var475 = ItemStack.EMPTY;
                                    }

                                    var475.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt < (double)120000.0F) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1, Math.min(3, world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) - 1), false, false));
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

                        double _setval = (double)Math.round(1.08 * entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt > (double)120000.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Full adaptation gained for crush damage!"), false);
                                }
                            }

                            ItemStack var473;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var473 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var473 = ItemStack.EMPTY;
                            }

                            Item var396 = var473.getItem();
                            if (var396 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var396;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var473 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var473 = ItemStack.EMPTY;
                                    }

                                    var473.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for dragon-breath damage!"), false);
                                }
                            }

                            ItemStack var491;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var491 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var491 = ItemStack.EMPTY;
                            }

                            Item var406 = var491.getItem();
                            if (var406 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var406;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var491 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var491 = ItemStack.EMPTY;
                                    }

                                    var491.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var489;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var489 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var489 = ItemStack.EMPTY;
                            }

                            Item var405 = var489.getItem();
                            if (var405 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var405;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var489 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var489 = ItemStack.EMPTY;
                                    }

                                    var489.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var487;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var487 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var487 = ItemStack.EMPTY;
                            }

                            Item var404 = var487.getItem();
                            if (var404 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var404;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var487 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var487 = ItemStack.EMPTY;
                                    }

                                    var487.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var485;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var485 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var485 = ItemStack.EMPTY;
                            }

                            Item var403 = var485.getItem();
                            if (var403 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var403;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var485 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var485 = ItemStack.EMPTY;
                                    }

                                    var485.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var483;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var483 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var483 = ItemStack.EMPTY;
                            }

                            Item var402 = var483.getItem();
                            if (var402 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var402;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var483 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var483 = ItemStack.EMPTY;
                                    }

                                    var483.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var501;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var501 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var501 = ItemStack.EMPTY;
                            }

                            Item var412 = var501.getItem();
                            if (var412 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var412;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var501 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var501 = ItemStack.EMPTY;
                                    }

                                    var501.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var499;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var499 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var499 = ItemStack.EMPTY;
                            }

                            Item var411 = var499.getItem();
                            if (var411 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var411;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var499 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var499 = ItemStack.EMPTY;
                                    }

                                    var499.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var497;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var497 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var497 = ItemStack.EMPTY;
                            }

                            Item var410 = var497.getItem();
                            if (var410 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var410;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var497 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var497 = ItemStack.EMPTY;
                                    }

                                    var497.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var495;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var495 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var495 = ItemStack.EMPTY;
                            }

                            Item var409 = var495.getItem();
                            if (var409 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var409;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var495 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var495 = ItemStack.EMPTY;
                                    }

                                    var495.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var493;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var493 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var493 = ItemStack.EMPTY;
                            }

                            Item var408 = var493.getItem();
                            if (var408 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var408;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var493 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var493 = ItemStack.EMPTY;
                                    }

                                    var493.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for dehydration damage!"), false);
                                }
                            }

                            ItemStack var511;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var511 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var511 = ItemStack.EMPTY;
                            }

                            Item var418 = var511.getItem();
                            if (var418 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var418;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var511 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var511 = ItemStack.EMPTY;
                                    }

                                    var511.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var509;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var509 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var509 = ItemStack.EMPTY;
                            }

                            Item var417 = var509.getItem();
                            if (var417 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var417;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var509 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var509 = ItemStack.EMPTY;
                                    }

                                    var509.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var507;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var507 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var507 = ItemStack.EMPTY;
                            }

                            Item var416 = var507.getItem();
                            if (var416 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var416;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var507 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var507 = ItemStack.EMPTY;
                                    }

                                    var507.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var505;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var505 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var505 = ItemStack.EMPTY;
                            }

                            Item var415 = var505.getItem();
                            if (var415 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var415;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var505 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var505 = ItemStack.EMPTY;
                                    }

                                    var505.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var503;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var503 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var503 = ItemStack.EMPTY;
                            }

                            Item var414 = var503.getItem();
                            if (var414 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var414;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var503 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var503 = ItemStack.EMPTY;
                                    }

                                    var503.getOrCreateTag().putString("geckoAnim", "rotate");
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
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained for explosion damage!"), false);
                                }
                            }

                            ItemStack var513;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var513 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var513 = ItemStack.EMPTY;
                            }

                            Item var419 = var513.getItem();
                            if (var419 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var419;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var513 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var513 = ItemStack.EMPTY;
                                    }

                                    var513.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var515;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var515 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var515 = ItemStack.EMPTY;
                            }

                            Item var420 = var515.getItem();
                            if (var420 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var420;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var515 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var515 = ItemStack.EMPTY;
                                    }

                                    var515.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var517;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var517 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var517 = ItemStack.EMPTY;
                            }

                            Item var421 = var517.getItem();
                            if (var421 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var421;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var517 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var517 = ItemStack.EMPTY;
                                    }

                                    var517.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var519;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var519 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var519 = ItemStack.EMPTY;
                            }

                            Item var422 = var519.getItem();
                            if (var422 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var422;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var519 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var519 = ItemStack.EMPTY;
                                    }

                                    var519.getOrCreateTag().putString("geckoAnim", "rotate");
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

                            ItemStack var521;
                            if (entity instanceof LivingEntity _entGetArmor) {
                                var521 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var521 = ItemStack.EMPTY;
                            }

                            Item var424 = var521.getItem();
                            if (var424 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var424;
                                if (armor instanceof GeoItem) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)entity;
                                        var521 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var521 = ItemStack.EMPTY;
                                    }

                                    var521.getOrCreateTag().putString("geckoAnim", "rotate");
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
