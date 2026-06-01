package net.yxiao233.appliedjs.kubejs.component.inscriber;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.Ingredient;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;

public record IngredientsComponent(RecipeComponentType<?> type) implements RecipeComponent<IngredientsComponent.Ingredients> {
    public static final RecipeComponentType<Ingredients> SINGLE = ComponentHelper.simpleType("inscriber_ingredients",IngredientsComponent::new);

    @Override
    public Codec<Ingredients> codec() {
        return Ingredients.CODEC;
    }

    @Override
    public TypeInfo typeInfo() {
        return TypeInfo.of(Ingredients.class);
    }

    public record Ingredients(Ingredient top, Ingredient middle, Ingredient bottom) {
        public static final Codec<Ingredients> CODEC = RecordCodecBuilder.create((builder) -> builder.group(Ingredient.CODEC.optionalFieldOf("top", Ingredient.EMPTY).forGetter(Ingredients::top), Ingredient.CODEC_NONEMPTY.fieldOf("middle").forGetter(Ingredients::middle), Ingredient.CODEC.optionalFieldOf("bottom", Ingredient.EMPTY).forGetter(Ingredients::bottom)).apply(builder, Ingredients::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, Ingredients> STREAM_CODEC;

        static {
            STREAM_CODEC = StreamCodec.composite(Ingredient.CONTENTS_STREAM_CODEC, Ingredients::top, Ingredient.CONTENTS_STREAM_CODEC, Ingredients::middle, Ingredient.CONTENTS_STREAM_CODEC, Ingredients::bottom, Ingredients::new);
        }
    }
}
