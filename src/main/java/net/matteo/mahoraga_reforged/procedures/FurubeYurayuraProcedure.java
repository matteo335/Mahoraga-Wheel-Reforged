package net.matteo.mahoraga_reforged.procedures;

import net.matteo.mahoraga_reforged.registries.ItemRegistry;
import net.matteo.mahoraga_reforged.network.Variables;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class FurubeYurayuraProcedure {

    public static void execute(Entity entity) {
        if (entity != null) {
            Object var10000 = ItemRegistry.WHEEL_HELMET.get();
            ItemStack var10001;
            if (entity instanceof LivingEntity _entGetArmor) {
                var10001 = _entGetArmor.getItemBySlot(EquipmentSlot.HEAD);
            } else {
                var10001 = ItemStack.EMPTY;
            }

            if (var10000 == var10001.getItem()) {
                if (entity instanceof ServerPlayer) {
                    ServerPlayer _player = (ServerPlayer)entity;
                    Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("mahoraga_reforged:save_me_mahoraga"));
                    AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                    if (!_ap.isDone()) {
                        for(String criteria : _ap.getRemainingCriteria()) {
                            _player.getAdvancements().award(_adv, criteria);
                        }
                    }
                }

                double _setval = 1200000.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.anviladapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.arrowadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.badrespawnadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.cactusadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.crammingadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.dragonbreathadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.drownadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.dryoutadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.explosionadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.falladapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.fallingblockadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.fallingstaladapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.fireballadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.fireworkadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.flyintowalladapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.freezeadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericswordadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericpickadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericshoveladapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.generichoeadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericaxeadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericitemadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.genericadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.generickilladapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.hotflooradapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.infireadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.inwalladapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.indirectmagicadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.lavaadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                _setval = (double)1200000.0F;
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.lightningadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.magicadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.mobattackadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.mobattnoaggroadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.mobprojectileadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.onfireadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.outofworldadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.outsideborderadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.playerattackadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.playerexplosionadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.sonicboomadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.stalagmiteadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.starveadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.stingadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.sweetberryadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.thornsadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.thrownadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.tridentadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.unattributedfireballadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });

                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.witheradapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.witherskulladapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.shieldadaptSPEC = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.armouradaptSPEC = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.potionDEFadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.potionOFFENCEadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.enchantAdaptSPEC = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.handassaultadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newadaptblock = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
                entity.getCapability(Variables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                    capability.newdarkadapt = 1200000.0F;
                    capability.syncPlayerVariables(entity);
                });
            }

        }
    }
}