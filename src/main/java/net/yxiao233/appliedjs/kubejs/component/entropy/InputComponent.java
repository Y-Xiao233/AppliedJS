package net.yxiao233.appliedjs.kubejs.component.entropy;

import appeng.recipes.entropy.EntropyRecipe;
import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.resources.ResourceKey;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;
import org.jspecify.annotations.NonNull;

public record InputComponent(ResourceKey<RecipeComponentType<?>> type) implements RecipeComponent<EntropyRecipe.Input> {
    public static final InputComponent SINGLE = new InputComponent(ComponentHelper.key("entropy_input"));
    @Override
    public @NonNull Codec<EntropyRecipe.Input> codec() {
        return EntropyRecipe.Input.CODEC;
    }

    @Override
    public @NonNull TypeInfo typeInfo() {
        return TypeInfo.of(EntropyRecipe.Input.class);
    }
}
