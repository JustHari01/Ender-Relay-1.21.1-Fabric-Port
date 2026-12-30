package dev.crownsheep.ender_relay.block.entity;

import dev.crownsheep.ender_relay.EnderRelay;
import dev.crownsheep.ender_relay.block.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {
    public static final BlockEntityType<EnderRelayBlockEntity> ENDER_RELAY_BLOCK_ENTITY =
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(EnderRelay.MOD_ID, "ender_relay_block_entity"),
                    FabricBlockEntityTypeBuilder.create(EnderRelayBlockEntity::new,
                            ModBlocks.ENDER_RELAY).build());

    public static void registerBlockEntities() {
        EnderRelay.LOGGER.info("Registering Block Entities for " + EnderRelay.MOD_ID);
    }
}