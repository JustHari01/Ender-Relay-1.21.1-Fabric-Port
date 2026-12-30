package dev.crownsheep.ender_relay.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CompassItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;


public class LodestoneCompassUtils {
    public static BlockPos getLodestonePosition(ItemStack stack) {
        var tracker = stack.get(net.minecraft.core.component.DataComponents.LODESTONE_TRACKER);
        return tracker == null ? null : tracker.target().filter(p -> p.dimension() == Level.END).map(GlobalPos::pos).orElse(null);
    }

    public static boolean isEndLodestoneCompass(ItemStack stack) {
        return stack.is(Items.COMPASS) && getLodestonePosition(stack) != null;
    }
}
