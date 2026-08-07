package net.matteo.mahoraga_reforged.commands;

import net.matteo.mahoraga_reforged.procedures.FurubeYurayuraProcedure;

import static net.matteo.mahoraga_reforged.capabilities.Variables.*;

import net.matteo.mahoraga_reforged.procedures.WeaknessdeclaredProcedure;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;

import static net.minecraft.network.chat.Component.literal;

import com.mojang.brigadier.arguments.IntegerArgumentType;

@EventBusSubscriber
public class ModCommands {

    @SubscribeEvent
    public static void registerCommand(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("mahoraga_reforged").requires(player -> player.hasPermission(4))

                //mahoraga_reforged adapt_to_all_phenomena
                .then(Commands.literal("adapt_to_all_phenomena").executes(arguments -> {
                    Level world = (arguments.getSource()).getUnsidedLevel();
                    Entity entity = arguments.getSource().getEntity();
                    if (entity == null && world instanceof ServerLevel _servLevel) {
                        entity = FakePlayerFactory.getMinecraft(_servLevel);
                    }

                    FurubeYurayuraProcedure.execute(entity);
                    return 0;
                }))

                //mahoraga_reforged whatIsMahoragaWeakness
                .then(Commands.literal("whatIsMahoragaWeakness").executes((arguments) -> {
                    Level world = (arguments.getSource()).getUnsidedLevel();
                    Entity entity = (arguments.getSource()).getEntity();

                    if (entity == null && world instanceof ServerLevel _servLevel)
                        entity = FakePlayerFactory.getMinecraft(_servLevel);

                    WeaknessdeclaredProcedure.execute(entity);
                    return 0;
                }))

                //mahoraga_reforged adaptation
                .then(Commands.literal("adaptation")

                        //mahoraga_reforged adaptation get(Player)
                        .then(Commands.literal("get").then(Commands.argument("player", EntityArgument.player())

                                //mahoraga_reforged adaptation get(Player) arrow
                                .then(Commands.literal("arrow").executes(command -> {
                                            Player player = EntityArgument.getPlayer(command, "player");
                                            String playerName = player.getName().getString();
                                            Integer level = get_adaptation_level(getCapability(player).arrowadapt);

                                            command.getSource().sendSystemMessage(literal(playerName + "s arrow adaptation level is " + level));
                                            return 0;
                                        })
                                ))
                        )

                        //mahoraga_reforged adaptation set(Player)(Integer)
                        .then(Commands.literal("set").then(Commands.argument("player", EntityArgument.player())
                                .then(Commands.argument("level", IntegerArgumentType.integer(0, 5))

                                        //mahoraga_reforged adaptation set(Player)(Integer) arrow
                                        .then(Commands.literal("arrow").executes(command -> {
                                            Player player = EntityArgument.getPlayer(command, "player");
                                            String playerName = player.getName().getString();
                                            int level = IntegerArgumentType.getInteger(command, "level");

                                            switch(level) {
                                                case 0 -> getCapability(player).arrowadapt = 0;
                                                case 1 -> getCapability(player).arrowadapt = 600;
                                                case 2 -> getCapability(player).arrowadapt = 3600;
                                                case 3 -> getCapability(player).arrowadapt = 12000;
                                                case 4 -> getCapability(player).arrowadapt = 48000;
                                                case 5 -> getCapability(player).arrowadapt = 120000;
                                            }

                                            command.getSource().sendSystemMessage(literal(playerName + "'s arrow adaptation set to " + level));
                                            return 0;
                                        }))
                                )))
                )

        );
    }
}
