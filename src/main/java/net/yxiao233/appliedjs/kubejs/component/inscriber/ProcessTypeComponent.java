package net.yxiao233.appliedjs.kubejs.component.inscriber;

import appeng.recipes.handlers.InscriberProcessType;
import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.resources.ResourceKey;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;
import org.jspecify.annotations.NonNull;

public record ProcessTypeComponent(ResourceKey<RecipeComponentType<?>> type) implements RecipeComponent<InscriberProcessType> {
    public static final ProcessTypeComponent SINGLE = new ProcessTypeComponent(ComponentHelper.key("inscriber_process_type"));
    private static final Codec<InscriberProcessType> CODEC = Codec.stringResolver((mode) -> {
        return switch (mode) {
            case INSCRIBE -> "inscribe";
            case PRESS -> "press";
        };
    }, (mode) -> {
        return mode.equals("press") ? InscriberProcessType.PRESS : InscriberProcessType.INSCRIBE;
    });
    @Override
    public @NonNull Codec<InscriberProcessType> codec() {
        return CODEC;
    }

    @Override
    public @NonNull TypeInfo typeInfo() {
        return TypeInfo.of(InscriberProcessType.class);
    }
}
