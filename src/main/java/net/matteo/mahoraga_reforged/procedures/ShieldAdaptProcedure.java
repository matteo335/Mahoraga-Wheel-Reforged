package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraftforge.event.entity.living.ShieldBlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event.Result;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.eventbus.api.Event;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

@EventBusSubscriber
public class ShieldAdaptProcedure {

    @SubscribeEvent
    public static void whenEntityBlocksWithShield(ShieldBlockEvent event) {
        if (event != null && event.getEntity() != null) {
            execute(event, event.getEntity().level(), event.getEntity(), event.getDamageSource().getEntity());
        }

    }

    private static void execute(Event event, LevelAccessor world, Entity entity, Entity sourceentity) {
        if (entity != null && sourceentity != null) {
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (sourceentity instanceof LivingEntity) {
                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem()) {
                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).shieldadaptSPEC < 1.0F) {
                    double _setval = 1.0F;
                    sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.shieldadaptSPEC = _setval;
                        capability.syncPlayerVariables(sourceentity);
                    });
                    if (sourceentity instanceof Player) {
                        Player _player = (Player)sourceentity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Atemporal adaptation initiated for shield-blocking!"), false);
                        }
                    }
                } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).shieldadaptSPEC < (double)20.0F) {
                    double _setval = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).shieldadaptSPEC + 1.0F;
                    sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.shieldadaptSPEC = _setval;
                        capability.syncPlayerVariables(sourceentity);
                    });
                    if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).shieldadaptSPEC >= (double)20.0F) {
                        if (sourceentity instanceof Player) {
                            Player _player = (Player)sourceentity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation 1 gained for shield-blocking!"), false);
                            }
                        }

                        ItemStack var50;
                        if (sourceentity instanceof LivingEntity) {
                            LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                            var50 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var50 = ItemStack.EMPTY;
                        }

                        Item var8 = var50.getItem();
                        if (var8 instanceof WheelItem) {
                            WheelItem armor = (WheelItem)var8;
                            if (armor instanceof GeoItem) {
                                if (sourceentity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                    var50 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var50 = ItemStack.EMPTY;
                                }

                                var50.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    }
                } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).shieldadaptSPEC < (double)70.0F) {
                    double _setval = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).shieldadaptSPEC + 1.0F;
                    sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.shieldadaptSPEC = _setval;
                        capability.syncPlayerVariables(sourceentity);
                    });
                    ItemStack var52;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        var52 = _livEnt.getMainHandItem();
                    } else {
                        var52 = ItemStack.EMPTY;
                    }

                    if (var52.getItem() instanceof ShieldItem && entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemCooldowns var53 = _player.getCooldowns();
                        if (entity instanceof LivingEntity _livEnt) {
                            var10001 = _livEnt.getMainHandItem();
                        } else {
                            var10001 = ItemStack.EMPTY;
                        }

                        var53.addCooldown(var10001.getItem(), 8);
                    }

                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        var52 = _livEnt.getOffhandItem();
                    } else {
                        var52 = ItemStack.EMPTY;
                    }

                    if (var52.getItem() instanceof ShieldItem && entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemCooldowns var55 = _player.getCooldowns();
                        if (entity instanceof LivingEntity _livEnt) {
                            var10001 = _livEnt.getOffhandItem();
                        } else {
                            var10001 = ItemStack.EMPTY;
                        }

                        var55.addCooldown(var10001.getItem(), 16);
                    }

                    if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).shieldadaptSPEC >= (double)70.0F) {
                        if (sourceentity instanceof Player) {
                            Player _player = (Player)sourceentity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation 2 gained for shield-blocking!"), false);
                            }
                        }

                        if (sourceentity instanceof LivingEntity) {
                            LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                            var52 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var52 = ItemStack.EMPTY;
                        }

                        Item var48 = var52.getItem();
                        if (var48 instanceof WheelItem) {
                            WheelItem armor = (WheelItem)var48;
                            if (armor instanceof GeoItem) {
                                if (sourceentity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                    var52 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var52 = ItemStack.EMPTY;
                                }

                                var52.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    }
                } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).shieldadaptSPEC < (double)200.0F) {
                    double _setval = ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).shieldadaptSPEC + 1.0F;
                    sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.shieldadaptSPEC = _setval;
                        capability.syncPlayerVariables(sourceentity);
                    });
                    ItemStack var58;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        var58 = _livEnt.getOffhandItem();
                    } else {
                        var58 = ItemStack.EMPTY;
                    }

                    if (var58.getItem() instanceof ShieldItem && entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemCooldowns var59 = _player.getCooldowns();
                        if (entity instanceof LivingEntity _livEnt) {
                            var10001 = _livEnt.getOffhandItem();
                        } else {
                            var10001 = ItemStack.EMPTY;
                        }

                        var59.addCooldown(var10001.getItem(), 60);
                    }

                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        var58 = _livEnt.getMainHandItem();
                    } else {
                        var58 = ItemStack.EMPTY;
                    }

                    if (var58.getItem() instanceof ShieldItem && entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemCooldowns var61 = _player.getCooldowns();
                        if (entity instanceof LivingEntity _livEnt) {
                            var10001 = _livEnt.getMainHandItem();
                        } else {
                            var10001 = ItemStack.EMPTY;
                        }

                        var61.addCooldown(var10001.getItem(), 30);
                    }

                    if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).shieldadaptSPEC >= (double)200.0F) {
                        if (sourceentity instanceof Player) {
                            Player _player = (Player)sourceentity;
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Full adaptation gained for shield-blocking!"), false);
                            }
                        }

                        if (sourceentity instanceof LivingEntity) {
                            LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                            var58 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                        } else {
                            var58 = ItemStack.EMPTY;
                        }

                        Item var49 = var58.getItem();
                        if (var49 instanceof WheelItem) {
                            WheelItem armor = (WheelItem)var49;
                            if (armor instanceof GeoItem) {
                                if (sourceentity instanceof LivingEntity) {
                                    LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                    var58 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                } else {
                                    var58 = ItemStack.EMPTY;
                                }

                                var58.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    }
                } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).shieldadaptSPEC >= (double)200.0F) {
                    ItemStack var64;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        var64 = _livEnt.getOffhandItem();
                    } else {
                        var64 = ItemStack.EMPTY;
                    }

                    if (var64.getItem() instanceof ShieldItem) {
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            ItemCooldowns var65 = _player.getCooldowns();
                            if (entity instanceof LivingEntity) {
                                LivingEntity _livEnt = (LivingEntity)entity;
                                var10001 = _livEnt.getOffhandItem();
                            } else {
                                var10001 = ItemStack.EMPTY;
                            }

                            var65.addCooldown(var10001.getItem(), 1200);
                        }

                        if (entity instanceof LivingEntity _livEnt) {
                            var64 = _livEnt.getOffhandItem();
                        } else {
                            var64 = ItemStack.EMPTY;
                        }

                        ItemStack _ist = var64;
                        if (_ist.hurt(100, RandomSource.create(), (ServerPlayer)null)) {
                            _ist.shrink(1);
                            _ist.setDamageValue(0);
                        }
                    }

                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        var64 = _livEnt.getMainHandItem();
                    } else {
                        var64 = ItemStack.EMPTY;
                    }

                    if (var64.getItem() instanceof ShieldItem) {
                        if (entity instanceof Player) {
                            Player _player = (Player)entity;
                            ItemCooldowns var68 = _player.getCooldowns();
                            if (entity instanceof LivingEntity) {
                                LivingEntity _livEnt = (LivingEntity)entity;
                                var10001 = _livEnt.getMainHandItem();
                            } else {
                                var10001 = ItemStack.EMPTY;
                            }

                            var68.addCooldown(var10001.getItem(), 600);
                        }

                        if (entity instanceof LivingEntity _livEnt) {
                            var64 = _livEnt.getMainHandItem();
                        } else {
                            var64 = ItemStack.EMPTY;
                        }

                        ItemStack _ist = var64;
                        if (_ist.hurt(50, RandomSource.create(), (ServerPlayer)null)) {
                            _ist.shrink(1);
                            _ist.setDamageValue(0);
                        }
                    }

                    if (event != null && event.isCancelable()) {
                        event.setCanceled(true);
                    } else if (event != null && event.hasResult()) {
                        event.setResult(Result.DENY);
                    }
                }
            }

        }
    }
}
