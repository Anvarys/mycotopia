package me.trruki.mycotopia;

import me.trruki.mycotopia.block.ModBlocks;
import me.trruki.mycotopia.block.entity.ModBlockEntities;
import me.trruki.mycotopia.components.ModComponents;
import me.trruki.mycotopia.components.ModTooltipProviders;
import me.trruki.mycotopia.item.ModItems;
import me.trruki.mycotopia.menu.ModMenuTypes;
import me.trruki.mycotopia.tags.ModTags;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Mycotopia implements ModInitializer {
	public static final String MOD_ID = "mycotopia";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.registerModBlocks();
		ModItems.registerModItems();
		ModComponents.registerModComponents();
		ModTooltipProviders.registerModTooltipProviders();
		ModMenuTypes.registerModMenuTypes();
		ModBlockEntities.registerModBlockEntities();
		ModTags.Items.registerModItemTags();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
