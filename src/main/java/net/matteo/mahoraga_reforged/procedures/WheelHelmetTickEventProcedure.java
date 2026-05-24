package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;

import net.minecraftforge.common.ForgeMod;

import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;

public class WheelHelmetTickEventProcedure {
    public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
        if (entity != null) {
            (world.getLevelData().getGameRules().getRule(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR)).set(100, world.getServer());
            if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) < 1) {
                world.getLevelData().getGameRules().getRule(CustomGameRulesRegister.ADAPT_SPEED).set(1, world.getServer());
            } else if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) > 1000) {
                world.getLevelData().getGameRules().getRule(CustomGameRulesRegister.ADAPT_SPEED).set(1000, world.getServer());
            }

            if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) < 1) {
                world.getLevelData().getGameRules().getRule(CustomGameRulesRegister.MAX_ADAPT_LEVEL).set(1, world.getServer());
            } else if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.MAX_ADAPT_LEVEL) > 5) {
                world.getLevelData().getGameRules().getRule(CustomGameRulesRegister.MAX_ADAPT_LEVEL).set(5, world.getServer());
            }

            PotionAdaptingProcedure.execute(world, entity);
            CobsoulsandresistProcedure.execute(world, entity);
            if (!(entity instanceof Player)) {
                label275: {
                    if (entity instanceof LivingEntity _livEnt10) {
                        if (_livEnt10.hasEffect(MobEffects.REGENERATION)) {
                            break label275;
                        }
                    }

                    if (8 == Mth.nextInt(RandomSource.create(), 1, 8)) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 25, 6, false, false));
                            }
                        }
                    } else if (1 == Mth.nextInt(RandomSource.create(), 1, 5)) {
                        if (entity instanceof LivingEntity _entity) {
                            if (!_entity.level().isClientSide()) {
                                _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1, false, false));
                            }
                        }
                    } else if (entity instanceof LivingEntity _entity) {
                        if (!_entity.level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0, false, false));
                        }
                    }
                }

                if (88 == Mth.nextInt(RandomSource.create(), 1, 2400) && entity instanceof Mob _entity) {
                    Entity var5 = world.getEntitiesOfClass(Player.class, AABB.ofSize(new Vec3(entity.getX(), entity.getY(), entity.getZ()), 256.0F, 256.0F, 256.0F), (e) -> true).stream().min(new Object() {
                        Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                            return Comparator.comparingDouble((_entcnd) -> _entcnd.distanceToSqr(_x, _y, _z));
                        }
                    }.compareDistOf(entity.getX(), entity.getY(), entity.getZ())).orElse(null);
                    if (var5 instanceof LivingEntity _ent) {
                        _entity.setTarget(_ent);
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 3, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 200, 1, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 1, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 200, 2, false, false));
                    }
                }

                if (entity instanceof LivingEntity _entity) {
                    if (!_entity.level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 2, false, false));
                    }
                }

                if (!entity.getPersistentData().getString("MahoragaStatus").equals("Enlightened")) {
                    if (entity instanceof LivingEntity _livingEntity29) {
                        if (_livingEntity29.getAttributes().hasAttribute(Attributes.MAX_HEALTH)) {
                            AttributeInstance var10000;
                            double var10002;
                            label258: {
                                var10000 = _livingEntity29.getAttribute(Attributes.MAX_HEALTH);
                                if (entity instanceof LivingEntity _livingEntity28) {
                                    if (_livingEntity28.getAttributes().hasAttribute(Attributes.MAX_HEALTH)) {
                                        var10002 = _livingEntity28.getAttribute(Attributes.MAX_HEALTH).getBaseValue();
                                        break label258;
                                    }
                                }

                                var10002 = 0.0F;
                            }

                            var10000.setBaseValue(Math.max((double)50.0F, Math.min(var10002 * (double)3.0F, (double)2048.0F)));
                        }
                    }

                    if (entity instanceof LivingEntity _entity) {
                        float var10001;
                        if (entity instanceof LivingEntity _livEnt) {
                            var10001 = _livEnt.getMaxHealth();
                        } else {
                            var10001 = -1.0F;
                        }

                        _entity.setHealth(var10001);
                    }

                    if (!entity.getDisplayName().getString().contains("Enlightened ")) {
                        entity.setCustomName(Component.literal("Enlightened " + entity.getDisplayName().getString()));
                    }

                    if (entity instanceof LivingEntity _livingEntity36) {
                        if (_livingEntity36.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED)) {
                            AttributeInstance var36;
                            double var43;
                            label244: {
                                var36 = _livingEntity36.getAttribute(Attributes.MOVEMENT_SPEED);
                                if (entity instanceof LivingEntity _livingEntity35) {
                                    if (_livingEntity35.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED)) {
                                        var43 = _livingEntity35.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue();
                                        break label244;
                                    }
                                }

                                var43 = 0.0F;
                            }

                            var36.setBaseValue(Math.min(Math.max(var43 * (double)3.0F, 0.2), 256.0F));
                        }
                    }

                    if (entity instanceof LivingEntity _livingEntity38) {
                        if (_livingEntity38.getAttributes().hasAttribute(Attributes.ATTACK_SPEED)) {
                            AttributeInstance var37;
                            double var44;
                            label233: {
                                var37 = _livingEntity38.getAttribute(Attributes.ATTACK_SPEED);
                                if (entity instanceof LivingEntity _livingEntity37) {
                                    if (_livingEntity37.getAttributes().hasAttribute(Attributes.ATTACK_SPEED)) {
                                        var44 = _livingEntity37.getAttribute(Attributes.ATTACK_SPEED).getBaseValue();
                                        break label233;
                                    }
                                }

                                var44 = 0.0F;
                            }

                            var37.setBaseValue(Math.min(var44 * (double)2.0F, 256.0F));
                        }
                    }

                    if (entity instanceof LivingEntity _livingEntity40) {
                        if (_livingEntity40.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)) {
                            AttributeInstance var38;
                            double var45;
                            label222: {
                                var38 = _livingEntity40.getAttribute(Attributes.ATTACK_DAMAGE);
                                if (entity instanceof LivingEntity _livingEntity39) {
                                    if (_livingEntity39.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)) {
                                        var45 = _livingEntity39.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue();
                                        break label222;
                                    }
                                }

                                var45 = 0.0F;
                            }

                            var38.setBaseValue(Math.min(Math.max(var45 * (double)2.5F, (double)5.0F), 256.0F));
                        }
                    }

                    if (entity instanceof LivingEntity _livingEntity42) {
                        if (_livingEntity42.getAttributes().hasAttribute((Attribute)ForgeMod.ENTITY_REACH.get())) {
                            AttributeInstance var39;
                            double var46;
                            label211: {
                                var39 = _livingEntity42.getAttribute((Attribute)ForgeMod.ENTITY_REACH.get());
                                if (entity instanceof LivingEntity _livingEntity41) {
                                    if (_livingEntity41.getAttributes().hasAttribute((Attribute)ForgeMod.ENTITY_REACH.get())) {
                                        var46 = _livingEntity41.getAttribute((Attribute)ForgeMod.ENTITY_REACH.get()).getBaseValue();
                                        break label211;
                                    }
                                }

                                var46 = 0.0F;
                            }

                            var39.setBaseValue(Math.min(var46 * 1.4, 256.0F));
                        }
                    }

                    if (entity instanceof LivingEntity _livingEntity43) {
                        if (_livingEntity43.getAttributes().hasAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get())) {
                            _livingEntity43.getAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get()).setBaseValue(4.0F);
                        }
                    }

                    if (entity instanceof LivingEntity) {
                        LivingEntity _livingEntity45 = (LivingEntity)entity;
                        if (_livingEntity45.getAttributes().hasAttribute((Attribute)ForgeMod.SWIM_SPEED.get())) {
                            AttributeInstance var40;
                            double var47;
                            label199: {
                                var40 = _livingEntity45.getAttribute((Attribute)ForgeMod.SWIM_SPEED.get());
                                if (entity instanceof LivingEntity) {
                                    LivingEntity _livingEntity44 = (LivingEntity)entity;
                                    if (_livingEntity44.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED)) {
                                        var47 = _livingEntity44.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue();
                                        break label199;
                                    }
                                }

                                var47 = 0.0F;
                            }

                            var40.setBaseValue(Math.min(Math.max(var47 * 2.7, 0.3), 256.0F));
                        }
                    }

                    if (entity instanceof LivingEntity) {
                        LivingEntity _livingEntity47 = (LivingEntity)entity;
                        if (_livingEntity47.getAttributes().hasAttribute(Attributes.FOLLOW_RANGE)) {
                            AttributeInstance var41;
                            double var48;
                            label188: {
                                var41 = _livingEntity47.getAttribute(Attributes.FOLLOW_RANGE);
                                if (entity instanceof LivingEntity) {
                                    LivingEntity _livingEntity46 = (LivingEntity)entity;
                                    if (_livingEntity46.getAttributes().hasAttribute(Attributes.FOLLOW_RANGE)) {
                                        var48 = _livingEntity46.getAttribute(Attributes.FOLLOW_RANGE).getBaseValue();
                                        break label188;
                                    }
                                }

                                var48 = 0.0F;
                            }

                            var41.setBaseValue(Math.min(Math.max(var48 * (double)2.0F, (double)56.0F), 256.0F));
                        }
                    }

                    if (entity instanceof LivingEntity) {
                        LivingEntity _livingEntity49 = (LivingEntity)entity;
                        if (_livingEntity49.getAttributes().hasAttribute(Attributes.FLYING_SPEED)) {
                            AttributeInstance var42;
                            double var49;
                            label177: {
                                var42 = _livingEntity49.getAttribute(Attributes.FLYING_SPEED);
                                if (entity instanceof LivingEntity) {
                                    LivingEntity _livingEntity48 = (LivingEntity)entity;
                                    if (_livingEntity48.getAttributes().hasAttribute(Attributes.FLYING_SPEED)) {
                                        var49 = _livingEntity48.getAttribute(Attributes.FLYING_SPEED).getBaseValue();
                                        break label177;
                                    }
                                }

                                var49 = 0.0F;
                            }

                            var42.setBaseValue(Math.min(Math.max(var49 * (double)3.0F, 0.22), 256.0F));
                        }
                    }

                    entity.getPersistentData().putString("MahoragaStatus", "Enlightened");
                }
            }

            if (0 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) % 10) {
                for(int index0 = 0; index0 < Math.round((float)(world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) / 10)); ++index0) {
                    WheelTick1Procedure.execute(world, entity, itemstack);
                    WheelTick2Procedure.execute(world, entity, itemstack);
                    WheelTick3Procedure.execute(world, entity, itemstack);
                    WheelTick4Procedure.execute(world, entity, itemstack);
                }
            } else {
                for(int index1 = 0; index1 < (int)Math.floor((double)(world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) / 10)); ++index1) {
                    WheelTick1Procedure.execute(world, entity, itemstack);
                    WheelTick2Procedure.execute(world, entity, itemstack);
                    WheelTick3Procedure.execute(world, entity, itemstack);
                    WheelTick4Procedure.execute(world, entity, itemstack);
                }

                if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) % 10 >= Mth.nextInt(RandomSource.create(), 1, 10)) {
                    WheelTick1Procedure.execute(world, entity, itemstack);
                    WheelTick2Procedure.execute(world, entity, itemstack);
                    WheelTick3Procedure.execute(world, entity, itemstack);
                    WheelTick4Procedure.execute(world, entity, itemstack);
                }
            }

        }
    }
}
