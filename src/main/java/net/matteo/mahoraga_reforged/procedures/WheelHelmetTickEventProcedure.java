package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.common.ForgeMod;

import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;

public class WheelHelmetTickEventProcedure {
    public static void execute(LevelAccessor world, LivingEntity entity) {
        world.getLevelData().getGameRules().getRule(CustomGameRulesRegister.ADAPTATION_DELAY_FACTOR).set(100, world.getServer());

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
            label275:
            {
                if (entity.hasEffect(MobEffects.REGENERATION)) {
                    break label275;
                }

                if (8 == Mth.nextInt(RandomSource.create(), 1, 8)) {
                    entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 25, 6, false, false));
                } else if (1 == Mth.nextInt(RandomSource.create(), 1, 5)) {
                    entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1, false, false));
                } else {
                    entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0, false, false));
                }
            }

            if (88 == Mth.nextInt(RandomSource.create(), 1, 2400) && entity instanceof Mob mob) {
                LivingEntity var5 = world.getEntitiesOfClass(Player.class, AABB.ofSize(new Vec3(entity.getX(), entity.getY(), entity.getZ()), 256.0F, 256.0F, 256.0F), (e) -> true).stream().min(new Object() {
                    Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                        return Comparator.comparingDouble((_entcnd) -> _entcnd.distanceToSqr(_x, _y, _z));
                    }
                }.compareDistOf(entity.getX(), entity.getY(), entity.getZ())).orElse(null);
                mob.setTarget(var5);
            }

            entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 3, false, false));

            entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 200, 1, false, false));

            entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 1, false, false));

            entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 200, 2, false, false));

            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 2, false, false));

            if (!entity.getPersistentData().getString("MahoragaStatus").equals("Enlightened")) {
                if (entity.getAttributes().hasAttribute(Attributes.MAX_HEALTH)) {
                    AttributeInstance var10000;
                    double var10002;
                    label258:
                    {
                        var10000 = entity.getAttribute(Attributes.MAX_HEALTH);
                        if (entity.getAttributes().hasAttribute(Attributes.MAX_HEALTH)) {
                            var10002 = entity.getAttribute(Attributes.MAX_HEALTH).getBaseValue();
                            break label258;
                        }

                        var10002 = 0.0F;
                    }

                    var10000.setBaseValue(Math.max((double) 50.0F, Math.min(var10002 * (double) 3.0F, (double) 2048.0F)));
                }

                float var10001;
                var10001 = entity.getMaxHealth();
                entity.setHealth(var10001);

                if (!entity.getDisplayName().getString().contains("Enlightened ")) {
                    entity.setCustomName(Component.literal("Enlightened " + entity.getDisplayName().getString()));
                }

                if (entity.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED)) {
                    AttributeInstance var36;
                    double var43;
                    label244:
                    {
                        var36 = entity.getAttribute(Attributes.MOVEMENT_SPEED);
                        if (entity.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED)) {
                            var43 = entity.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue();
                            break label244;
                        }

                        var43 = 0.0F;
                    }

                    var36.setBaseValue(Math.min(Math.max(var43 * (double) 3.0F, 0.2), 256.0F));
                }


                if (entity.getAttributes().hasAttribute(Attributes.ATTACK_SPEED)) {
                    AttributeInstance var37;
                    double var44;
                    label233:
                    {
                        var37 = entity.getAttribute(Attributes.ATTACK_SPEED);
                        if (entity.getAttributes().hasAttribute(Attributes.ATTACK_SPEED)) {
                            var44 = entity.getAttribute(Attributes.ATTACK_SPEED).getBaseValue();
                            break label233;
                        }

                        var44 = 0.0F;
                    }

                    var37.setBaseValue(Math.min(var44 * (double) 2.0F, 256.0F));
                }

                if (entity.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)) {
                    AttributeInstance var38;
                    double var45;
                    label222:
                    {
                        var38 = entity.getAttribute(Attributes.ATTACK_DAMAGE);
                        if (entity.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)) {
                            var45 = entity.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue();
                            break label222;
                        }

                        var45 = 0.0F;
                    }

                    var38.setBaseValue(Math.min(Math.max(var45 * (double) 2.5F, 5.0F), 256.0F));
                }

                if (entity.getAttributes().hasAttribute(ForgeMod.ENTITY_REACH.get())) {
                    AttributeInstance var39;
                    double var46;
                    label211:
                    {
                        var39 = entity.getAttribute(ForgeMod.ENTITY_REACH.get());
                        if (entity.getAttributes().hasAttribute(ForgeMod.ENTITY_REACH.get())) {
                            var46 = entity.getAttribute(ForgeMod.ENTITY_REACH.get()).getBaseValue();
                            break label211;
                        }

                        var46 = 0.0F;
                    }

                    var39.setBaseValue(Math.min(var46 * 1.4, 256.0F));
                }

                if (entity.getAttributes().hasAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get())) {
                    entity.getAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get()).setBaseValue(4.0F);
                }

                if (entity.getAttributes().hasAttribute(ForgeMod.SWIM_SPEED.get())) {
                    AttributeInstance var40;
                    double var47;
                    label199:
                    {
                        var40 = entity.getAttribute(ForgeMod.SWIM_SPEED.get());
                        if (entity.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED)) {
                            var47 = entity.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue();
                            break label199;
                        }

                        var47 = 0.0F;
                    }

                    var40.setBaseValue(Math.min(Math.max(var47 * 2.7, 0.3), 256.0F));
                }

                if (entity.getAttributes().hasAttribute(Attributes.FOLLOW_RANGE)) {
                    AttributeInstance var41;
                    double var48;
                    label188:
                    {
                        var41 = entity.getAttribute(Attributes.FOLLOW_RANGE);
                        if (entity.getAttributes().hasAttribute(Attributes.FOLLOW_RANGE)) {
                            var48 = entity.getAttribute(Attributes.FOLLOW_RANGE).getBaseValue();
                            break label188;
                        }

                        var48 = 0.0F;
                    }

                    var41.setBaseValue(Math.min(Math.max(var48 * (double) 2.0F, (double) 56.0F), 256.0F));
                }

                if (entity.getAttributes().hasAttribute(Attributes.FLYING_SPEED)) {
                    AttributeInstance var42;
                    double var49;
                    label177:
                    {
                        var42 = entity.getAttribute(Attributes.FLYING_SPEED);
                        if (entity.getAttributes().hasAttribute(Attributes.FLYING_SPEED)) {
                            var49 = entity.getAttribute(Attributes.FLYING_SPEED).getBaseValue();
                            break label177;
                        }

                        var49 = 0.0F;
                    }

                    var42.setBaseValue(Math.min(Math.max(var49 * (double) 3.0F, 0.22), 256.0F));
                }

                entity.getPersistentData().putString("MahoragaStatus", "Enlightened");
            }
        }


        if (0 == world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) % 10) {
            for (int index0 = 0; index0 < Math.round((float) (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) / 10)); ++index0) {
                MessageAndSoundAndRotateAnimAndCapabilityIncrement.execute(world, entity);
                WheelTick2Procedure.execute(world, entity);
                WheelTick3Procedure.execute(world, entity);
                WheelTick4Procedure.execute(world, entity);
            }
        } else {
            for (int index1 = 0; index1 < (int) Math.floor((world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) / 10)); ++index1) {
                MessageAndSoundAndRotateAnimAndCapabilityIncrement.execute(world, entity);
                WheelTick2Procedure.execute(world, entity);
                WheelTick3Procedure.execute(world, entity);
                WheelTick4Procedure.execute(world, entity);
            }

            if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) % 10 >= Mth.nextInt(RandomSource.create(), 1, 10)) {
                MessageAndSoundAndRotateAnimAndCapabilityIncrement.execute(world, entity);
                WheelTick2Procedure.execute(world, entity);
                WheelTick3Procedure.execute(world, entity);
                WheelTick4Procedure.execute(world, entity);
            }
        }

    }
}