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
                        double _setval = 8888.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.potionOFFENCEadapt = _setval;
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

                double something = 0.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.potionOFFENCEadapt = something;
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
                        double _setval = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.handassaultadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        double _setval = Mth.nextInt(RandomSource.create(), 2, 27);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.handassaultadapt = _setval;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    double something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.handassaultadapt = something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                String _setval = " ";
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.assaultadaptedlist = _setval;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.AdvancedAssaultAdaptlist = _setval;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.acquiredimmunity = _setval;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L0customadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L1customadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L2customadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L3customadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L4customadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.L5customadapt = _setval;
                    capability.syncPlayerVariables(entity);
                });
                double something = 0.0F;
                final double final_something = something;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newdarkadapt = final_something;
                    capability.syncPlayerVariables(entity);
                });
                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).anviladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.anviladapt = 1.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.anviladapt = 0.0F;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.anviladapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).arrowadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.arrowadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.arrowadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.arrowadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).badrespawnadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.badrespawnadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.badrespawnadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.badrespawnadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).cactusadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.cactusadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.cactusadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.cactusadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).crammingadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.crammingadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.crammingadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dragonbreathadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dragonbreathadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dragonbreathadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dragonbreathadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).drownadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.drownadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.drownadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.drownadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).dryoutadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dryoutadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.dryoutadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.dryoutadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).explosionadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.explosionadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.explosionadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.explosionadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).falladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.falladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.falladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.falladapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingblockadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingblockadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingblockadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingblockadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fallingstaladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingstaladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fallingstaladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fallingstaladapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireballadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireballadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireballadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireballadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).fireworkadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireworkadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.fireworkadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.fireworkadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).flyintowalladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.flyintowalladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.flyintowalladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.flyintowalladapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).freezeadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.freezeadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.freezeadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.freezeadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericswordadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericswordadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericswordadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericswordadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericpickadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericpickadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericpickadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericpickadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericshoveladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericshoveladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericshoveladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericshoveladapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generichoeadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.generichoeadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.generichoeadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.generichoeadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericaxeadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericaxeadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericaxeadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericaxeadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericitemadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericitemadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericitemadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericitemadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).genericadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.genericadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.genericadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt < 1.0F) && 555 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 25)) {
                        something = 150000.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.generickilladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), (int)Math.round(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt / (double)2.0F), (int)Math.round(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).generickilladapt));
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.generickilladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.generickilladapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).hotflooradapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.hotflooradapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.hotflooradapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.hotflooradapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).infireadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.infireadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.infireadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.infireadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).inwalladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.inwalladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.inwalladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.inwalladapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).indirectmagicadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.indirectmagicadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.indirectmagicadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.indirectmagicadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lavaadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.lavaadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.lavaadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lavaadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).lightningadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.lightningadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.lightningadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.lightningadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).magicadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.magicadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.magicadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.magicadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattackadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobattackadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobattackadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobattackadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobattnoaggroadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobattnoaggroadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobattnoaggroadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobattnoaggroadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).mobprojectileadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobprojectileadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.mobprojectileadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.mobprojectileadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).onfireadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.onfireadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.onfireadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.onfireadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outofworldadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outofworldadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outofworldadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outofworldadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).outsideborderadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outsideborderadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.outsideborderadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.outsideborderadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerattackadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.playerattackadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.playerattackadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.playerattackadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).playerexplosionadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.playerexplosionadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.playerexplosionadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.playerexplosionadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sonicboomadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.sonicboomadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.sonicboomadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.sonicboomadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stalagmiteadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.stalagmiteadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.stalagmiteadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.stalagmiteadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).starveadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.starveadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.starveadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.starveadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).stingadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.stingadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.stingadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.stingadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).sweetberryadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.sweetberryadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.sweetberryadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.sweetberryadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thornsadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.thornsadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.thornsadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.thornsadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).thrownadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.thrownadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.thrownadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.thrownadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).tridentadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.tridentadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.tridentadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.tridentadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).unattributedfireballadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.unattributedfireballadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.unattributedfireballadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.unattributedfireballadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witheradapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witheradapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witheradapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.witheradapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).witherskulladapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witherskulladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.witherskulladapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.witherskulladapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).shieldadaptSPEC < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.shieldadaptSPEC = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.shieldadaptSPEC = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.shieldadaptSPEC = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).armouradaptSPEC < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.armouradaptSPEC = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).potionDEFadapt < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.potionDEFadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.potionDEFadapt = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.potionDEFadapt = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).enchantAdaptSPEC < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.enchantAdaptSPEC = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.enchantAdaptSPEC = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.enchantAdaptSPEC = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }

                if (!(entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).armouradaptSPEC < 1.0F) && 2 != Mth.nextInt(RandomSource.create(), 1, 3)) {
                    if (2 == Mth.nextInt(RandomSource.create(), 1, 2)) {
                        something = 1.0F;
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    } else {
                        something = Mth.nextInt(RandomSource.create(), 2, 500);
                        entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = final_something;
                            capability.syncPlayerVariables(entity);
                        });
                    }
                } else {
                    something = 0.0F;
                    entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.armouradaptSPEC = final_something;
                        capability.syncPlayerVariables(entity);
                    });
                }
            }

        }
    }
}