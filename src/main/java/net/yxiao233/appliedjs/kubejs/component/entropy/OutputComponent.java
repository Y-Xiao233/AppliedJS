package net.yxiao233.appliedjs.kubejs.component.entropy;

import appeng.recipes.entropy.EntropyRecipe;
import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;

public record OutputComponent(RecipeComponentType<?> type) implements RecipeComponent<EntropyRecipe.Output> {
    public static final RecipeComponentType<EntropyRecipe.Output> SINGLE = ComponentHelper.simpleType("entropy_output", OutputComponent::new);

    @Override
    public Codec<EntropyRecipe.Output> codec() {
        return EntropyRecipe.Output.CODEC;
    }

    @Override
    public TypeInfo typeInfo() {
        return TypeInfo.of(EntropyRecipe.Output.class);
    }
}
