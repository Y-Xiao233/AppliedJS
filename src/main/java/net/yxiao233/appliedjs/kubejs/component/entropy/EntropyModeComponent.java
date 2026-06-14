package net.yxiao233.appliedjs.kubejs.component.entropy;

import appeng.recipes.entropy.EntropyMode;
import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.resources.ResourceKey;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;
import org.jspecify.annotations.NonNull;

public record EntropyModeComponent(ResourceKey<RecipeComponentType<?>> type) implements RecipeComponent<EntropyMode> {
    public static final EntropyModeComponent SINGLE = new EntropyModeComponent(ComponentHelper.key("entropy_mode"));
    @Override
    public @NonNull Codec<EntropyMode> codec() {
        return EntropyMode.CODEC;
    }

    @Override
    public @NonNull TypeInfo typeInfo() {
        return TypeInfo.of(EntropyMode.class);
    }
}
