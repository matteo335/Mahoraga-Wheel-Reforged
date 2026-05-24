package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.MahoragaReforged;
import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.item.WheelItem;
import net.matteo.mahoraga_reforged.network.Variables;

import software.bernie.geckolib.animatable.GeoItem;

import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;

@EventBusSubscriber
public class ArmourAdaptAndWeaknessProcedure {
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
                if (sourceentity instanceof LivingEntity _livEnt) {
                    var10001 = _livEnt.getMainHandItem();
                } else {
                    var10001 = ItemStack.EMPTY;
                }

                if (3 <= var10001.getEnchantmentLevel(Enchantments.SMITE)) {
                    Enchantment var65 = Enchantments.SMITE;
                    if (sourceentity instanceof LivingEntity _livEnt) {
                        var10001 = _livEnt.getMainHandItem();
                    }

                    if (EnchantmentHelper.getItemEnchantmentLevel(var65, var10001) != 0) {
                        Item var66 = Items.NETHERITE_SWORD;
                        if (sourceentity instanceof LivingEntity _livEnt) {
                            var10001 = _livEnt.getMainHandItem();
                        }

                        if (var66 == var10001.getItem()) {
                            RandomSource var91 = RandomSource.create();
                            ItemStack var10004;
                            if (sourceentity instanceof LivingEntity _livEnt) {
                                var10004 = _livEnt.getMainHandItem();
                            } else {
                                var10004 = ItemStack.EMPTY;
                            }

                            if (1 == Mth.nextInt(var91, 1, 15 - var10004.getEnchantmentLevel(Enchantments.SMITE))) {
                                if (entity instanceof Player _player) {
                                    _player.getInventory().armor.set(3, new ItemStack(Blocks.AIR));
                                    _player.getInventory().setChanged();
                                } else if (entity instanceof LivingEntity _living) {
                                    _living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Blocks.AIR));
                                }

                                if (world instanceof ServerLevel _level) {
                                    ItemEntity entityToSpawn = new ItemEntity(_level, entity.getX(), entity.getY(), entity.getZ(), new ItemStack(ItemRegistry.WHEEL_HELMET.get()));
                                    entityToSpawn.setPickUpDelay(123);
                                    _level.addFreshEntity(entityToSpawn);
                                }
                            }
                        }
                    }
                }
            }

            var10000 = ItemRegistry.WHEEL_HELMET.get();
            if (sourceentity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem()) {
                int var68;
                if (entity instanceof LivingEntity _livEnt) {
                    var68 = _livEnt.getArmorValue();
                } else {
                    var68 = 0;
                }

                if (var68 >= 16) {
                    if (sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).armouradaptSPEC < 1.0F) {
                        double _setval = 1.0F;
                        sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = _setval;
                            capability.syncPlayerVariables(sourceentity);
                        });
                        if (sourceentity instanceof Player _player) {
                            if (!_player.level().isClientSide()) {
                                _player.displayClientMessage(Component.literal("Adaptation initiated for armour defence! The process seems to work differently (and slower) to most others..."), false);
                            }
                        }
                    } else if (sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).armouradaptSPEC < (double)400.0F) {
                        if (entity instanceof LivingEntity _livEnt) {
                            var68 = _livEnt.getArmorValue();
                        } else {
                            var68 = 0;
                        }

                        double _setval = (double)Math.round((double)var68 + (sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).armouradaptSPEC);
                        sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = _setval;
                            capability.syncPlayerVariables(sourceentity);
                        });
                        if (sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).armouradaptSPEC >= (double)400.0F) {
                            if (sourceentity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 1 gained against armour defence!"), false);
                                }
                            }

                            ItemStack var70;
                            if (sourceentity instanceof LivingEntity _entGetArmor) {
                                var70 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var70 = ItemStack.EMPTY;
                            }

                            Item _level = var70.getItem();
                            if (_level instanceof WheelItem) {
                                if (sourceentity instanceof LivingEntity _entGetArmor) {
                                    var70 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                }

                                var70.getOrCreateTag().putString("geckoAnim", "rotate");
                            }

                            if (world instanceof Level level) {
                                if (!level.isClientSide()) {
                                    level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }
                            }
                        }
                    } else if (sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).armouradaptSPEC < (double)1800.0F) {
                        MahoragaReforged.queueServerWork(10, () -> {
                            DamageSource damageSource = new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL));
                            int var10003;
                            if (entity instanceof LivingEntity _livEnt) {
                                var10003 = _livEnt.getArmorValue();
                            } else {
                                var10003 = 0;
                            }

                            entity.hurt(damageSource, (float)Math.min(amount, ((double) var10003 / 20)));
                        });
                        if (entity instanceof LivingEntity _livEnt) {
                            var68 = _livEnt.getArmorValue();
                        } else {
                            var68 = 0;
                        }

                        double _setval = (double)Math.round((double)var68 + sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).armouradaptSPEC);
                        sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = _setval;
                            capability.syncPlayerVariables(sourceentity);
                        });
                        if (sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).armouradaptSPEC >= (double)1800.0F) {
                            if (sourceentity instanceof Player _player) {
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Adaptation 2 gained against armour defence!"), false);
                                }
                            }

                            ItemStack var73;
                            if (sourceentity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                var73 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var73 = ItemStack.EMPTY;
                            }

                            Item _livEnt = var73.getItem();
                            if (_livEnt instanceof WheelItem) {
                                WheelItem armor = (WheelItem)_livEnt;
                                if (armor instanceof GeoItem) {
                                    if (sourceentity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                        var73 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var73 = ItemStack.EMPTY;
                                    }

                                    var73.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables()).armouradaptSPEC < (double)4050.0F) {
                        MahoragaReforged.queueServerWork(10, () -> {
                            DamageSource damageSource = new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL));
                            int var10003;
                            if (entity instanceof LivingEntity _livEnt) {
                                var10003 = _livEnt.getArmorValue();
                            } else {
                                var10003 = 0;
                            }

                            entity.hurt(damageSource, (float)Math.min(amount, (double)(var10003 / 14)));
                        });
                        if (entity instanceof LivingEntity _livEnt) {
                            var68 = _livEnt.getArmorValue();
                        } else {
                            var68 = 0;
                        }

                        double _setval = (double)Math.round((double)var68 + ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).armouradaptSPEC);
                        sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = _setval;
                            capability.syncPlayerVariables(sourceentity);
                        });
                        if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).armouradaptSPEC >= (double)4050.0F) {
                            if (sourceentity instanceof Player) {
                                Player _player = (Player)sourceentity;
                                if (!_player.level().isClientSide()) {
                                    _player.displayClientMessage(Component.literal("Maximum adaptation gained against armour defence!"), false);
                                }
                            }

                            ItemStack var76;
                            if (sourceentity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                var76 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var76 = ItemStack.EMPTY;
                            }

                            Item var52 = var76.getItem();
                            if (var52 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var52;
                                if (armor instanceof GeoItem) {
                                    if (sourceentity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                        var76 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var76 = ItemStack.EMPTY;
                                    }

                                    var76.getOrCreateTag().putString("geckoAnim", "rotate");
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
                    } else if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).armouradaptSPEC >= (double)4050.0F) {
                        if (entity instanceof LivingEntity _livEnt) {
                            var68 = _livEnt.getArmorValue();
                        } else {
                            var68 = 0;
                        }

                        double _setval = (double)Math.round((double)var68 + ((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).armouradaptSPEC);
                        sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                            capability.armouradaptSPEC = _setval;
                            capability.syncPlayerVariables(sourceentity);
                        });
                        MahoragaReforged.queueServerWork(10, () -> {
                            DamageSource damageSource = new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL));
                            int var10003;
                            if (entity instanceof LivingEntity _livEnt) {
                                var10003 = _livEnt.getArmorValue();
                            } else {
                                var10003 = 0;
                            }

                            entity.hurt(damageSource, (float)Math.min(amount, (double)(var10003 / 8)));
                        });
                    }
                }

                if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).armouradaptSPEC >= (double)400.0F && entity instanceof LivingEntity) {
                    LivingEntity _livEnt57 = (LivingEntity)entity;
                    if (_livEnt57.hasEffect(MobEffects.DAMAGE_RESISTANCE)) {
                        label331: {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _livEnt = (LivingEntity)entity;
                                if (_livEnt.hasEffect(MobEffects.DAMAGE_RESISTANCE)) {
                                    var68 = _livEnt.getEffect(MobEffects.DAMAGE_RESISTANCE).getAmplifier();
                                    break label331;
                                }
                            }

                            var68 = 0;
                        }

                        if (var68 <= 0) {
                            if (entity instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)entity;
                                _entity.removeEffect(MobEffects.DAMAGE_RESISTANCE);
                            }

                            ItemStack var80;
                            if (sourceentity instanceof LivingEntity) {
                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                var80 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                            } else {
                                var80 = ItemStack.EMPTY;
                            }

                            Item var17 = var80.getItem();
                            if (var17 instanceof WheelItem) {
                                WheelItem armor = (WheelItem)var17;
                                if (armor instanceof GeoItem) {
                                    if (sourceentity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                        var80 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var80 = ItemStack.EMPTY;
                                    }

                                    var80.getOrCreateTag().putString("geckoAnim", "rotate");
                                }
                            }

                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                } else {
                                    _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                }

                                return;
                            }
                        } else {
                            if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).armouradaptSPEC >= (double)800.0F) {
                                label323: {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _livEnt = (LivingEntity)entity;
                                        if (_livEnt.hasEffect(MobEffects.DAMAGE_RESISTANCE)) {
                                            var68 = _livEnt.getEffect(MobEffects.DAMAGE_RESISTANCE).getAmplifier();
                                            break label323;
                                        }
                                    }

                                    var68 = 0;
                                }

                                if (var68 <= 1) {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _entity = (LivingEntity)entity;
                                        _entity.removeEffect(MobEffects.DAMAGE_RESISTANCE);
                                    }

                                    ItemStack var86;
                                    if (sourceentity instanceof LivingEntity) {
                                        LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                        var86 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                    } else {
                                        var86 = ItemStack.EMPTY;
                                    }

                                    Item var64 = var86.getItem();
                                    if (var64 instanceof WheelItem) {
                                        WheelItem armor = (WheelItem)var64;
                                        if (armor instanceof GeoItem) {
                                            if (sourceentity instanceof LivingEntity) {
                                                LivingEntity _entGetArmor = (LivingEntity)sourceentity;
                                                var86 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                var86 = ItemStack.EMPTY;
                                            }

                                            var86.getOrCreateTag().putString("geckoAnim", "rotate");
                                        }
                                    }

                                    if (world instanceof Level) {
                                        Level _level = (Level)world;
                                        if (!_level.isClientSide()) {
                                            _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                        } else {
                                            _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                        }

                                        return;
                                    }

                                    return;
                                }
                            }

                            if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).armouradaptSPEC >= (double)1600.0F) {
                                label314: {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _livEnt = (LivingEntity)entity;
                                        if (_livEnt.hasEffect(MobEffects.DAMAGE_RESISTANCE)) {
                                            var68 = _livEnt.getEffect(MobEffects.DAMAGE_RESISTANCE).getAmplifier();
                                            break label314;
                                        }
                                    }

                                    var68 = 0;
                                }

                                if (var68 <= 2) {
                                    MahoragaReforged.queueServerWork(10, () -> {
                                        entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL)), (float)(amount / 4.0F));
                                        ItemStack itemStack;
                                        if (sourceentity instanceof LivingEntity _entGetArmor) {
                                            itemStack = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            itemStack = ItemStack.EMPTY;
                                        }

                                        Item patt16340$temp = itemStack.getItem();
                                        if (patt16340$temp instanceof WheelItem armor) {
                                            if (sourceentity instanceof LivingEntity _entGetArmor) {
                                                itemStack = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                itemStack = ItemStack.EMPTY;
                                            }

                                            itemStack.getOrCreateTag().putString("geckoAnim", "rotate");
                                        }

                                        if (world instanceof Level _level) {
                                            if (!_level.isClientSide()) {
                                                _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                            } else {
                                                _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                            }
                                        }

                                    });
                                    return;
                                }
                            }

                            if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).armouradaptSPEC >= (double)2400.0F) {
                                label305: {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _livEnt = (LivingEntity)entity;
                                        if (_livEnt.hasEffect(MobEffects.DAMAGE_RESISTANCE)) {
                                            var68 = _livEnt.getEffect(MobEffects.DAMAGE_RESISTANCE).getAmplifier();
                                            break label305;
                                        }
                                    }

                                    var68 = 0;
                                }

                                if (var68 <= 3) {
                                    MahoragaReforged.queueServerWork(10, () -> {
                                        entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL)), (float)(amount / (double)2.0F));
                                        ItemStack itemStack;
                                        if (sourceentity instanceof LivingEntity _entGetArmor) {
                                            itemStack = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            itemStack = ItemStack.EMPTY;
                                        }

                                        Item patt17883$temp = itemStack.getItem();
                                        if (patt17883$temp instanceof WheelItem) {
                                            if (sourceentity instanceof LivingEntity _entGetArmor) {
                                                itemStack = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                itemStack = ItemStack.EMPTY;
                                            }

                                            itemStack.getOrCreateTag().putString("geckoAnim", "rotate");
                                        }

                                        if (world instanceof Level _level) {
                                            if (!_level.isClientSide()) {
                                                _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                            } else {
                                                _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                            }
                                        }

                                    });
                                    return;
                                }
                            }

                            if (((Variables.PlayerVariables)sourceentity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new Variables.PlayerVariables())).armouradaptSPEC >= (double)4050.0F) {
                                label297: {
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _livEnt = (LivingEntity)entity;
                                        if (_livEnt.hasEffect(MobEffects.DAMAGE_RESISTANCE)) {
                                            var68 = _livEnt.getEffect(MobEffects.DAMAGE_RESISTANCE).getAmplifier();
                                            break label297;
                                        }
                                    }

                                    var68 = 0;
                                }

                                if (var68 <= 4) {
                                    MahoragaReforged.queueServerWork(10, () -> {
                                        entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL)), (float)amount);
                                        ItemStack itemStack;
                                        if (sourceentity instanceof LivingEntity _entGetArmor) {
                                            itemStack = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                        } else {
                                            itemStack = ItemStack.EMPTY;
                                        }

                                        Item patt19420$temp = itemStack.getItem();
                                        if (patt19420$temp instanceof WheelItem armor) {
                                            if (sourceentity instanceof LivingEntity _entGetArmor) {
                                                itemStack = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
                                            } else {
                                                itemStack = ItemStack.EMPTY;
                                            }

                                            itemStack.getOrCreateTag().putString("geckoAnim", "rotate");
                                        }

                                        if (world instanceof Level _level) {
                                            if (!_level.isClientSide()) {
                                                _level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F);
                                            } else {
                                                _level.playLocalSound(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mahoraga_reforged:wheelturn")), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                                            }
                                        }

                                    });
                                }

                                return;
                            }
                        }

                        return;
                    }
                }

                if (entity instanceof LivingEntity) {
                    LivingEntity _livEnt104 = (LivingEntity)entity;
                    if (_livEnt104.hasEffect(MobEffects.DAMAGE_RESISTANCE) && 1 == Mth.nextInt(RandomSource.create(), 1, 10) && sourceentity instanceof Player) {
                        Player _player = (Player)sourceentity;
                        if (!_player.level().isClientSide()) {
                            _player.displayClientMessage(Component.literal("Sophisticated Defensive Magic detected! Physical armour adaptation required..."), true);
                        }
                    }
                }
            }

        }
    }
}