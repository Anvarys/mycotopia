package me.trruki.mycotopia.tags;

import me.trruki.mycotopia.Mycotopia;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> SUBSTRATES = createTag("substrates");
        public static final TagKey<Item> MUSHROOMS = createTag("mushrooms");

        private static TagKey<Item> createTag(String name) {
            return TagKey.create(Registries.ITEM, Mycotopia.id(name));
        }

        public static void registerModItemTags() {}
    }
}
