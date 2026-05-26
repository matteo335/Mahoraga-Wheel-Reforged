package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.network.Variables;

import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.items.IItemHandler;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

@EventBusSubscriber
public class FadedEffortProcedure {

    @SubscribeEvent
    public static void onEntityDeath(LivingDeathEvent event) {
        if (event != null && event.getEntity() != null) {
            execute(event.getEntity().level(), event.getEntity());
        }
    }

    private static void execute(LevelAccessor world, Entity entity) {
        if (entity != null) {
            label717: {
                if (world.getLevelData().getGameRules().getBoolean(CustomGameRulesRegister.KEEP_GOLDEN_WHEEL)) {
                    ItemStack var10000;
                    if (entity instanceof LivingEntity _entGetArmor) {
                        var10000 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                    } else {
                        var10000 = ItemStack.EMPTY;
                    }

                    if (var10000.getItem() == ItemRegistry.WHEEL_HELMET.get()) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.potionOFFENCEadapt = 8888.0F;
                            capability.syncPlayerVariables(entity);
                        });
                        if (entity instanceof Player _player) {
                            _player.getInventory().armor.set(3, new ItemStack(Blocks.AIR));
                            _player.getInventory().setChanged();
                        } else if (entity instanceof LivingEntity _living) {
                            _living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Blocks.AIR));
                        }
                        break label717;
                    }
                }

                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.potionOFFENCEadapt = 0.0F;
                    capability.syncPlayerVariables(entity);
                });
                AtomicReference<IItemHandler> _iitemhandlerref = new AtomicReference<>();
                LazyOptional<IItemHandler> var190 = entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null);
                Objects.requireNonNull(_iitemhandlerref);
                var190.ifPresent(_iitemhandlerref::set);
                if (_iitemhandlerref.get() != null) {
                    for(int _idx = 0; _idx < (_iitemhandlerref.get()).getSlots(); ++_idx) {
                        ItemStack itemstackiterator = (_iitemhandlerref.get()).getStackInSlot(_idx).copy();
                        if (itemstackiterator.getItem() == ItemRegistry.WHEEL_HELMET.get() && EnchantmentHelper.getItemEnchantmentLevel(Enchantments.VANISHING_CURSE, itemstackiterator) != 0) {
                            Map<Enchantment, Integer> _enchantments = EnchantmentHelper.getEnchantments(itemstackiterator);
                            if (_enchantments.containsKey(Enchantments.VANISHING_CURSE)) {
                                _enchantments.remove(Enchantments.VANISHING_CURSE);
                                EnchantmentHelper.setEnchantments(_enchantments, itemstackiterator);
                            }
                        }
                    }
                }
            }

            if (!world.getLevelData().getGameRules().getBoolean(CustomGameRulesRegister.KEEP_ADAPTATIONS_ON_DEATH)) {
                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).handassaultadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.handassaultadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.handassaultadapt = Mth.nextInt(RandomSource.create(), 2, 27);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.handassaultadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.assaultadaptedlist = " ";
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.AdvancedAssaultAdaptlist = " ";
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.acquiredimmunity = " ";
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L0customadapt = " ";
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L1customadapt = " ";
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L2customadapt = " ";
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L3customadapt = " ";
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L4customadapt = " ";
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L5customadapt = " ";
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newdarkadapt = 0.0F;
                    capability.syncPlayerVariables(entity);
                });
                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.anviladapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.anviladapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.anviladapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.arrowadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.arrowadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.arrowadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.badrespawnadapt = 1.0;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.badrespawnadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.badrespawnadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.cactusadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.cactusadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.cactusadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.crammingadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dragonbreathadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dragonbreathadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dragonbreathadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.drownadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.drownadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.drownadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dryoutadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dryoutadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dryoutadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.explosionadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.explosionadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.explosionadapt = 0.0;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.falladapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.falladapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.falladapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingblockadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingblockadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingblockadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingstaladapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingstaladapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingstaladapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireballadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireballadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireballadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireworkadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireworkadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireworkadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.flyintowalladapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.flyintowalladapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.flyintowalladapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.freezeadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.freezeadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.freezeadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericswordadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericswordadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericswordadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericpickadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericpickadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericpickadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericshoveladapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericshoveladapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericshoveladapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.generichoeadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.generichoeadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.generichoeadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericaxeadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericaxeadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericaxeadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericitemadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericitemadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericitemadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt < 1.0F) && 555 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 25)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.generickilladapt = 150000.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.generickilladapt = Mth.nextInt(RandomSource.create(), (int)Math.round(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt / (double)2.0F), (int)Math.round(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt));
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.generickilladapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.hotflooradapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.hotflooradapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.hotflooradapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.infireadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.infireadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.infireadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.inwalladapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.inwalladapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.inwalladapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.indirectmagicadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.indirectmagicadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.indirectmagicadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.lavaadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.lavaadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lavaadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.lightningadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.lightningadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lightningadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.magicadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.magicadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.magicadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobattackadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobattackadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobattackadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobattnoaggroadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobattnoaggroadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobattnoaggroadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobprojectileadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobprojectileadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobprojectileadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.onfireadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.onfireadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.onfireadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outofworldadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outofworldadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outofworldadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outsideborderadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outsideborderadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outsideborderadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.playerattackadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.playerattackadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.playerattackadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.playerexplosionadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.playerexplosionadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.playerexplosionadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.sonicboomadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.sonicboomadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.sonicboomadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.stalagmiteadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.stalagmiteadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.stalagmiteadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.starveadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.starveadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.starveadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stingadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.stingadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.stingadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.stingadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.sweetberryadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.sweetberryadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.sweetberryadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thornsadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.thornsadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.thornsadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.thornsadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thrownadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.thrownadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.thrownadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.thrownadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).tridentadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.tridentadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.tridentadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.tridentadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).unattributedfireballadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.unattributedfireballadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.unattributedfireballadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.unattributedfireballadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witheradapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witheradapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.witheradapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witherskulladapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witherskulladapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.witherskulladapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).shieldadaptSPEC < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.shieldadaptSPEC = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.shieldadaptSPEC = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.shieldadaptSPEC = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).armouradaptSPEC < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.armouradaptSPEC = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.potionDEFadapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.potionDEFadapt = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.potionDEFadapt = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).enchantAdaptSPEC < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.enchantAdaptSPEC = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.enchantAdaptSPEC = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.enchantAdaptSPEC = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).armouradaptSPEC < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = Mth.nextInt(RandomSource.create(), 2, 500);
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.armouradaptSPEC = 0.0F;
                        capability.syncPlayerVariables(entity);
                    });
                }
            }
        }
    }
}