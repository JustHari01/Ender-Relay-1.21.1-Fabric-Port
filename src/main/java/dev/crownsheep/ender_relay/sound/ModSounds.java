package dev.crownsheep.ender_relay.sound;

import dev.crownsheep.ender_relay.EnderRelay;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent ENDER_RELAY_CHARGE = registerSoundEvent("ender_relay_charge");
    public static final SoundEvent ENDER_RELAY_LOCK = registerSoundEvent("ender_relay_lock");
    public static final SoundEvent ENDER_RELAY_TELEPORT = registerSoundEvent("ender_relay_teleport");

    private static SoundEvent registerSoundEvent(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(EnderRelay.MOD_ID, name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void registerSounds() {
        EnderRelay.LOGGER.info("Registering Sounds for " + EnderRelay.MOD_ID);
    }
}
