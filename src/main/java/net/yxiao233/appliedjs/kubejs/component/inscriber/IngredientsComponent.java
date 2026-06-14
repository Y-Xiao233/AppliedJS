package net.yxiao233.appliedjs.kubejs.component.inscriber;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Ingredient;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;
import org.jspecify.annotations.NonNull;

import java.util.Optional;

public record IngredientsComponent(ResourceKey<RecipeComponentType<?>> type) implements RecipeComponent<IngredientsComponent.Ingredients> {
    public static final IngredientsComponent SINGLE = new IngredientsComponent(ComponentHelper.key("inscriber_ingredients"));

    @Override
    public @NonNull Codec<Ingredients> codec() {
        return Ingredients.CODEC;
    }

    @Override
    public @NonNull TypeInfo typeInfo() {
        return TypeInfo.of(Ingredients.class);
    }

    public record Ingredients(Optional<Ingredient> top, Ingredient middle, Optional<Ingredient> bottom) {
        public static final Codec<Ingredients> CODEC = RecordCodecBuilder.create(builder -> builder.group(
                        Ingredient.CODEC.optionalFieldOf("top")
                                .forGetter(Ingredients::top),
                        Ingredient.CODEC.fieldOf("middle")
                                .forGetter(Ingredients::middle),
                        Ingredient.CODEC.optionalFieldOf("bottom")
                                .forGetter(Ingredients::bottom))
                .apply(builder, Ingredients::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, Ingredients> STREAM_CODEC = StreamCodec.composite(
                Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
                Ingredients::top,
                Ingredient.CONTENTS_STREAM_CODEC,
                Ingredients::middle,
                Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
                Ingredients::bottom,
                Ingredients::new);
    }
}
