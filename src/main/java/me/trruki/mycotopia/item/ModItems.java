package me.trruki.mycotopia.item;

import me.trruki.mycotopia.Mycotopia;
import me.trruki.mycotopia.block.ModBlocks;
import me.trruki.mycotopia.components.ModComponents;
import me.trruki.mycotopia.components.SporeData;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {
    public static final Item BASIC_SUBSTRATE = registerItem("basic_substrate", Item::new);
    public static final Item EMPTY_SPORES_CONTAINER = registerItem("empty_spores_container", Item::new);
    public static final Item FILLED_SPORES_CONTAINER = registerItem("filled_spores_container", properties -> new Item(properties
            .component(ModComponents.SPORE_DATA, SporeData.EMPTY)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Mycotopia.id(name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Mycotopia.id(name)))));
    }

    public static void registerModItems() {
        Mycotopia.LOGGER.info("Registering Mod Items for " + Mycotopia.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(BASIC_SUBSTRATE);
            output.accept(EMPTY_SPORES_CONTAINER);
            output.accept(FILLED_SPORES_CONTAINER);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
            output.accept(ModBlocks.SPORE_EXTRACTOR);
        });
    }
}
