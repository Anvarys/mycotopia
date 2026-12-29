package me.trruki.mycotopia.datagen;

import me.trruki.mycotopia.block.ModBlocks;
import me.trruki.mycotopia.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createHorizontallyRotatedBlock(ModBlocks.SPORE_EXTRACTOR, TexturedModel.ORIENTABLE);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.EMPTY_SPORE_CONTAINER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FILLED_SPORE_CONTAINER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BASIC_SUBSTRATE, ModelTemplates.FLAT_ITEM);
    }
}
