package me.trruki.mycotopia.menu;

import me.trruki.mycotopia.Mycotopia;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {
    public static final MenuType<SporeExtractorMenu> SPORE_EXTRACTOR_MENU =
            Registry.register(BuiltInRegistries.MENU, Mycotopia.id("spore_extractor_menu"),
                    new ExtendedMenuType<>(SporeExtractorMenu::new, BlockPos.STREAM_CODEC));

    public static void registerModMenuTypes() {
        Mycotopia.LOGGER.info("Registering Menu Types for " + Mycotopia.MOD_ID);
    }
}
