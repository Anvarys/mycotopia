package me.trruki.mycotopia.components;

import me.trruki.mycotopia.Mycotopia;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModComponents {
    public static final DataComponentType<SporeData> SPORE_DATA = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Mycotopia.id("spore_data"),
            DataComponentType.<SporeData>builder()
                    .persistent(SporeData.CODEC)
                    .networkSynchronized(SporeData.STREAM_CODEC)
                    .build());

    public static void registerModComponents() {
        Mycotopia.LOGGER.info("Registering Mod Components for " + Mycotopia.MOD_ID);


    }
}
