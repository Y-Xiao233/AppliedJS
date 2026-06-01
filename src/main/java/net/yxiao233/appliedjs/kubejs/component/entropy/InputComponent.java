package net.yxiao233.appliedjs.kubejs.component.entropy;

import appeng.recipes.entropy.EntropyRecipe;
import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;

public record InputComponent(RecipeComponentType<?> type) implements RecipeComponent<EntropyRecipe.Input> {
    public static final RecipeComponentType<EntropyRecipe.Input> SINGLE = ComponentHelper.simpleType("entropy_input",InputComponent::new);
    @Override
    public Codec<EntropyRecipe.Input> codec() {
        return EntropyRecipe.Input.CODEC;
    }

    @Override
    public TypeInfo typeInfo() {
        return TypeInfo.of(EntropyRecipe.Input.class);
    }
}
