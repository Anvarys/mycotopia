package me.trruki.mycotopia.menu;

import me.trruki.mycotopia.Mycotopia;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.inventory.Hotbar;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;

public class SporeExtractorScreen extends AbstractContainerScreen<SporeExtractorMenu> {
    private static final Identifier GUI_TEXTURE =
            Mycotopia.id("textures/gui/spore_extractor/spore_extractor_gui.png");
    private static final Identifier ARROW_TEXTURE =
            Mycotopia.id("textures/gui/spore_extractor/arrow_progress.png");

    private static final int SLOT_COVER_COLOR = 0xff8b8b8b;

    public SporeExtractorScreen(SporeExtractorMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);

        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        graphics.blit(GuiPipeline.TEXTURED, GUI_TEXTURE, x, y, 0, 0,
                imageWidth, imageHeight, 256, 256);

        renderProgressArrow(graphics, x, y);
        renderProgressPercentage(graphics, x, y);
        removeSlotPlaceholders(graphics, x, y);
    }

    private void renderProgressArrow(GuiGraphicsExtractor guiGraphics, int x, int y) {
        if(menu.isCrafting()) {
            guiGraphics.blit(GuiPipeline.TEXTURED, ARROW_TEXTURE,
                    x + 69, y + 35,
                    0, 0,
                    menu.getScaledArrowProgress(), 16,
                    32, 16);
        }
    }

    private void renderProgressPercentage(GuiGraphicsExtractor guiGraphics, int x, int y) {
        if(menu.isCrafting()) {
            guiGraphics.centeredText(this.font, "%d%%".formatted(menu.getPercentageProgress()), x + 85, y + 56, 0xFFFFFFFF);
        }
    }

    private void removeSlotPlaceholders(GuiGraphicsExtractor guiGraphics, int x, int y) {
        for (Slot slot : menu.slots) {
            if (slot.container instanceof Inventory) continue;
            if (slot.container instanceof Hotbar) continue;
            if (!slot.hasItem()) continue;

            int slotX = x + slot.x;
            int slotY = y + slot.y;
            guiGraphics.fill(slotX, slotY, slotX + 16, slotY + 16, SLOT_COVER_COLOR);
        }
    }
}