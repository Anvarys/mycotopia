package me.trruki.mycotopia.components;

import me.trruki.mycotopia.Mycotopia;
import net.fabricmc.fabric.api.item.v1.ItemComponentTooltipProviderRegistry;

public class ModTooltipProviders {
    public static void registerModTooltipProviders() {
        Mycotopia.LOGGER.info("Registering Mod Tooltip Providers for " + Mycotopia.MOD_ID);
        ItemComponentTooltipProviderRegistry.addLast(ModComponents.SPORE_DATA);
    }
}
