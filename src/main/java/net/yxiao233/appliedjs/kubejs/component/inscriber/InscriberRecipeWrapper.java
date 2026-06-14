package net.yxiao233.appliedjs.kubejs.component.inscriber;

import appeng.recipes.handlers.InscriberProcessType;
import dev.latvian.mods.rhino.util.HideFromJS;
import net.minecraft.world.item.crafting.Ingredient;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.stream.Stream;

public class InscriberRecipeWrapper {
    public static final InscriberProcessType INSCRIBE = InscriberProcessType.INSCRIBE;
    public static final InscriberProcessType PRESS = InscriberProcessType.PRESS;
    public static InscriberProcessType mode(Object o){
        return switch (o){
            case InscriberProcessType mode -> mode;
            case String s when s.equals("inscribe") -> InscriberProcessType.INSCRIBE;
            case String s when s.equals("press") -> InscriberProcessType.PRESS;
            default -> throw new UnsupportedOperationException("Type Unknown");
        };
    }

    public Ingredient empty(){
        return null;
    }

    public static IngredientsComponent.Ingredients inputs(@Nullable Ingredient top, Ingredient middle, @Nullable Ingredient bottom){
        Optional<Ingredient> optTop = top == null ? Optional.empty() : Optional.of(top);
        Optional<Ingredient> optBottom = bottom == null ? Optional.empty() : Optional.of(bottom);
        return new IngredientsComponent.Ingredients(optTop,middle,optBottom);
    }

    public static IngredientsComponent.Ingredients inputs(Ingredient middle, Ingredient bottom){
        return inputs(null,middle,bottom);
    }

    public static IngredientsComponent.Ingredients inputs(Ingredient middle){
        return inputs(null,middle,null);
    }
}
