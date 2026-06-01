package net.yxiao233.appliedjs.kubejs.schema;

import appeng.recipes.transform.TransformCircumstance;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.IngredientComponent;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.yxiao233.appliedjs.kubejs.component.ComponentHelper;
import net.yxiao233.appliedjs.kubejs.component.transform.TransformCircumstanceComponent;

import java.util.List;

public interface TransformSchema {
    RecipeKey<List<Ingredient>> INPUTS = ComponentHelper.simpleList(new IngredientComponent(IngredientComponent.OPTIONAL_INGREDIENT,Ingredient.CODEC,true)).inputKey("ingredients");
    RecipeKey<ItemStack> OUTPUT = ItemStackComponent.ITEM_STACK.outputKey("result");
    RecipeKey<TransformCircumstance> CIRCUMSTANCE = TransformCircumstanceComponent.SINGLE.inputKey("circumstance");
    RecipeSchema SCHEMA = new RecipeSchema(CIRCUMSTANCE, OUTPUT, INPUTS);
}
