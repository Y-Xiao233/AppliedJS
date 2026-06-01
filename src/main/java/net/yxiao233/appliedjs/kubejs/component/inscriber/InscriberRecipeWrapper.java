package net.yxiao233.appliedjs.kubejs.component.inscriber;

import appeng.recipes.handlers.InscriberProcessType;
import net.minecraft.world.item.crafting.Ingredient;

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

    public static Ingredient empty(){
        return Ingredient.EMPTY;
    }

    public static IngredientsComponent.Ingredients inputs(Ingredient top, Ingredient middle, Ingredient bottom){
        return new IngredientsComponent.Ingredients(top,middle,bottom);
    }
}
