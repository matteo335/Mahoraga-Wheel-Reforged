package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.CustomGameRulesRegister;
import static net.matteo.mahoraga_reforged.registries.ItemRegistry.WHEEL;
import static net.matteo.mahoraga_reforged.capabilities.Variables.*;
import net.matteo.mahoraga_reforged.utils.CuriosUtils;

import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.Item;


@EventBusSubscriber
public class AdaptDiggerProcedure {

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        execute(event.getLevel(), event.getPlayer());
    }


    private static void execute(LevelAccessor world, Player player) {
        boolean adapt_block_breaking = world.getLevelData().getGameRules().getBoolean(CustomGameRulesRegister.CAN_ADAPT_TO_BLOCK_BREAKING);
        Item head = player.getItemBySlot(EquipmentSlot.HEAD).getItem();

        if (head == WHEEL.get() && adapt_block_breaking || CuriosUtils.getStack(player).getItem() == WHEEL.get() && adapt_block_breaking) {

            if (player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock < 1.0F) {
                player.displayClientMessage(Component.literal("Block-breaking adaptation initiated..."), false);


                double _setval = 1.0F;
                player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newadaptblock = _setval;
                    capability.syncPlayerVariables(player);
                });
            } else if (player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock < (double) 250.0F) {
                double _setval = player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock + 1.0F;
                player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newadaptblock = _setval;
                    capability.syncPlayerVariables(player);
                });
            } else if (player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock == (double) 250.0F) {
                player.displayClientMessage(Component.literal("Your block-breaking adaptation has exceeded the soft threshold..."), false);



                double _setval = player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock + 1.0F;
                player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newadaptblock = _setval;
                    capability.syncPlayerVariables(player);
                });
            } else if (player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock < (double) 2500.0F) {
                double _setval = player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock + 1.0F;
                player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newadaptblock = _setval;
                    capability.syncPlayerVariables(player);
                });
            } else if (player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock == (double) 2500.0F) {
                player.displayClientMessage(Component.literal("Your block-breaking adaptation has exceeded the tough threshold..."), false);

                double _setval = player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock + 1.0F;
                player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newadaptblock = _setval;
                    capability.syncPlayerVariables(player);
                });
            } else if (player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock < (double) 7500.0F) {
                double _setval = player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock + 1.0F;
                player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newadaptblock = _setval;
                    capability.syncPlayerVariables(player);
                });
            } else if (player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock == (double) 7500.0F) {
                    player.displayClientMessage(Component.literal("Your block-breaking adaptation has exceeded the adamantine threshold..."), false);

                double _setval = player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock + 1.0F;
                player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newadaptblock = _setval;
                    capability.syncPlayerVariables(player);
                });
            } else if (player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock < (double) 50000.0F) {
                double _setval = player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock + 1.0F;
                player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newadaptblock = _setval;
                    capability.syncPlayerVariables(player);
                });
            } else if (player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock == (double) 50000.0F) {
                player.displayClientMessage(Component.literal("Your block-breaking adaptation has reached its limit!!!"), false);


                double _setval = player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).newadaptblock + 1.0F;
                player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newadaptblock = _setval;
                    capability.syncPlayerVariables(player);
                });
            }
        }
    }
}