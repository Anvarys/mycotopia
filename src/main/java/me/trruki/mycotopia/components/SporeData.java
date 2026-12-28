package me.trruki.mycotopia.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.function.Consumer;

public record SporeData(Item source, int id) implements TooltipProvider {
    public static final SporeData EMPTY = new SporeData(Items.AIR, 0);

    public static final Codec<SporeData> CODEC = RecordCodecBuilder.create(i -> i.group(
            BuiltInRegistries.ITEM.byNameCodec().fieldOf("source").forGetter(SporeData::source),
            Codec.INT.fieldOf("id").forGetter(SporeData::id)
            ).apply(i, SporeData::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, SporeData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.registry(Registries.ITEM), SporeData::source,
            ByteBufCodecs.INT, SporeData::id,
            SporeData::new);

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> tooltip, TooltipFlag flag, DataComponentGetter components) {
        tooltip.accept(Component.empty());
        if (id == 0) {
            tooltip.accept(Component.translatable("item.spores.tooltip.id").append(": ").withColor(TextColor.GRAY).append(Component.translatable("item.spores.tooltip.id.unidentified").withColor(TextColor.YELLOW)));
        } else {
            tooltip.accept(Component.translatable("item.spores.tooltip.id").append(": ").withColor(TextColor.GRAY).append(Component.literal(String.format("%08X", id)).withColor(TextColor.GREEN)));
        }
        tooltip.accept(Component.translatable("item.spores.tooltip.source").append(": ").withColor(TextColor.GRAY).append(source.getDefaultInstance().getHoverName().copy().withStyle(Style.EMPTY.withColor(TextColor.WHITE))));
    }
}
