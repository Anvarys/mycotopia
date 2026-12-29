package me.trruki.mycotopia.block.entity;

import me.trruki.mycotopia.block.SporeExtractorBlock;
import me.trruki.mycotopia.components.ModComponents;
import me.trruki.mycotopia.components.SporeData;
import me.trruki.mycotopia.item.ModItems;
import me.trruki.mycotopia.menu.SporeExtractorMenu;
import me.trruki.mycotopia.tags.ModTags;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

public class SporeExtractorBlockEntity extends BlockEntity implements ExtendedMenuProvider<BlockPos>, ImplementedInventory {
    public final NonNullList<ItemStack> inventory = NonNullList.withSize(4, ItemStack.EMPTY);

    private static final int INPUT_FUNGI_SLOT = 0;
    private static final int INPUT_EMPTY_SPORE_CONTAINER_SLOT = 1;
    private static final int INPUT_SUBSTRATE_SLOT = 2;
    private static final int OUTPUT_SLOT = 3;

    private final ContainerData data;
    private int progress = 0;
    private int maxProgress = 3600;

    public SporeExtractorBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.SPORE_EXTRACTOR_BE, worldPosition, blockState);

        this.data = new ContainerData() {
            @Override
            public int get(int dataId) {
                return switch (dataId) {
                    case 0 -> SporeExtractorBlockEntity.this.progress;
                    case 1 -> SporeExtractorBlockEntity.this.maxProgress;
                    default -> 0;
                };
            }

            @Override
            public void set(int dataId, int value) {
                switch (dataId) {
                    case 0: SporeExtractorBlockEntity.this.progress = value;
                    case 1: SporeExtractorBlockEntity.this.maxProgress = value;
                }
            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return inventory;
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("spore_extractor.progress", progress);
        output.putInt("spore_extractor.max_progress", maxProgress);

        ContainerHelper.saveAllItems(output, inventory);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        progress = input.getIntOr("spore_extractor.progress", 0);
        maxProgress = input.getIntOr("spore_extractor.max_progress", 3600);

        ContainerHelper.loadAllItems(input, inventory);
    }

    public void drops() {
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    public BlockPos getScreenOpeningData(ServerPlayer serverPlayer) {
        return this.worldPosition;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.mycotopia.spore_extractor");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new SporeExtractorMenu(containerId, inventory, this, this.data);
    }

    public void serverTick(ServerLevel level, BlockPos pos, BlockState state) {
        if (hasRecipe()) {
            increaseProgress();
            level.setBlockAndUpdate(pos, state.setValue(SporeExtractorBlock.LIT, true));
            setChanged(level, pos, state);

            if (hasCraftingFinished()) {
                craftItem();
                resetProgress();
            }
        } else {
            resetProgress();
            level.setBlockAndUpdate(pos, state.setValue(SporeExtractorBlock.LIT, false));
        }
    }

    private boolean hasRecipe() {
        boolean hasSubstrate = inventory.get(INPUT_SUBSTRATE_SLOT).is(ModTags.Items.SUBSTRATES);
        boolean hasEmptySporesContainer = inventory.get(INPUT_EMPTY_SPORE_CONTAINER_SLOT).is(ModItems.EMPTY_SPORE_CONTAINER);
        boolean hasFungi = inventory.get(INPUT_FUNGI_SLOT).is(ModTags.Items.MUSHROOMS);
        boolean canInsert = isOutputSlotReceivable(getRecipeResult());

        return hasSubstrate && hasEmptySporesContainer && hasFungi && canInsert;
    }

    private void craftItem() {
        ItemStack output = getRecipeResult();

        changeItemCount(INPUT_FUNGI_SLOT, -1);
        changeItemCount(INPUT_SUBSTRATE_SLOT, -1);
        changeItemCount(INPUT_EMPTY_SPORE_CONTAINER_SLOT, -1);

        inventory.set(OUTPUT_SLOT, output.copyWithCount(inventory.get(OUTPUT_SLOT).count() + output.count()));
    }

    private ItemStack getRecipeResult() {
        ItemStack inputFungi = inventory.get(INPUT_FUNGI_SLOT);
        ItemStack result = new ItemStack(ModItems.FILLED_SPORE_CONTAINER);
        result.set(ModComponents.SPORE_DATA, new SporeData(inputFungi.getItem(), 0));
        return result;
    }

    private boolean isOutputSlotReceivable(ItemStack output) {
        return inventory.get(OUTPUT_SLOT).isEmpty() ||
                inventory.get(OUTPUT_SLOT).count() < inventory.get(OUTPUT_SLOT).getMaxStackSize() &&
                inventory.get(OUTPUT_SLOT).is(output.getItem());
    }

    private void increaseProgress() {
        progress++;
    }

    private boolean hasCraftingFinished() {
        return progress >= maxProgress;
    }

    private void resetProgress() {
        progress = 0;
    }

    private void changeItemCount(int slot, int deltaCount) {
        inventory.set(slot, inventory.get(slot).copyWithCount(inventory.get(slot).count() + deltaCount));
    }


    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        assert level != null;
        if(!level.isClientSide()) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
        }
    }
}
