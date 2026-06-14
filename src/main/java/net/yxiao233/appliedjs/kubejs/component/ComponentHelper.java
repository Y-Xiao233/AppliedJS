package net.yxiao233.appliedjs.kubejs.component;

import dev.latvian.mods.kubejs.recipe.component.ListRecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.kubejs.util.IntBounds;
import net.minecraft.resources.ResourceKey;
import net.yxiao233.appliedjs.AppliedJS;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class ComponentHelper {
    public static <T> ResourceKey<RecipeComponentType<?>> key(String id){
        return RecipeComponentType.key(AppliedJS.makeId(id));
    }

    public static <T> RecipeComponent<List<T>> simpleList(RecipeComponent<T> component){
        return ListRecipeComponent.create(component,true,true);
    }

    public static <T> RecipeComponent<List<T>> boundsList(RecipeComponent<T> component, int min, int max){
        return ListRecipeComponent.create(component,true,true, IntBounds.of(min,max), Optional.empty());
    }
}
