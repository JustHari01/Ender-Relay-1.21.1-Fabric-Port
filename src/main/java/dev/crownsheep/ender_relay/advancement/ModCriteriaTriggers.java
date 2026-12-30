package dev.crownsheep.ender_relay.advancement;

import dev.crownsheep.ender_relay.EnderRelay;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.resources.ResourceLocation;

import static net.minecraft.advancements.CriteriaTriggers.register;


public class ModCriteriaTriggers {
    public static final PlayerTrigger USE_ENDER_RELAY = net.minecraft.core.Registry.register(
            net.minecraft.core.registries.BuiltInRegistries.TRIGGER_TYPES,
            ResourceLocation.fromNamespaceAndPath(EnderRelay.MOD_ID, "use_ender_relay"), new PlayerTrigger());

    public static void registerCriteriaTriggers() {
        EnderRelay.LOGGER.info("Registering ModCriteria for " + EnderRelay.MOD_ID);
    }
}