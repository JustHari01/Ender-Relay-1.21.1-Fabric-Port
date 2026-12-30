package dev.crownsheep.ender_relay.block;

import dev.crownsheep.ender_relay.EnderRelay;
import dev.crownsheep.ender_relay.block.custom.EnderRelayBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {

    public static final Block ENDER_RELAY = registerBlock("ender_relay",
            new EnderRelayBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RESPAWN_ANCHOR)
                    .lightLevel((blockState) -> blockState.getValue(EnderRelayBlock.CHARGED) ?
                            (blockState.getValue(EnderRelayBlock.LINKED) ? 15 : 7) : 0)), true);


    private static Block registerBlock(String name, Block block, boolean registerItem) {
        if (registerItem)
            registerBlockItem(name, block);
        return Registry.register(BuiltInRegistries.BLOCK, ResourceLocation.fromNamespaceAndPath(EnderRelay.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(EnderRelay.MOD_ID, name),
                new BlockItem(block, new Item.Properties()));
    }

    public static void registerBlocks() {
        EnderRelay.LOGGER.info("Registering ModBlocks for " + EnderRelay.MOD_ID);
    }
}