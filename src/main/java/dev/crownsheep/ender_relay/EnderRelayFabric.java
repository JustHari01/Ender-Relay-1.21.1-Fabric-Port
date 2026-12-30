package dev.crownsheep.ender_relay;

import dev.crownsheep.ender_relay.advancement.ModCriteriaTriggers;
import dev.crownsheep.ender_relay.block.ModBlocks;
import dev.crownsheep.ender_relay.block.entity.ModBlockEntities;
import dev.crownsheep.ender_relay.recipe.ModRecipes;
import dev.crownsheep.ender_relay.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.world.item.CreativeModeTabs;


public class EnderRelayFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        EnderRelay.init();

        ModBlocks.registerBlocks();
        ModBlockEntities.registerBlockEntities();
        ModSounds.registerSounds();
        ModRecipes.registerRecipes();
        ModCriteriaTriggers.registerCriteriaTriggers();
        addToCreativeTab();
    }

    private void addToCreativeTab() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register((entries) ->
                entries.accept(ModBlocks.ENDER_RELAY));
    }
}