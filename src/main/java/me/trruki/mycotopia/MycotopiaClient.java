package me.trruki.mycotopia;

import me.trruki.mycotopia.menu.ModMenuTypes;
import me.trruki.mycotopia.menu.SporeExtractorScreen;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;

public class MycotopiaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register(
                (WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN,
                ModMenuTypes.SPORE_EXTRACTOR_MENU, SporeExtractorScreen::new);
    }
}
