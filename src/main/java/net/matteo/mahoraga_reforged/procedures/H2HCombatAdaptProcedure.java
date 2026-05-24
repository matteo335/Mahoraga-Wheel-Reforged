package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.MahoragaReforged;
import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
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
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;

@EventBusSubscriber
public class H2HCombatAdaptProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            execute(event.getEntity().level(), event.getEntity(), event.getSource().getEntity(), event.getAmount());
        }

    }

    private static void execute(LevelAccessor world, Entity entity, Entity sourceentity, double amount) {
        if (entity != null && sourceentity != null) {
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (entity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem()) {
                if (entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).accumulatedDamageAdapt >= (double)60.0F) {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.accumulatedDamageAdapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof LivingEntity _entity) {
                        if (!_entity.level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 46, 4, false, true));
                        }
                    }

                    ItemStack var124;
                    if (entity instanceof LivingEntity _entGetArmor) {
                        var124 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var124 = ItemStack.EMPTY;
                    }

                    Item var12 = var124.getItem();
                    if (var12 instanceof WheelItem) {
                        if (entity instanceof LivingEntity _entGetArmor) {
                            var124 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var124 = ItemStack.EMPTY;
                        }

                        var124.getOrCreateTag().putString("geckoAnim", "rotate");
                    }

                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                        } else {
                            _level.playLocalSound(entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                        }
                    }
                } else {
                    label676: {
                        if (entity instanceof LivingEntity) {
                            LivingEntity _livEnt9 = (LivingEntity)entity;
                            if (_livEnt9.isBlocking()) {
                                break label676;
                            }
                        }

                        if (amount > 0.0F) {
                            double _setval = amount + entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).accumulatedDamageAdapt;
                            entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                capability.accumulatedDamageAdapt = _setval;
                                capability.syncPlayerVariables(entity);
                            });
                        }
                    }
                }

                if (new Object() {
                    public boolean checkGamemode(Entity _ent) {
                        if (_ent instanceof ServerPlayer _serverPlayer) {
                            return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                        } else if (_ent.level().isClientSide() && _ent instanceof Player _player) {
                            return Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.CREATIVE;
                        } else {
                            return false;
                        }
                    }
                }.checkGamemode(sourceentity)) {
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Indirect Adaptation Initiated: Extrapolating deific natures from assault..."), false);
                        }
                    }

                    MahoragaReforged.queueServerWork(100, () -> entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL)), -0.01F));
                }
            } else {
                var10000 = ItemRegistry.WHEEL_HELMET.get();
                if (sourceentity instanceof LivingEntity) {
                    LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                    var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                } else {
                    var10001 = ItemStack.EMPTY;
                }

                if (var10000 == var10001.getItem()) {
                    if (new Object() {
                        public boolean checkGamemode(Entity _ent) {
                            if (_ent instanceof ServerPlayer _serverPlayer) {
                                return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                            } else if (_ent.level().isClientSide() && _ent instanceof Player _player) {
                                return Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.CREATIVE;
                            } else {
                                return false;
                            }
                        }
                    }.checkGamemode(entity)) {
                        if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).generickilladapt >= (double)120000.0F) {
                            if (entity instanceof ServerPlayer) {
                                ServerPlayer _player = (ServerPlayer)entity;
                                _player.setGameMode(GameType.SURVIVAL);
                            }
                        } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).generickilladapt < 1.0F) {
                            if (entity instanceof Player) {
                                Player _player = (Player)entity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Indirect Adaptation Initiated: Extrapolating deific natures from sample taken..."), false);
                                }
                            }

                            MahoragaReforged.queueServerWork(250, () -> entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL)), -0.01F));
                        }
                    }

                    if (world.getLevelData().getGameRules().getBoolean(CustomGameRulesRegister.CAN_ADAPT_UNARMED_DAMAGE)) {
                        ItemStack var127;
                        if (sourceentity instanceof LivingEntity) {
                            LivingEntity _livEnt = (LivingEntity)sourceentity;
                            var127 = _livEnt.getOffhandItem();
                        } else {
                            var127 = ItemStack.EMPTY;
                        }

                        if (!(var127.getItem() instanceof ShieldItem)) {
                            Item var128 = Blocks.AIR.asItem();
                            if (sourceentity instanceof LivingEntity) {
                                LivingEntity _livEnt = (LivingEntity)sourceentity;
                                var10001 = _livEnt.getOffhandItem();
                            } else {
                                var10001 = ItemStack.EMPTY;
                            }

                            if (var128 != var10001.getItem()) {
                                return;
                            }
                        }

                        if (sourceentity instanceof LivingEntity) {
                            LivingEntity _livEnt = (LivingEntity)sourceentity;
                            var127 = _livEnt.getMainHandItem();
                        } else {
                            var127 = ItemStack.EMPTY;
                        }

                        if (!(var127.getItem() instanceof BowItem)) {
                            if (sourceentity instanceof LivingEntity) {
                                LivingEntity _livEnt = (LivingEntity)sourceentity;
                                var127 = _livEnt.getMainHandItem();
                            } else {
                                var127 = ItemStack.EMPTY;
                            }

                            if (!(var127.getItem() instanceof PickaxeItem)) {
                                if (sourceentity instanceof LivingEntity) {
                                    LivingEntity _livEnt = (LivingEntity)sourceentity;
                                    var127 = _livEnt.getMainHandItem();
                                } else {
                                    var127 = ItemStack.EMPTY;
                                }

                                if (!(var127.getItem() instanceof HoeItem)) {
                                    if (sourceentity instanceof LivingEntity) {
                                        LivingEntity _livEnt = (LivingEntity)sourceentity;
                                        var127 = _livEnt.getMainHandItem();
                                    } else {
                                        var127 = ItemStack.EMPTY;
                                    }

                                    if (!(var127.getItem() instanceof AxeItem)) {
                                        if (sourceentity instanceof LivingEntity) {
                                            LivingEntity _livEnt = (LivingEntity)sourceentity;
                                            var127 = _livEnt.getMainHandItem();
                                        } else {
                                            var127 = ItemStack.EMPTY;
                                        }

                                        if (!(var127.getItem() instanceof SwordItem)) {
                                            String var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).assaultadaptedlist;
                                            String var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                            if (!var134.contains("_|_" + var173 + "_|_")) {
                                                double var174;
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _livEnt = (LivingEntity)entity;
                                                    var174 = (double)_livEnt.getMaxHealth();
                                                } else {
                                                    var174 = (double)-1.0F;
                                                }

                                                var174 = Math.max(var174, 0.001);
                                                float var10002;
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _livEnt = (LivingEntity)entity;
                                                    var10002 = _livEnt.getHealth();
                                                } else {
                                                    var10002 = -1.0F;
                                                }

                                                var174 -= (double)var10002;
                                                double var201;
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _livEnt = (LivingEntity)entity;
                                                    var201 = (double)_livEnt.getMaxHealth();
                                                } else {
                                                    var201 = (double)-1.0F;
                                                }

                                                if (Math.ceil((double)8.0F * (var174 / Math.max(var201, 0.001))) >= (double)Mth.nextInt(RandomSource.create(), 1, 10)) {
                                                    var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).assaultadaptedlist;
                                                    String _setval = var134 + "_|_" + ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString() + "_|_";
                                                    sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                        capability.assaultadaptedlist = _setval;
                                                        capability.syncPlayerVariables(sourceentity);
                                                    });
                                                    if (sourceentity instanceof Player) {
                                                        Player _player = (Player)sourceentity;
                                                        if (!_player.level().isClientSide()) {
                                                            _player.displayClientMessage(Component.literal("Your unarmed attacks have adapted to the general properties of a \"" + entity.getDisplayName().getString() + "\""), false);
                                                        }
                                                    }

                                                    if (world instanceof Level) {
                                                        Level _level = (Level)world;
                                                        if (!_level.isClientSide()) {
                                                            _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                                        } else {
                                                            _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                                        }
                                                    }

                                                    ItemStack var136;
                                                    if (sourceentity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                        var136 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var136 = ItemStack.EMPTY;
                                                    }

                                                    Item var21 = var136.getItem();
                                                    if (var21 instanceof WheelItem) {
                                                        WheelItem armor = (WheelItem)var21;
                                                        if (armor instanceof GeoItem) {
                                                            if (sourceentity instanceof LivingEntity) {
                                                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                                var136 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                            } else {
                                                                var136 = ItemStack.EMPTY;
                                                            }

                                                            var136.getOrCreateTag().putString("geckoAnim", "rotate");
                                                        }
                                                    }
                                                }
                                            } else {
                                                var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).AdvancedAssaultAdaptlist;
                                                var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                if (!var134.contains("_|_" + var173 + "_|_")) {
                                                    double var178;
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _livEnt = (LivingEntity)entity;
                                                        var178 = (double)_livEnt.getMaxHealth();
                                                    } else {
                                                        var178 = (double)-1.0F;
                                                    }

                                                    var178 = Math.max(var178, 0.001);
                                                    float var202;
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _livEnt = (LivingEntity)entity;
                                                        var202 = _livEnt.getHealth();
                                                    } else {
                                                        var202 = -1.0F;
                                                    }

                                                    var178 -= (double)var202;
                                                    double var203;
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _livEnt = (LivingEntity)entity;
                                                        var203 = (double)_livEnt.getMaxHealth();
                                                    } else {
                                                        var203 = (double)-1.0F;
                                                    }

                                                    if (Math.ceil((double)10.0F * (var178 / Math.max(var203, 0.001))) >= (double)Mth.nextInt(RandomSource.create(), 1, 80)) {
                                                        var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).AdvancedAssaultAdaptlist;
                                                        String _setval = var134 + "_|_" + ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString() + "_|_";
                                                        sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                            capability.AdvancedAssaultAdaptlist = _setval;
                                                            capability.syncPlayerVariables(sourceentity);
                                                        });
                                                        if (sourceentity instanceof Player) {
                                                            Player _player = (Player)sourceentity;
                                                            if (!_player.level().isClientSide()) {
                                                                _player.displayClientMessage(Component.literal("Your unarmed attacks have adapted to ALL properties of a \"" + entity.getDisplayName().getString() + "\" and can adjust to their health..."), false);
                                                            }
                                                        }

                                                        if (world instanceof Level) {
                                                            Level _level = (Level)world;
                                                            if (!_level.isClientSide()) {
                                                                _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                                            } else {
                                                                _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                                            }
                                                        }

                                                        ItemStack var140;
                                                        if (sourceentity instanceof LivingEntity) {
                                                            LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                            var140 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                        } else {
                                                            var140 = ItemStack.EMPTY;
                                                        }

                                                        Item var123 = var140.getItem();
                                                        if (var123 instanceof WheelItem) {
                                                            WheelItem armor = (WheelItem)var123;
                                                            if (armor instanceof GeoItem) {
                                                                if (sourceentity instanceof LivingEntity) {
                                                                    LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                                    var140 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                                } else {
                                                                    var140 = ItemStack.EMPTY;
                                                                }

                                                                var140.getOrCreateTag().putString("geckoAnim", "rotate");
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt < 1.0F) {
                                                double _setval = 1.0F;
                                                sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                    capability.handassaultadapt = _setval;
                                                    capability.syncPlayerVariables(sourceentity);
                                                });
                                                if (sourceentity instanceof Player) {
                                                    Player _player = (Player)sourceentity;
                                                    if (!_player.level().isClientSide()) {
                                                        _player.displayClientMessage(Component.literal("Your unarmed attacks have begun to adapt their nature with every hit. Mob specific adaptations will be necessary for further effectiveness..."), false);
                                                    }
                                                }
                                            } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt < (double)15.0F) {
                                                double _setval = (double)Mth.nextInt(RandomSource.create(), 1, 2) + ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt;
                                                sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                    capability.handassaultadapt = _setval;
                                                    capability.syncPlayerVariables(sourceentity);
                                                });
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt >= (double)15.0F) {
                                                    if (sourceentity instanceof Player) {
                                                        Player _player = (Player)sourceentity;
                                                        if (!_player.level().isClientSide()) {
                                                            _player.displayClientMessage(Component.literal("Unarmed hits have slightly adapted to be more powerful against adapted opponents..."), false);
                                                        }
                                                    }

                                                    if (world instanceof Level) {
                                                        Level _level = (Level)world;
                                                        if (!_level.isClientSide()) {
                                                            _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                                        } else {
                                                            _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                                        }
                                                    }

                                                    ItemStack var142;
                                                    if (sourceentity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                        var142 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var142 = ItemStack.EMPTY;
                                                    }

                                                    Item _livEnt = var142.getItem();
                                                    if (_livEnt instanceof WheelItem) {
                                                        WheelItem armor = (WheelItem)_livEnt;
                                                        if (armor instanceof GeoItem) {
                                                            if (sourceentity instanceof LivingEntity) {
                                                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                                var142 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                            } else {
                                                                var142 = ItemStack.EMPTY;
                                                            }

                                                            var142.getOrCreateTag().putString("geckoAnim", "rotate");
                                                        }
                                                    }
                                                }
                                            } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt < (double)100.0F) {
                                                var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).assaultadaptedlist;
                                                var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                if (var134.contains("_|_" + var173 + "_|_") && ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).toggleAdaptUnarmed) {
                                                    entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.PLAYER_ATTACK)), 3.0F);
                                                }

                                                double _setval = (double)Mth.nextInt(RandomSource.create(), 1, 2) + ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt;
                                                sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                    capability.handassaultadapt = _setval;
                                                    capability.syncPlayerVariables(sourceentity);
                                                });
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt >= (double)100.0F) {
                                                    if (sourceentity instanceof Player) {
                                                        Player _player = (Player)sourceentity;
                                                        if (!_player.level().isClientSide()) {
                                                            _player.displayClientMessage(Component.literal("Unarmed hits have gained Adaptation II and are more powerful against adapted opponents..."), false);
                                                        }
                                                    }

                                                    if (world instanceof Level) {
                                                        Level _level = (Level)world;
                                                        if (!_level.isClientSide()) {
                                                            _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                                        } else {
                                                            _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                                        }
                                                    }

                                                    ItemStack var145;
                                                    if (sourceentity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                        var145 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var145 = ItemStack.EMPTY;
                                                    }

                                                    Item var111 = var145.getItem();
                                                    if (var111 instanceof WheelItem) {
                                                        WheelItem armor = (WheelItem)var111;
                                                        if (armor instanceof GeoItem) {
                                                            if (sourceentity instanceof LivingEntity) {
                                                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                                var145 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                            } else {
                                                                var145 = ItemStack.EMPTY;
                                                            }

                                                            var145.getOrCreateTag().putString("geckoAnim", "rotate");
                                                        }
                                                    }
                                                }
                                            } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt < (double)300.0F) {
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).toggleAdaptUnarmed) {
                                                    var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).assaultadaptedlist;
                                                    var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                    if (var134.contains("_|_" + var173 + "_|_")) {
                                                        entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.PLAYER_ATTACK)), 5.0F);
                                                    }
                                                }

                                                double _setval = (double)Mth.nextInt(RandomSource.create(), 1, 2) + ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt;
                                                sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                    capability.handassaultadapt = _setval;
                                                    capability.syncPlayerVariables(sourceentity);
                                                });
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt >= (double)300.0F) {
                                                    if (sourceentity instanceof Player) {
                                                        Player _player = (Player)sourceentity;
                                                        if (!_player.level().isClientSide()) {
                                                            _player.displayClientMessage(Component.literal("Unarmed hits have gained Adaptation III and are even more powerful against adapted opponents..."), false);
                                                        }
                                                    }

                                                    if (world instanceof Level) {
                                                        Level _level = (Level)world;
                                                        if (!_level.isClientSide()) {
                                                            _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                                        } else {
                                                            _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                                        }
                                                    }

                                                    ItemStack var148;
                                                    if (sourceentity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                        var148 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var148 = ItemStack.EMPTY;
                                                    }

                                                    Item var112 = var148.getItem();
                                                    if (var112 instanceof WheelItem) {
                                                        WheelItem armor = (WheelItem)var112;
                                                        if (armor instanceof GeoItem) {
                                                            if (sourceentity instanceof LivingEntity) {
                                                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                                var148 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                            } else {
                                                                var148 = ItemStack.EMPTY;
                                                            }

                                                            var148.getOrCreateTag().putString("geckoAnim", "rotate");
                                                        }
                                                    }
                                                }
                                            } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt < (double)600.0F) {
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).toggleAdaptUnarmed) {
                                                    var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).assaultadaptedlist;
                                                    var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                    if (var134.contains("_|_" + var173 + "_|_")) {
                                                        entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.MAGIC)), 6.0F);
                                                    }
                                                }

                                                double _setval = (double)Mth.nextInt(RandomSource.create(), 1, 2) + ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt;
                                                sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                    capability.handassaultadapt = _setval;
                                                    capability.syncPlayerVariables(sourceentity);
                                                });
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt >= (double)600.0F) {
                                                    if (sourceentity instanceof Player) {
                                                        Player _player = (Player)sourceentity;
                                                        if (!_player.level().isClientSide()) {
                                                            _player.displayClientMessage(Component.literal("Unarmed hits have gained Adaptation IV and can adjust damage to match an opponent's current health if they are fully adapted!"), false);
                                                        }
                                                    }

                                                    if (world instanceof Level) {
                                                        Level _level = (Level)world;
                                                        if (!_level.isClientSide()) {
                                                            _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                                        } else {
                                                            _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                                        }
                                                    }

                                                    ItemStack var151;
                                                    if (sourceentity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                        var151 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var151 = ItemStack.EMPTY;
                                                    }

                                                    Item var113 = var151.getItem();
                                                    if (var113 instanceof WheelItem) {
                                                        WheelItem armor = (WheelItem)var113;
                                                        if (armor instanceof GeoItem) {
                                                            if (sourceentity instanceof LivingEntity) {
                                                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                                var151 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                            } else {
                                                                var151 = ItemStack.EMPTY;
                                                            }

                                                            var151.getOrCreateTag().putString("geckoAnim", "rotate");
                                                        }
                                                    }
                                                }
                                            } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt < (double)1000.0F) {
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).toggleAdaptUnarmed) {
                                                    var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).AdvancedAssaultAdaptlist;
                                                    var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                    if (var134.contains("_|_" + var173 + "_|_")) {
                                                        DamageSource var185 = new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.MAGIC));
                                                        float var10003;
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _livEnt = (LivingEntity)entity;
                                                            var10003 = _livEnt.getHealth();
                                                        } else {
                                                            var10003 = -1.0F;
                                                        }

                                                        entity.hurt(var185, (float)Math.floor((double)7.0F + (double)var10003 * 0.1));
                                                    } else {
                                                        var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).assaultadaptedlist;
                                                        var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                        if (var134.contains("_|_" + var173 + "_|_")) {
                                                            entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.MAGIC)), 7.0F);
                                                        }
                                                    }
                                                }

                                                double _setval = (double)Mth.nextInt(RandomSource.create(), 1, 2) + ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt;
                                                sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                    capability.handassaultadapt = _setval;
                                                    capability.syncPlayerVariables(sourceentity);
                                                });
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt >= (double)1000.0F) {
                                                    if (sourceentity instanceof Player) {
                                                        Player _player = (Player)sourceentity;
                                                        if (!_player.level().isClientSide()) {
                                                            _player.displayClientMessage(Component.literal("Unarmed hits have gained Adaptation V and deals even more damage..."), false);
                                                        }
                                                    }

                                                    if (world instanceof Level) {
                                                        Level _level = (Level)world;
                                                        if (!_level.isClientSide()) {
                                                            _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                                        } else {
                                                            _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                                        }
                                                    }

                                                    ItemStack var155;
                                                    if (sourceentity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                        var155 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var155 = ItemStack.EMPTY;
                                                    }

                                                    Item var114 = var155.getItem();
                                                    if (var114 instanceof WheelItem) {
                                                        WheelItem armor = (WheelItem)var114;
                                                        if (armor instanceof GeoItem) {
                                                            if (sourceentity instanceof LivingEntity) {
                                                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                                var155 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                            } else {
                                                                var155 = ItemStack.EMPTY;
                                                            }

                                                            var155.getOrCreateTag().putString("geckoAnim", "rotate");
                                                        }
                                                    }
                                                }
                                            } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt < (double)1500.0F) {
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).toggleAdaptUnarmed) {
                                                    var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).AdvancedAssaultAdaptlist;
                                                    var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                    if (var134.contains("_|_" + var173 + "_|_")) {
                                                        DamageSource var188 = new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.MAGIC));
                                                        float var207;
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _livEnt = (LivingEntity)entity;
                                                            var207 = _livEnt.getHealth();
                                                        } else {
                                                            var207 = -1.0F;
                                                        }

                                                        entity.hurt(var188, (float)Math.floor((double)10.0F + (double)var207 * 0.1));
                                                    } else {
                                                        var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).assaultadaptedlist;
                                                        var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                        if (var134.contains("_|_" + var173 + "_|_")) {
                                                            entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.MAGIC)), 10.0F);
                                                        }
                                                    }
                                                }

                                                double _setval = (double)Mth.nextInt(RandomSource.create(), 1, 2) + ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt;
                                                sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                    capability.handassaultadapt = _setval;
                                                    capability.syncPlayerVariables(sourceentity);
                                                });
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt >= (double)1500.0F) {
                                                    if (sourceentity instanceof Player) {
                                                        Player _player = (Player)sourceentity;
                                                        if (!_player.level().isClientSide()) {
                                                            _player.displayClientMessage(Component.literal("Unarmed hits have gained Adaptation VI and can now adapt to both current and maximum health..."), false);
                                                        }
                                                    }

                                                    if (world instanceof Level) {
                                                        Level _level = (Level)world;
                                                        if (!_level.isClientSide()) {
                                                            _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                                        } else {
                                                            _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                                        }
                                                    }

                                                    ItemStack var159;
                                                    if (sourceentity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                        var159 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var159 = ItemStack.EMPTY;
                                                    }

                                                    Item var115 = var159.getItem();
                                                    if (var115 instanceof WheelItem) {
                                                        WheelItem armor = (WheelItem)var115;
                                                        if (armor instanceof GeoItem) {
                                                            if (sourceentity instanceof LivingEntity) {
                                                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                                var159 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                            } else {
                                                                var159 = ItemStack.EMPTY;
                                                            }

                                                            var159.getOrCreateTag().putString("geckoAnim", "rotate");
                                                        }
                                                    }
                                                }
                                            } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt < (double)2100.0F) {
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).toggleAdaptUnarmed) {
                                                    var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).AdvancedAssaultAdaptlist;
                                                    var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                    if (var134.contains("_|_" + var173 + "_|_")) {
                                                        DamageSource var191 = new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.MAGIC));
                                                        float var208;
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _livEnt = (LivingEntity)entity;
                                                            var208 = _livEnt.getMaxHealth();
                                                        } else {
                                                            var208 = -1.0F;
                                                        }

                                                        double var204 = (double)11.0F + (double)var208 * 0.05;
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _livEnt = (LivingEntity)entity;
                                                            var208 = _livEnt.getHealth();
                                                        } else {
                                                            var208 = -1.0F;
                                                        }

                                                        entity.hurt(var191, (float)Math.floor(var204 + (double)var208 * 0.1));
                                                    } else {
                                                        var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).assaultadaptedlist;
                                                        var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                        if (var134.contains("_|_" + var173 + "_|_")) {
                                                            entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.MAGIC)), 11.0F);
                                                        }
                                                    }
                                                }

                                                double _setval = (double)Mth.nextInt(RandomSource.create(), 1, 2) + ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt;
                                                sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                    capability.handassaultadapt = _setval;
                                                    capability.syncPlayerVariables(sourceentity);
                                                });
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt >= (double)2100.0F) {
                                                    if (sourceentity instanceof Player) {
                                                        Player _player = (Player)sourceentity;
                                                        if (!_player.level().isClientSide()) {
                                                            _player.displayClientMessage(Component.literal("Unarmed hits have gained Adaptation VII, surely the final stage of adaptation, and can now pierce most forms of armour!"), false);
                                                        }
                                                    }

                                                    if (world instanceof Level) {
                                                        Level _level = (Level)world;
                                                        if (!_level.isClientSide()) {
                                                            _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                                        } else {
                                                            _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                                        }
                                                    }

                                                    ItemStack var163;
                                                    if (sourceentity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                        var163 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var163 = ItemStack.EMPTY;
                                                    }

                                                    Item var116 = var163.getItem();
                                                    if (var116 instanceof WheelItem) {
                                                        WheelItem armor = (WheelItem)var116;
                                                        if (armor instanceof GeoItem) {
                                                            if (sourceentity instanceof LivingEntity) {
                                                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                                var163 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                            } else {
                                                                var163 = ItemStack.EMPTY;
                                                            }

                                                            var163.getOrCreateTag().putString("geckoAnim", "rotate");
                                                        }
                                                    }
                                                }
                                            } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt < (double)2988.0F) {
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).toggleAdaptUnarmed) {
                                                    var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).AdvancedAssaultAdaptlist;
                                                    var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                    if (var134.contains("_|_" + var173 + "_|_")) {
                                                        DamageSource var194 = new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL));
                                                        float var210;
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _livEnt = (LivingEntity)entity;
                                                            var210 = _livEnt.getMaxHealth();
                                                        } else {
                                                            var210 = -1.0F;
                                                        }

                                                        double var205 = (double)12.0F + (double)var210 * 0.1;
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _livEnt = (LivingEntity)entity;
                                                            var210 = _livEnt.getHealth();
                                                        } else {
                                                            var210 = -1.0F;
                                                        }

                                                        entity.hurt(var194, (float)Math.floor(var205 + (double)var210 * 0.1));
                                                    } else {
                                                        var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).assaultadaptedlist;
                                                        var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                        if (var134.contains("_|_" + var173 + "_|_")) {
                                                            entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL)), 12.0F);
                                                        }
                                                    }
                                                }

                                                double _setval = (double)Mth.nextInt(RandomSource.create(), 1, 2) + ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt;
                                                sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                    capability.handassaultadapt = _setval;
                                                    capability.syncPlayerVariables(sourceentity);
                                                });
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt >= (double)2988.0F) {
                                                    if (sourceentity instanceof Player) {
                                                        Player _player = (Player)sourceentity;
                                                        if (!_player.level().isClientSide()) {
                                                            _player.displayClientMessage(Component.literal("Behold! The true final offensive adaptation of the 8-Handled Wheel: Unarmed Adaptation VIII: The ability to directly reduce any strikeable entity's health in a manner no longer describable as damage, but rather as directly affecting reality itself!!!"), false);
                                                        }
                                                    }

                                                    if (world instanceof Level) {
                                                        Level _level = (Level)world;
                                                        if (!_level.isClientSide()) {
                                                            _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ui.toast.challenge_complete")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                                        } else {
                                                            _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ui.toast.challenge_complete")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                                        }
                                                    }

                                                    if (world instanceof Level) {
                                                        Level _level = (Level)world;
                                                        if (!_level.isClientSide()) {
                                                            _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                                        } else {
                                                            _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                                        }
                                                    }

                                                    ItemStack var167;
                                                    if (sourceentity instanceof LivingEntity) {
                                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                        var167 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                    } else {
                                                        var167 = ItemStack.EMPTY;
                                                    }

                                                    Item var117 = var167.getItem();
                                                    if (var117 instanceof WheelItem) {
                                                        WheelItem armor = (WheelItem)var117;
                                                        if (armor instanceof GeoItem) {
                                                            if (sourceentity instanceof LivingEntity) {
                                                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                                var167 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                                            } else {
                                                                var167 = ItemStack.EMPTY;
                                                            }

                                                            var167.getOrCreateTag().putString("geckoAnim", "rotate");
                                                        }
                                                    }

                                                    if (entity instanceof ServerPlayer) {
                                                        ServerPlayer _player = (ServerPlayer)entity;
                                                        Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:heian_karate"));
                                                        AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                                        if (!_ap.isDone()) {
                                                            for(String criteria : _ap.getRemainingCriteria()) {
                                                                _player.getAdvancements().award(_adv, criteria);
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).handassaultadapt >= (double)2988.0F) {
                                                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).toggleAdaptUnarmed) {
                                                    var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).AdvancedAssaultAdaptlist;
                                                    var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                    if (var134.contains("_|_" + var173 + "_|_")) {
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _entity = (LivingEntity)entity;
                                                            float var197;
                                                            if (entity instanceof LivingEntity) {
                                                                LivingEntity _livEnt = (LivingEntity)entity;
                                                                var197 = _livEnt.getHealth();
                                                            } else {
                                                                var197 = -1.0F;
                                                            }

                                                            double var198 = (double)var197;
                                                            float var212;
                                                            if (entity instanceof LivingEntity) {
                                                                LivingEntity _livEnt = (LivingEntity)entity;
                                                                var212 = _livEnt.getMaxHealth();
                                                            } else {
                                                                var212 = -1.0F;
                                                            }

                                                            double var206 = (double)13.0F + (double)var212 * 0.15;
                                                            if (entity instanceof LivingEntity) {
                                                                LivingEntity _livEnt = (LivingEntity)entity;
                                                                var212 = _livEnt.getHealth();
                                                            } else {
                                                                var212 = -1.0F;
                                                            }

                                                            _entity.setHealth((float)(var198 - Math.floor(var206 + (double)var212 * 0.15)));
                                                        }
                                                    } else {
                                                        var134 = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).assaultadaptedlist;
                                                        var173 = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString();
                                                        if (var134.contains("_|_" + var173 + "_|_") && entity instanceof LivingEntity) {
                                                            LivingEntity _entity = (LivingEntity)entity;
                                                            float var200;
                                                            if (entity instanceof LivingEntity) {
                                                                LivingEntity _livEnt = (LivingEntity)entity;
                                                                var200 = _livEnt.getHealth();
                                                            } else {
                                                                var200 = -1.0F;
                                                            }

                                                            _entity.setHealth(var200 - 13.0F);
                                                        }
                                                    }
                                                }

                                                double _setval = (double)3000.0F;
                                                sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                                                    capability.handassaultadapt = _setval;
                                                    capability.syncPlayerVariables(sourceentity);
                                                });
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
