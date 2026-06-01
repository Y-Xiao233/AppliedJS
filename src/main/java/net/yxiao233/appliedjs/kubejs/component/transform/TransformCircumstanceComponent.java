package net.yxiao233.appliedjs.kubejs.component.transform;

import appeng.recipes.transform.TransformCircumstance;
import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;

public record TransformCircumstanceComponent(RecipeComponentType<?> type) implements RecipeComponent<TransformCircumstance> {
    public static final RecipeComponentType<TransformCircumstance> SINGLE = ComponentHelper.simpleType("transform_circumstance", TransformCircumstanceComponent::new);
    @Override
    public Codec<TransformCircumstance> codec() {
        return TransformCircumstance.CODEC;
    }

    @Override
    public TypeInfo typeInfo() {
        return TypeInfo.of(TransformCircumstance.class);
    }
}
