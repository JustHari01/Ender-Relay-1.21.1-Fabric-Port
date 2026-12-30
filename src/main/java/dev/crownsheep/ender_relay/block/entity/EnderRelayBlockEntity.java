package dev.crownsheep.ender_relay.block.entity;

import dev.crownsheep.ender_relay.block.custom.EnderRelayBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.ticks.ContainerSingleItem;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.Optional;

import static dev.crownsheep.ender_relay.block.custom.EnderRelayBlock.*;

public class EnderRelayBlockEntity extends BlockEntity implements ContainerSingleItem {
    public static final Item FUEL_ITEM = Items.END_CRYSTAL;
    public static final String LODESTONE_POS_TAG = "LodestonePos";
    public static final String ITEM_TAG = "Item";

    @Nullable
    private BlockPos lodestonePos;
    private boolean outputCompass = false;

    private final NonNullList<ItemStack> items = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);

    public EnderRelayBlockEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.ENDER_RELAY_BLOCK_ENTITY, pPos, pBlockState);
    }

    @Override
    public void loadAdditional(CompoundTag nbt, net.minecraft.core.HolderLookup.Provider provider) {
        super.loadAdditional(nbt, provider);
        lodestonePos = NbtUtils.readBlockPos(nbt, LODESTONE_POS_TAG).orElse(null);
        outputCompass = lodestonePos == null && nbt.getBoolean("OutputCompass");
        items.set(0, ItemStack.parseOptional(provider, nbt.getCompound(ITEM_TAG)));
    }

    @Override
    protected void saveAdditional(CompoundTag nbt, net.minecraft.core.HolderLookup.Provider provider) {
        super.saveAdditional(nbt, provider);
        if (this.lodestonePos != null) {
            nbt.put(LODESTONE_POS_TAG, NbtUtils.writeBlockPos(this.lodestonePos));
        } else if (this.outputCompass) {
            nbt.putBoolean("OutputCompass", true);
        }

        if (!this.getTheItem().isEmpty()) {
            nbt.put(ITEM_TAG, this.getTheItem().save(provider));
        }

    }

    private void tick(Level level, BlockPos pos, BlockState state) {
        if (level.isClientSide) return;

        boolean linked = false;

        if (hasLodestonePosition()) {
            if (lodestoneExists(level, pos)) {
                Optional<Vec3> optional = findStandUpPosition(EntityType.PLAYER, level, lodestonePos);
                linked = optional.isPresent();
            } else {
                lodestonePos = null;
                outputCompass = true;
                setChanged();
            }
        }

        EnderRelayBlock.setBlockState(level, state, LINKED, pos, null, linked);
    }

    public static void checkConnectionTick(Level pLevel, BlockPos pPos, BlockState pState, EnderRelayBlockEntity enderRelayBlockEntity) {
        enderRelayBlockEntity.tick(pLevel, pPos, pState);
    }

    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public boolean hasLodestonePosition() {
        return getLodestonePosition() != null;
    }

    public boolean shouldOutputCompass() {
        return outputCompass;
    }

    public BlockPos getLodestonePosition() {
        return lodestonePos;
    }

    public void setLodestonePosition(@Nullable BlockPos pos) {
        this.lodestonePos = pos;
        outputCompass = false;
        setChanged();

        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    @Override
    public ItemStack getTheItem() { return items.get(0); }

    @Override
    public void setTheItem(ItemStack stack) {
        if (stack.isEmpty()) removeItem(0, 1);
        else setItem(0, stack);
    }

    public boolean addFuel() {
        if (!isCharged()) {
            setItem(0, FUEL_ITEM.getDefaultInstance());
            return true;
        }

        return false;
    }

    public boolean isCharged() {
        return this.getTheItem().is(FUEL_ITEM);
    }

    public boolean removeFuel() {
//        if (!isEmpty()) {
        removeItem(0, 1);
        return true;
//        }

//        return false;
    }

    @Override
    public ItemStack getItem(int slot) {
        return this.items.get(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        ItemStack itemStack = Objects.requireNonNullElse(this.items.get(slot), ItemStack.EMPTY);
        this.items.set(slot, ItemStack.EMPTY);
        if (!itemStack.isEmpty() && this.level != null) {
            EnderRelayBlock.setBlockState(getLevel(), getBlockState(), CHARGED, getBlockPos(), null, false);
            setChanged();
        }
        return itemStack;
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (stack.is(FUEL_ITEM) && this.level != null) {
            this.items.set(slot, stack);
            EnderRelayBlock.tryCharge(level, getBlockPos(), getBlockState());
            setChanged(level, getBlockPos(), getBlockState());
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public boolean canPlaceItem(int index, ItemStack stack) {
        return stack.is(FUEL_ITEM) && this.getItem(index).isEmpty();
    }

    @Override
    public boolean canTakeItem(Container pTarget, int pIndex, ItemStack pStack) {
        return false;
    }
}