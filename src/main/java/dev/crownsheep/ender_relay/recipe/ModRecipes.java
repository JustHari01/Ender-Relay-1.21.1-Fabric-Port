package dev.crownsheep.ender_relay.recipe;

import dev.crownsheep.ender_relay.EnderRelay;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;

public class ModRecipes {

    public static final RecipeSerializer<EnderRelayRecipe> ENDER_RELAY_SERIALIZER =
            Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, ResourceLocation.fromNamespaceAndPath(EnderRelay.MOD_ID, "crafting_ender_relay"),
                    new SimpleCraftingRecipeSerializer<>(EnderRelayRecipe::new));

    public static void registerRecipes() {
        EnderRelay.LOGGER.info("Registering ModRecipes for " + EnderRelay.MOD_ID);
    }
}

