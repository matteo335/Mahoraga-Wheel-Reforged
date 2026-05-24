package net.matteo.mahoraga_reforged.command;

import net.matteo.mahoraga_reforged.procedures.WeaknessdeclaredProcedure;

import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

@EventBusSubscriber
public class MahoragaWeaknessCommand {

    @SubscribeEvent
    public static void registerCommand(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("whatIsMahoragasWeakness").executes((arguments) -> {
            Level world = (arguments.getSource()).getUnsidedLevel();
            Entity entity = (arguments.getSource()).getEntity();

            if (entity == null && world instanceof ServerLevel _servLevel) entity = FakePlayerFactory.getMinecraft(_servLevel);

            WeaknessdeclaredProcedure.execute(entity);
            return 0;
        }));
    }
}
