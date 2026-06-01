package net.yxiao233.appliedjs.kubejs.component.entropy;

import appeng.recipes.entropy.EntropyMode;
import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;

public record EntropyModeComponent(RecipeComponentType<?> type) implements RecipeComponent<EntropyMode> {
    public static final RecipeComponentType<EntropyMode> SINGLE = ComponentHelper.simpleType("entropy_mode",EntropyModeComponent::new);
    @Override
    public Codec<EntropyMode> codec() {
        return EntropyMode.CODEC;
    }

    @Override
    public TypeInfo typeInfo() {
        return TypeInfo.of(EntropyMode.class);
    }
}
