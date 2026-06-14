package net.yxiao233.appliedjs.kubejs.component.transform;

import appeng.recipes.transform.TransformCircumstance;
import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.resources.ResourceKey;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;
import org.jspecify.annotations.NonNull;

public record TransformCircumstanceComponent(ResourceKey<RecipeComponentType<?>> type) implements RecipeComponent<TransformCircumstance> {
    public static final TransformCircumstanceComponent SINGLE = new TransformCircumstanceComponent(ComponentHelper.key("transform_circumstance"));
    @Override
    public @NonNull Codec<TransformCircumstance> codec() {
        return TransformCircumstance.CODEC;
    }

    @Override
    public @NonNull TypeInfo typeInfo() {
        return TypeInfo.of(TransformCircumstance.class);
    }
}
