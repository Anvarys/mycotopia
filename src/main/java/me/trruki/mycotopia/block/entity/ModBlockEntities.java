package me.trruki.mycotopia.block.entity;

import me.trruki.mycotopia.Mycotopia;
import me.trruki.mycotopia.block.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {
    public static final BlockEntityType<SporeExtractorBlockEntity> SPORE_EXTRACTOR_BE =
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Mycotopia.id("spore_extractor_be"),
                    FabricBlockEntityTypeBuilder.create(SporeExtractorBlockEntity::new, ModBlocks.SPORE_EXTRACTOR).build());

    public static void registerModBlockEntities() {
        Mycotopia.LOGGER.info("Registering Block Entities for " + Mycotopia.MOD_ID);
    }
}
