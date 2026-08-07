package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;

import static net.matteo.mahoraga_reforged.registries.ItemRegistry.WHEEL;
import static net.matteo.mahoraga_reforged.capabilities.Variables.*;

import net.matteo.mahoraga_reforged.utils.CuriosUtils;

import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;


@EventBusSubscriber
public class AdaptDigProcedure {

    @SubscribeEvent
    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        execute(event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ(), event.getEntity());
    }

    private static void execute(LevelAccessor world, double x, double y, double z, LivingEntity entity) {
        if (entity.getItemBySlot(EquipmentSlot.HEAD).getItem() == WHEEL.get() || CuriosUtils.getStack(entity).getItem() == WHEEL.get()
                && world.getLevelData().getGameRules().getBoolean(CustomGameRulesRegister.CAN_ADAPT_TO_BLOCK_BREAKING)
                && entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).toggleAdaptBlocks
                && Math.floor(entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock / (double) 250.0F)
                >= (double) world.getBlockState(BlockPos.containing(x, y, z)).getDestroySpeed(world, BlockPos.containing(x, y, z))) {

            if (entity.isInWaterOrBubble() && entity.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).drownadapt >= (double) 120000.0F) {
                entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 2, (int) (750.0F * world.getBlockState(BlockPos.containing(x, y, z)).getDestroySpeed(world, BlockPos.containing(x, y, z)) - 1.0F), false, false));
            } else {
                entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 2, (int) (150.0F * world.getBlockState(BlockPos.containing(x, y, z)).getDestroySpeed(world, BlockPos.containing(x, y, z)) - 1.0F), false, false));
            }
        }
    }
}