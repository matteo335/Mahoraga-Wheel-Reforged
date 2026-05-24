package net.matteo.mahoraga_reforged.registries;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class SoundRegister {
    public static final DeferredRegister<SoundEvent> REGISTRY;
    public static final RegistryObject<SoundEvent> WHEELTURN;

    static {
        REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, "mahoraga_reforged");
        WHEELTURN = REGISTRY.register("wheelturn", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("mahoraga_reforged", "wheelturn")));
    }
}
