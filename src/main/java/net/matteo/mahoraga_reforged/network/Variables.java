package net.matteo.mahoraga_reforged.network;

import net.matteo.mahoraga_reforged.MahoragaReforged;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.Objects;
import java.util.function.Supplier;

@EventBusSubscriber(
        bus = Bus.MOD
)
public class Variables {
    public static final Capability<PlayerVariables> PLAYER_VARIABLES_CAPABILITY = CapabilityManager.get(new CapabilityToken<PlayerVariables>() {
    });

    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        MahoragaReforged.addNetworkMessage(SavedDataSyncMessage.class, SavedDataSyncMessage::buffer, SavedDataSyncMessage::new, SavedDataSyncMessage::handler);
        MahoragaReforged.addNetworkMessage(PlayerVariablesSyncMessage.class, PlayerVariablesSyncMessage::buffer, PlayerVariablesSyncMessage::new, PlayerVariablesSyncMessage::handler);
    }

    @SubscribeEvent
    public static void init(RegisterCapabilitiesEvent event) {
        event.register(PlayerVariables.class);
    }

    @EventBusSubscriber
    public static class EventBusVariableHandlers {
        @SubscribeEvent
        public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                (event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())).syncPlayerVariables(event.getEntity());
            }

        }

        @SubscribeEvent
        public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).syncPlayerVariables(event.getEntity());
            }

        }

        @SubscribeEvent
        public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()).syncPlayerVariables(event.getEntity());
            }

        }

        @SubscribeEvent
        public static void clonePlayer(PlayerEvent.Clone event) {
            event.getOriginal().revive();
            PlayerVariables original = event.getOriginal().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables());
            PlayerVariables clone = event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables());
            clone.acquiredimmunity = original.acquiredimmunity;
            clone.searchtext = original.searchtext;
            clone.searchtarget = original.searchtarget;
            clone.anviladapt = original.anviladapt;
            clone.arrowadapt = original.arrowadapt;
            clone.badrespawnadapt = original.badrespawnadapt;
            clone.cactusadapt = original.cactusadapt;
            clone.crammingadapt = original.crammingadapt;
            clone.dragonbreathadapt = original.dragonbreathadapt;
            clone.drownadapt = original.drownadapt;
            clone.dryoutadapt = original.dryoutadapt;
            clone.explosionadapt = original.explosionadapt;
            clone.falladapt = original.falladapt;
            clone.fallingblockadapt = original.fallingblockadapt;
            clone.fallingstaladapt = original.fallingstaladapt;
            clone.fireballadapt = original.fireballadapt;
            clone.fireworkadapt = original.fireworkadapt;
            clone.flyintowalladapt = original.flyintowalladapt;
            clone.freezeadapt = original.freezeadapt;
            clone.genericswordadapt = original.genericswordadapt;
            clone.genericpickadapt = original.genericpickadapt;
            clone.genericshoveladapt = original.genericshoveladapt;
            clone.generichoeadapt = original.generichoeadapt;
            clone.genericaxeadapt = original.genericaxeadapt;
            clone.genericitemadapt = original.genericitemadapt;
            clone.genericmobadaptstg5 = original.genericmobadaptstg5;
            clone.genericadapt = original.genericadapt;
            clone.generickilladapt = original.generickilladapt;
            clone.hotflooradapt = original.hotflooradapt;
            clone.infireadapt = original.infireadapt;
            clone.inwalladapt = original.inwalladapt;
            clone.indirectmagicadapt = original.indirectmagicadapt;
            clone.lavaadapt = original.lavaadapt;
            clone.lightningadapt = original.lightningadapt;
            clone.magicadapt = original.magicadapt;
            clone.mobattackadapt = original.mobattackadapt;
            clone.mobattnoaggroadapt = original.mobattnoaggroadapt;
            clone.mobprojectileadapt = original.mobprojectileadapt;
            clone.onfireadapt = original.onfireadapt;
            clone.outofworldadapt = original.outofworldadapt;
            clone.outsideborderadapt = original.outsideborderadapt;
            clone.playerattackadapt = original.playerattackadapt;
            clone.playerexplosionadapt = original.playerexplosionadapt;
            clone.sonicboomadapt = original.sonicboomadapt;
            clone.stalagmiteadapt = original.stalagmiteadapt;
            clone.starveadapt = original.starveadapt;
            clone.stingadapt = original.stingadapt;
            clone.sweetberryadapt = original.sweetberryadapt;
            clone.thornsadapt = original.thornsadapt;
            clone.thrownadapt = original.thrownadapt;
            clone.tridentadapt = original.tridentadapt;
            clone.unattributedfireballadapt = original.unattributedfireballadapt;
            clone.witheradapt = original.witheradapt;
            clone.witherskulladapt = original.witherskulladapt;
            clone.shieldadaptSPEC = original.shieldadaptSPEC;
            clone.armouradaptSPEC = original.armouradaptSPEC;
            clone.enchantAdaptSPEC = original.enchantAdaptSPEC;
            clone.potionDEFadapt = original.potionDEFadapt;
            clone.potionOFFENCEadapt = original.potionOFFENCEadapt;
            clone.handassaultadapt = original.handassaultadapt;
            clone.assaultadaptedlist = original.assaultadaptedlist;
            clone.AdvancedAssaultAdaptlist = original.AdvancedAssaultAdaptlist;
            clone.toggleAdaptBlocks = original.toggleAdaptBlocks;
            clone.toggleAdaptUnarmed = original.toggleAdaptUnarmed;
            clone.L0customadapt = original.L0customadapt;
            clone.L1customadapt = original.L1customadapt;
            clone.L2customadapt = original.L2customadapt;
            clone.L3customadapt = original.L3customadapt;
            clone.L4customadapt = original.L4customadapt;
            clone.L5customadapt = original.L5customadapt;
            clone.newdarkadapt = original.newdarkadapt;
            if (!event.isWasDeath()) {
                clone.accumulatedDamageAdapt = original.accumulatedDamageAdapt;
                clone.newadaptblock = original.newadaptblock;
            }

        }

        @SubscribeEvent
        public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                SavedData mapdata = MapVariables.get(event.getEntity().level());
                SavedData worlddata = WorldVariables.get(event.getEntity().level());
                if (mapdata != null) {
                    MahoragaReforged.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new SavedDataSyncMessage(0, mapdata));
                }

                if (worlddata != null) {
                    MahoragaReforged.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new SavedDataSyncMessage(1, worlddata));
                }
            }

        }

        @SubscribeEvent
        public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                SavedData worlddata = WorldVariables.get(event.getEntity().level());
                if (worlddata != null) {
                    MahoragaReforged.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new SavedDataSyncMessage(1, worlddata));
                }
            }

        }
    }

    public static class WorldVariables extends SavedData {
        public static final String DATA_NAME = "mahoraga_reforged_worldvariables";
        static WorldVariables clientSide = new WorldVariables();

        public static WorldVariables load(CompoundTag tag) {
            WorldVariables data = new WorldVariables();
            data.read(tag);
            return data;
        }

        public void read(CompoundTag nbt) {
        }

        public CompoundTag save(CompoundTag nbt) {
            return nbt;
        }

        public void syncData(LevelAccessor world) {
            this.setDirty();
            if (world instanceof Level level) {
                if (!level.isClientSide()) {
                    SimpleChannel var10000 = MahoragaReforged.PACKET_HANDLER;
                    PacketDistributor var10001 = PacketDistributor.DIMENSION;
                    Objects.requireNonNull(level);
                    var10000.send(var10001.with(level::dimension), new SavedDataSyncMessage(1, this));
                }
            }

        }

        public static WorldVariables get(LevelAccessor world) {
            if (world instanceof ServerLevel level) {
                return (WorldVariables)level.getDataStorage().computeIfAbsent(WorldVariables::load, WorldVariables::new, "mahoraga_reforged_worldvariables");
            } else {
                return clientSide;
            }
        }
    }

    public static class MapVariables extends SavedData {
        public static final String DATA_NAME = "mahoraga_reforged_mapvariables";
        public double delayAdaptations = 0.0F;
        static MapVariables clientSide = new MapVariables();

        public static MapVariables load(CompoundTag tag) {
            MapVariables data = new MapVariables();
            data.read(tag);
            return data;
        }

        public void read(CompoundTag nbt) {
            this.delayAdaptations = nbt.getDouble("delayAdaptations");
        }

        public CompoundTag save(CompoundTag nbt) {
            nbt.putDouble("delayAdaptations", this.delayAdaptations);
            return nbt;
        }

        public void syncData(LevelAccessor world) {
            this.setDirty();
            if (world instanceof Level && !world.isClientSide()) {
                MahoragaReforged.PACKET_HANDLER.send(PacketDistributor.ALL.noArg(), new SavedDataSyncMessage(0, this));
            }

        }

        public static MapVariables get(LevelAccessor world) {
            if (world instanceof ServerLevelAccessor serverLevelAcc) {
                return serverLevelAcc.getLevel().getServer().getLevel(Level.OVERWORLD).getDataStorage().computeIfAbsent(MapVariables::load, MapVariables::new, "mahoraga_reforged_mapvariables");
            } else {
                return clientSide;
            }
        }
    }

    public static class SavedDataSyncMessage {
        private final int type;
        private SavedData data;

        public SavedDataSyncMessage(FriendlyByteBuf buffer) {
            this.type = buffer.readInt();
            CompoundTag nbt = buffer.readNbt();
            if (nbt != null) {
                this.data = (this.type == 0 ? new MapVariables() : new WorldVariables());
                if (this.data instanceof MapVariables mapVariables) {
                    mapVariables.read(nbt);
                } else if (this.data instanceof WorldVariables worldVariables) {
                    worldVariables.read(nbt);
                }
            }

        }

        public SavedDataSyncMessage(int type, SavedData data) {
            this.type = type;
            this.data = data;
        }

        public static void buffer(SavedDataSyncMessage message, FriendlyByteBuf buffer) {
            buffer.writeInt(message.type);
            if (message.data != null) {
                buffer.writeNbt(message.data.save(new CompoundTag()));
            }
        }

        public static void handler(SavedDataSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
            NetworkEvent.Context context = contextSupplier.get();
            context.enqueueWork(() -> {
                if (!context.getDirection().getReceptionSide().isServer() && message.data != null) {
                    if (message.type == 0) {
                        MapVariables.clientSide = (MapVariables)message.data;
                    } else {
                        WorldVariables.clientSide = (WorldVariables)message.data;
                    }
                }

            });
            context.setPacketHandled(true);
        }
    }

    @EventBusSubscriber
    private static class PlayerVariablesProvider implements ICapabilitySerializable<Tag> {
        private final PlayerVariables playerVariables = new PlayerVariables();
        private final LazyOptional<PlayerVariables> instance = LazyOptional.of(() -> this.playerVariables);

        @SubscribeEvent
        public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
            if (event.getObject() instanceof Player && !(event.getObject() instanceof FakePlayer)) {
                event.addCapability(new ResourceLocation("mahoraga_reforged", "player_variables"), new PlayerVariablesProvider());
            }

        }

        public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
            return cap == PLAYER_VARIABLES_CAPABILITY ? this.instance.cast() : LazyOptional.empty();
        }

        public Tag serializeNBT() {
            return this.playerVariables.writeNBT();
        }

        public void deserializeNBT(Tag nbt) {
            this.playerVariables.readNBT(nbt);
        }
    }

    /// WHAT THE FUCK IS THIS MCREATOR CODE
    public static class PlayerVariables {
        public String acquiredimmunity = "\"\"";
        public String searchtext = "\"\"";
        public String searchtarget = "\"\"";
        public double anviladapt = 0.0F;
        public double arrowadapt = 0.0F;
        public double badrespawnadapt = 0.0F;
        public double cactusadapt = 0.0F;
        public double crammingadapt = 0.0F;
        public double dragonbreathadapt = 0.0F;
        public double drownadapt = 0.0F;
        public double dryoutadapt = 0.0F;
        public double explosionadapt = 0.0F;
        public double falladapt = 0.0F;
        public double fallingblockadapt = 0.0F;
        public double fallingstaladapt = 0.0F;
        public double fireballadapt = 0.0F;
        public double fireworkadapt = 0.0F;
        public double flyintowalladapt = 0.0F;
        public double freezeadapt = 0.0F;
        public double genericswordadapt = 0.0F;
        public double genericpickadapt = 0.0F;
        public double genericshoveladapt = 0.0F;
        public double generichoeadapt = 0.0F;
        public double genericaxeadapt = 0.0F;
        public double genericitemadapt = 0.0F;
        public String genericmobadaptstg5 = "\"\"";
        public double genericadapt = 0.0F;
        public double generickilladapt = 0.0F;
        public double hotflooradapt = 0.0F;
        public double infireadapt = 0.0F;
        public double inwalladapt = 0.0F;
        public double indirectmagicadapt = 0.0F;
        public double lavaadapt = 0.0F;
        public double lightningadapt = 0.0F;
        public double magicadapt = 0.0F;
        public double mobattackadapt = 0.0F;
        public double mobattnoaggroadapt = 0.0F;
        public double mobprojectileadapt = 0.0F;
        public double onfireadapt = 0.0F;
        public double outofworldadapt = 0.0F;
        public double outsideborderadapt = 0.0F;
        public double playerattackadapt = 0.0F;
        public double playerexplosionadapt = 0.0F;
        public double sonicboomadapt = 0.0F;
        public double stalagmiteadapt = 0.0F;
        public double starveadapt = 0.0F;
        public double stingadapt = 0.0F;
        public double sweetberryadapt = 0.0F;
        public double thornsadapt = 0.0F;
        public double thrownadapt = 0.0F;
        public double tridentadapt = 0.0F;
        public double unattributedfireballadapt = 0.0F;
        public double witheradapt = 0.0F;
        public double witherskulladapt = 0.0F;
        public double shieldadaptSPEC = 0.0F;
        public double armouradaptSPEC = 0.0F;
        public double enchantAdaptSPEC = 0.0F;
        public double potionDEFadapt = 0.0F;
        public double potionOFFENCEadapt = 0.0F;
        public double handassaultadapt = 0.0F;
        public String assaultadaptedlist = "\"\"";
        public double accumulatedDamageAdapt = 0.0F;
        public String AdvancedAssaultAdaptlist = "\"\"";
        public double newadaptblock = 0.0F;
        public boolean toggleAdaptBlocks = true;
        public boolean toggleAdaptUnarmed = true;
        public String L0customadapt = "\"\"";
        public String L1customadapt = "\"\"";
        public String L2customadapt = "\"\"";
        public String L3customadapt = "\"\"";
        public String L4customadapt = "\"\"";
        public String L5customadapt = "\"\"";
        public double newdarkadapt = 0.0F;

        public void syncPlayerVariables(Entity entity) {
            if (entity instanceof ServerPlayer serverPlayer) {
                MahoragaReforged.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new PlayerVariablesSyncMessage(this));
            }

        }

        public Tag writeNBT() {
            CompoundTag nbt = new CompoundTag();
            nbt.putString("acquiredimmunity", this.acquiredimmunity);
            nbt.putString("searchtext", this.searchtext);
            nbt.putString("searchtarget", this.searchtarget);
            nbt.putDouble("anviladapt", this.anviladapt);
            nbt.putDouble("arrowadapt", this.arrowadapt);
            nbt.putDouble("badrespawnadapt", this.badrespawnadapt);
            nbt.putDouble("cactusadapt", this.cactusadapt);
            nbt.putDouble("crammingadapt", this.crammingadapt);
            nbt.putDouble("dragonbreathadapt", this.dragonbreathadapt);
            nbt.putDouble("drownadapt", this.drownadapt);
            nbt.putDouble("dryoutadapt", this.dryoutadapt);
            nbt.putDouble("explosionadapt", this.explosionadapt);
            nbt.putDouble("falladapt", this.falladapt);
            nbt.putDouble("fallingblockadapt", this.fallingblockadapt);
            nbt.putDouble("fallingstaladapt", this.fallingstaladapt);
            nbt.putDouble("fireballadapt", this.fireballadapt);
            nbt.putDouble("fireworkadapt", this.fireworkadapt);
            nbt.putDouble("flyintowalladapt", this.flyintowalladapt);
            nbt.putDouble("freezeadapt", this.freezeadapt);
            nbt.putDouble("genericswordadapt", this.genericswordadapt);
            nbt.putDouble("genericpickadapt", this.genericpickadapt);
            nbt.putDouble("genericshoveladapt", this.genericshoveladapt);
            nbt.putDouble("generichoeadapt", this.generichoeadapt);
            nbt.putDouble("genericaxeadapt", this.genericaxeadapt);
            nbt.putDouble("genericitemadapt", this.genericitemadapt);
            nbt.putString("genericmobadaptstg5", this.genericmobadaptstg5);
            nbt.putDouble("genericadapt", this.genericadapt);
            nbt.putDouble("generickilladapt", this.generickilladapt);
            nbt.putDouble("hotflooradapt", this.hotflooradapt);
            nbt.putDouble("infireadapt", this.infireadapt);
            nbt.putDouble("inwalladapt", this.inwalladapt);
            nbt.putDouble("indirectmagicadapt", this.indirectmagicadapt);
            nbt.putDouble("lavaadapt", this.lavaadapt);
            nbt.putDouble("lightningadapt", this.lightningadapt);
            nbt.putDouble("magicadapt", this.magicadapt);
            nbt.putDouble("mobattackadapt", this.mobattackadapt);
            nbt.putDouble("mobattnoaggroadapt", this.mobattnoaggroadapt);
            nbt.putDouble("mobprojectileadapt", this.mobprojectileadapt);
            nbt.putDouble("onfireadapt", this.onfireadapt);
            nbt.putDouble("outofworldadapt", this.outofworldadapt);
            nbt.putDouble("outsideborderadapt", this.outsideborderadapt);
            nbt.putDouble("playerattackadapt", this.playerattackadapt);
            nbt.putDouble("playerexplosionadapt", this.playerexplosionadapt);
            nbt.putDouble("sonicboomadapt", this.sonicboomadapt);
            nbt.putDouble("stalagmiteadapt", this.stalagmiteadapt);
            nbt.putDouble("starveadapt", this.starveadapt);
            nbt.putDouble("stingadapt", this.stingadapt);
            nbt.putDouble("sweetberryadapt", this.sweetberryadapt);
            nbt.putDouble("thornsadapt", this.thornsadapt);
            nbt.putDouble("thrownadapt", this.thrownadapt);
            nbt.putDouble("tridentadapt", this.tridentadapt);
            nbt.putDouble("unattributedfireballadapt", this.unattributedfireballadapt);
            nbt.putDouble("witheradapt", this.witheradapt);
            nbt.putDouble("witherskulladapt", this.witherskulladapt);
            nbt.putDouble("shieldadaptSPEC", this.shieldadaptSPEC);
            nbt.putDouble("armouradaptSPEC", this.armouradaptSPEC);
            nbt.putDouble("enchantAdaptSPEC", this.enchantAdaptSPEC);
            nbt.putDouble("potionDEFadapt", this.potionDEFadapt);
            nbt.putDouble("potionOFFENCEadapt", this.potionOFFENCEadapt);
            nbt.putDouble("handassaultadapt", this.handassaultadapt);
            nbt.putString("assaultadaptedlist", this.assaultadaptedlist);
            nbt.putDouble("accumulatedDamageAdapt", this.accumulatedDamageAdapt);
            nbt.putString("AdvancedAssaultAdaptlist", this.AdvancedAssaultAdaptlist);
            nbt.putDouble("newadaptblock", this.newadaptblock);
            nbt.putBoolean("toggleAdaptBlocks", this.toggleAdaptBlocks);
            nbt.putBoolean("toggleAdaptUnarmed", this.toggleAdaptUnarmed);
            nbt.putString("L0customadapt", this.L0customadapt);
            nbt.putString("L1customadapt", this.L1customadapt);
            nbt.putString("L2customadapt", this.L2customadapt);
            nbt.putString("L3customadapt", this.L3customadapt);
            nbt.putString("L4customadapt", this.L4customadapt);
            nbt.putString("L5customadapt", this.L5customadapt);
            nbt.putDouble("newdarkadapt", this.newdarkadapt);
            return nbt;
        }

        public void readNBT(Tag tag) {
            CompoundTag nbt = (CompoundTag)tag;
            this.acquiredimmunity = nbt.getString("acquiredimmunity");
            this.searchtext = nbt.getString("searchtext");
            this.searchtarget = nbt.getString("searchtarget");
            this.anviladapt = nbt.getDouble("anviladapt");
            this.arrowadapt = nbt.getDouble("arrowadapt");
            this.badrespawnadapt = nbt.getDouble("badrespawnadapt");
            this.cactusadapt = nbt.getDouble("cactusadapt");
            this.crammingadapt = nbt.getDouble("crammingadapt");
            this.dragonbreathadapt = nbt.getDouble("dragonbreathadapt");
            this.drownadapt = nbt.getDouble("drownadapt");
            this.dryoutadapt = nbt.getDouble("dryoutadapt");
            this.explosionadapt = nbt.getDouble("explosionadapt");
            this.falladapt = nbt.getDouble("falladapt");
            this.fallingblockadapt = nbt.getDouble("fallingblockadapt");
            this.fallingstaladapt = nbt.getDouble("fallingstaladapt");
            this.fireballadapt = nbt.getDouble("fireballadapt");
            this.fireworkadapt = nbt.getDouble("fireworkadapt");
            this.flyintowalladapt = nbt.getDouble("flyintowalladapt");
            this.freezeadapt = nbt.getDouble("freezeadapt");
            this.genericswordadapt = nbt.getDouble("genericswordadapt");
            this.genericpickadapt = nbt.getDouble("genericpickadapt");
            this.genericshoveladapt = nbt.getDouble("genericshoveladapt");
            this.generichoeadapt = nbt.getDouble("generichoeadapt");
            this.genericaxeadapt = nbt.getDouble("genericaxeadapt");
            this.genericitemadapt = nbt.getDouble("genericitemadapt");
            this.genericmobadaptstg5 = nbt.getString("genericmobadaptstg5");
            this.genericadapt = nbt.getDouble("genericadapt");
            this.generickilladapt = nbt.getDouble("generickilladapt");
            this.hotflooradapt = nbt.getDouble("hotflooradapt");
            this.infireadapt = nbt.getDouble("infireadapt");
            this.inwalladapt = nbt.getDouble("inwalladapt");
            this.indirectmagicadapt = nbt.getDouble("indirectmagicadapt");
            this.lavaadapt = nbt.getDouble("lavaadapt");
            this.lightningadapt = nbt.getDouble("lightningadapt");
            this.magicadapt = nbt.getDouble("magicadapt");
            this.mobattackadapt = nbt.getDouble("mobattackadapt");
            this.mobattnoaggroadapt = nbt.getDouble("mobattnoaggroadapt");
            this.mobprojectileadapt = nbt.getDouble("mobprojectileadapt");
            this.onfireadapt = nbt.getDouble("onfireadapt");
            this.outofworldadapt = nbt.getDouble("outofworldadapt");
            this.outsideborderadapt = nbt.getDouble("outsideborderadapt");
            this.playerattackadapt = nbt.getDouble("playerattackadapt");
            this.playerexplosionadapt = nbt.getDouble("playerexplosionadapt");
            this.sonicboomadapt = nbt.getDouble("sonicboomadapt");
            this.stalagmiteadapt = nbt.getDouble("stalagmiteadapt");
            this.starveadapt = nbt.getDouble("starveadapt");
            this.stingadapt = nbt.getDouble("stingadapt");
            this.sweetberryadapt = nbt.getDouble("sweetberryadapt");
            this.thornsadapt = nbt.getDouble("thornsadapt");
            this.thrownadapt = nbt.getDouble("thrownadapt");
            this.tridentadapt = nbt.getDouble("tridentadapt");
            this.unattributedfireballadapt = nbt.getDouble("unattributedfireballadapt");
            this.witheradapt = nbt.getDouble("witheradapt");
            this.witherskulladapt = nbt.getDouble("witherskulladapt");
            this.shieldadaptSPEC = nbt.getDouble("shieldadaptSPEC");
            this.armouradaptSPEC = nbt.getDouble("armouradaptSPEC");
            this.enchantAdaptSPEC = nbt.getDouble("enchantAdaptSPEC");
            this.potionDEFadapt = nbt.getDouble("potionDEFadapt");
            this.potionOFFENCEadapt = nbt.getDouble("potionOFFENCEadapt");
            this.handassaultadapt = nbt.getDouble("handassaultadapt");
            this.assaultadaptedlist = nbt.getString("assaultadaptedlist");
            this.accumulatedDamageAdapt = nbt.getDouble("accumulatedDamageAdapt");
            this.AdvancedAssaultAdaptlist = nbt.getString("AdvancedAssaultAdaptlist");
            this.newadaptblock = nbt.getDouble("newadaptblock");
            this.toggleAdaptBlocks = nbt.getBoolean("toggleAdaptBlocks");
            this.toggleAdaptUnarmed = nbt.getBoolean("toggleAdaptUnarmed");
            this.L0customadapt = nbt.getString("L0customadapt");
            this.L1customadapt = nbt.getString("L1customadapt");
            this.L2customadapt = nbt.getString("L2customadapt");
            this.L3customadapt = nbt.getString("L3customadapt");
            this.L4customadapt = nbt.getString("L4customadapt");
            this.L5customadapt = nbt.getString("L5customadapt");
            this.newdarkadapt = nbt.getDouble("newdarkadapt");
        }
    }

    public static class PlayerVariablesSyncMessage {
        private final PlayerVariables data;

        public PlayerVariablesSyncMessage(FriendlyByteBuf buffer) {
            this.data = new PlayerVariables();
            this.data.readNBT(buffer.readNbt());
        }

        public PlayerVariablesSyncMessage(PlayerVariables data) {
            this.data = data;
        }

        public static void buffer(PlayerVariablesSyncMessage message, FriendlyByteBuf buffer) {
            buffer.writeNbt((CompoundTag)message.data.writeNBT());
        }

        public static void handler(PlayerVariablesSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
            NetworkEvent.Context context = contextSupplier.get();
            context.enqueueWork(() -> {
                if (!context.getDirection().getReceptionSide().isServer()) {
                    PlayerVariables variables = Minecraft.getInstance().player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables());
                    variables.acquiredimmunity = message.data.acquiredimmunity;
                    variables.searchtext = message.data.searchtext;
                    variables.searchtarget = message.data.searchtarget;
                    variables.anviladapt = message.data.anviladapt;
                    variables.arrowadapt = message.data.arrowadapt;
                    variables.badrespawnadapt = message.data.badrespawnadapt;
                    variables.cactusadapt = message.data.cactusadapt;
                    variables.crammingadapt = message.data.crammingadapt;
                    variables.dragonbreathadapt = message.data.dragonbreathadapt;
                    variables.drownadapt = message.data.drownadapt;
                    variables.dryoutadapt = message.data.dryoutadapt;
                    variables.explosionadapt = message.data.explosionadapt;
                    variables.falladapt = message.data.falladapt;
                    variables.fallingblockadapt = message.data.fallingblockadapt;
                    variables.fallingstaladapt = message.data.fallingstaladapt;
                    variables.fireballadapt = message.data.fireballadapt;
                    variables.fireworkadapt = message.data.fireworkadapt;
                    variables.flyintowalladapt = message.data.flyintowalladapt;
                    variables.freezeadapt = message.data.freezeadapt;
                    variables.genericswordadapt = message.data.genericswordadapt;
                    variables.genericpickadapt = message.data.genericpickadapt;
                    variables.genericshoveladapt = message.data.genericshoveladapt;
                    variables.generichoeadapt = message.data.generichoeadapt;
                    variables.genericaxeadapt = message.data.genericaxeadapt;
                    variables.genericitemadapt = message.data.genericitemadapt;
                    variables.genericmobadaptstg5 = message.data.genericmobadaptstg5;
                    variables.genericadapt = message.data.genericadapt;
                    variables.generickilladapt = message.data.generickilladapt;
                    variables.hotflooradapt = message.data.hotflooradapt;
                    variables.infireadapt = message.data.infireadapt;
                    variables.inwalladapt = message.data.inwalladapt;
                    variables.indirectmagicadapt = message.data.indirectmagicadapt;
                    variables.lavaadapt = message.data.lavaadapt;
                    variables.lightningadapt = message.data.lightningadapt;
                    variables.magicadapt = message.data.magicadapt;
                    variables.mobattackadapt = message.data.mobattackadapt;
                    variables.mobattnoaggroadapt = message.data.mobattnoaggroadapt;
                    variables.mobprojectileadapt = message.data.mobprojectileadapt;
                    variables.onfireadapt = message.data.onfireadapt;
                    variables.outofworldadapt = message.data.outofworldadapt;
                    variables.outsideborderadapt = message.data.outsideborderadapt;
                    variables.playerattackadapt = message.data.playerattackadapt;
                    variables.playerexplosionadapt = message.data.playerexplosionadapt;
                    variables.sonicboomadapt = message.data.sonicboomadapt;
                    variables.stalagmiteadapt = message.data.stalagmiteadapt;
                    variables.starveadapt = message.data.starveadapt;
                    variables.stingadapt = message.data.stingadapt;
                    variables.sweetberryadapt = message.data.sweetberryadapt;
                    variables.thornsadapt = message.data.thornsadapt;
                    variables.thrownadapt = message.data.thrownadapt;
                    variables.tridentadapt = message.data.tridentadapt;
                    variables.unattributedfireballadapt = message.data.unattributedfireballadapt;
                    variables.witheradapt = message.data.witheradapt;
                    variables.witherskulladapt = message.data.witherskulladapt;
                    variables.shieldadaptSPEC = message.data.shieldadaptSPEC;
                    variables.armouradaptSPEC = message.data.armouradaptSPEC;
                    variables.enchantAdaptSPEC = message.data.enchantAdaptSPEC;
                    variables.potionDEFadapt = message.data.potionDEFadapt;
                    variables.potionOFFENCEadapt = message.data.potionOFFENCEadapt;
                    variables.handassaultadapt = message.data.handassaultadapt;
                    variables.assaultadaptedlist = message.data.assaultadaptedlist;
                    variables.accumulatedDamageAdapt = message.data.accumulatedDamageAdapt;
                    variables.AdvancedAssaultAdaptlist = message.data.AdvancedAssaultAdaptlist;
                    variables.newadaptblock = message.data.newadaptblock;
                    variables.toggleAdaptBlocks = message.data.toggleAdaptBlocks;
                    variables.toggleAdaptUnarmed = message.data.toggleAdaptUnarmed;
                    variables.L0customadapt = message.data.L0customadapt;
                    variables.L1customadapt = message.data.L1customadapt;
                    variables.L2customadapt = message.data.L2customadapt;
                    variables.L3customadapt = message.data.L3customadapt;
                    variables.L4customadapt = message.data.L4customadapt;
                    variables.L5customadapt = message.data.L5customadapt;
                    variables.newdarkadapt = message.data.newdarkadapt;
                }

            });
            context.setPacketHandled(true);
        }
    }
}