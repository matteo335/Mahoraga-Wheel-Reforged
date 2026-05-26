package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;

import net.minecraftforge.common.ForgeMod;

import static net.minecraft.world.entity.ai.attributes.Attributes.*;

import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;

public class WheelHelmetTickEventProcedure {

    public static void execute(LevelAccessor world, LivingEntity entity) {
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
            if (!entity.hasEffect(MobEffects.REGENERATION)) {

                if (8 == Mth.nextInt(RandomSource.create(), 1, 8)) {
                    if (!entity.level().isClientSide()) {
                        entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 25, 6, false, false));
                    }
                } else if (1 == Mth.nextInt(RandomSource.create(), 1, 5)) {
                    if (!entity.level().isClientSide()) {
                        entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1, false, false));
                    }
                } else if (!entity.level().isClientSide()) {
                    entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0, false, false));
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

            if (!entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 3, false, false));
            }

            if (!entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 200, 1, false, false));
            }

            if (!entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 1, false, false));
            }

            if (!entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 200, 2, false, false));
            }

            if (!entity.level().isClientSide()) {
                entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 2, false, false));
            }

            if (!entity.getPersistentData().getString("MahoragaStatus").equals("Enlightened")) {
                entity.getAttribute(MAX_HEALTH).setBaseValue(Math.max(50.0F, Math.min(entity.getAttributeBaseValue(MAX_HEALTH) * (double) 3.0F, 2048.0F)));
                entity.setHealth(entity.getMaxHealth());


                if (!entity.getDisplayName().getString().contains("Enlightened ")) {
                    entity.setCustomName(Component.literal("Enlightened " + entity.getDisplayName().getString()));
                }

                if (entity.getAttributes().hasAttribute(MOVEMENT_SPEED)) {
                    entity.getAttribute(MOVEMENT_SPEED).setBaseValue(Math.max(entity.getAttributeBaseValue(MOVEMENT_SPEED) * 3.0F, 0.2));
                }

                if (entity.getAttributes().hasAttribute(ATTACK_SPEED)) {
                    entity.getAttribute(ATTACK_SPEED).setBaseValue(Math.min(entity.getAttributeBaseValue(ATTACK_SPEED) * 2.0F, 256.0F));
                }

                if (entity.getAttributes().hasAttribute(ATTACK_DAMAGE)) {
                    entity.getAttribute(ATTACK_DAMAGE).setBaseValue(Math.min(Math.max(entity.getAttributeBaseValue(ATTACK_DAMAGE) * (double) 2.5F, 5.0F), 256.0F));
                }

                if (entity.getAttributes().hasAttribute(ForgeMod.ENTITY_REACH.get())) {
                    entity.getAttribute(ForgeMod.ENTITY_REACH.get()).setBaseValue(Math.min(entity.getAttributeBaseValue(ForgeMod.ENTITY_REACH.get()) * 1.4, 256.0F));
                }

                if (entity.getAttributes().hasAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get())) {
                    entity.getAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get()).setBaseValue(4.0F);
                }


                if (entity.getAttributes().hasAttribute(ForgeMod.SWIM_SPEED.get()) && entity.getAttributes().hasAttribute(MOVEMENT_SPEED)) {
                    entity.getAttribute(ForgeMod.SWIM_SPEED.get()).setBaseValue(Math.min(Math.max(entity.getAttributeBaseValue(MOVEMENT_SPEED) * 2.7, 0.3), 256.0F));
                }

                if (entity.getAttributes().hasAttribute(FOLLOW_RANGE)) {
                    entity.getAttribute(FOLLOW_RANGE).setBaseValue(Math.min(Math.max(entity.getAttributeBaseValue(FOLLOW_RANGE) * (double) 2.0F, 56.0F), 256.0F));
                }


                if (entity.getAttributes().hasAttribute(FLYING_SPEED)) {
                    entity.getAttribute(FLYING_SPEED).setBaseValue(Math.min(Math.max(entity.getAttributeBaseValue(FLYING_SPEED) * (double) 3.0F, 0.22), 256.0F));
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

        } else if (world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) % 10 >= Mth.nextInt(RandomSource.create(), 1, 10)) {
            MessageAndSoundAndRotateAnimAndCapabilityIncrement.execute(world, entity);
            WheelTick2Procedure.execute(world, entity);
            WheelTick3Procedure.execute(world, entity);
            WheelTick4Procedure.execute(world, entity);
        } else for (int index1 = 0; index1 < (int) Math.floor((double) world.getLevelData().getGameRules().getInt(CustomGameRulesRegister.ADAPT_SPEED) / 10); ++index1) {
                MessageAndSoundAndRotateAnimAndCapabilityIncrement.execute(world, entity);
                WheelTick2Procedure.execute(world, entity);
                WheelTick3Procedure.execute(world, entity);
                WheelTick4Procedure.execute(world, entity);
        }
    }
}
