package net.yxiao233.appliedjs.kubejs.component.entropy;

import appeng.recipes.entropy.EntropyRecipe;
import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.resources.ResourceKey;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;
import org.jspecify.annotations.NonNull;

public record OutputComponent(ResourceKey<RecipeComponentType<?>> type) implements RecipeComponent<EntropyRecipe.Output> {
    public static final OutputComponent SINGLE = new OutputComponent(ComponentHelper.key("entropy_output"));

    @Override
    public @NonNull Codec<EntropyRecipe.Output> codec() {
        return EntropyRecipe.Output.CODEC;
    }

    @Override
    public @NonNull TypeInfo typeInfo() {
        return TypeInfo.of(EntropyRecipe.Output.class);
    }
}
