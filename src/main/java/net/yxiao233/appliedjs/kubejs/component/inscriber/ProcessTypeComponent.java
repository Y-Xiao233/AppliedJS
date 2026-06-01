package net.yxiao233.appliedjs.kubejs.component.inscriber;

import appeng.recipes.handlers.InscriberProcessType;
import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;

public record ProcessTypeComponent(RecipeComponentType<?> type) implements RecipeComponent<InscriberProcessType> {
    public static final RecipeComponentType<InscriberProcessType> SINGLE = ComponentHelper.simpleType("inscriber_process_type", ProcessTypeComponent::new);
    private static final Codec<InscriberProcessType> CODEC = Codec.stringResolver((mode) -> {
        return switch (mode) {
            case INSCRIBE -> "inscribe";
            case PRESS -> "press";
        };
    }, (mode) -> {
        return mode.equals("press") ? InscriberProcessType.PRESS : InscriberProcessType.INSCRIBE;
    });
    @Override
    public Codec<InscriberProcessType> codec() {
        return CODEC;
    }

    @Override
    public TypeInfo typeInfo() {
        return TypeInfo.of(InscriberProcessType.class);
    }
}
