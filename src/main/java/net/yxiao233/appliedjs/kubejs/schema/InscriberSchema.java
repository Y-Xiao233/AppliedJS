package net.yxiao233.appliedjs.kubejs.schema;

import appeng.recipes.handlers.InscriberProcessType;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.world.item.ItemStack;
import net.yxiao233.appliedjs.kubejs.component.inscriber.IngredientsComponent;
import net.yxiao233.appliedjs.kubejs.component.inscriber.ProcessTypeComponent;

public interface InscriberSchema {
    RecipeKey<IngredientsComponent.Ingredients> INPUT = IngredientsComponent.SINGLE.inputKey("ingredients");
    RecipeKey<InscriberProcessType> MODE = ProcessTypeComponent.SINGLE.inputKey("mode");
    RecipeKey<ItemStack> OUTPUT = ItemStackComponent.ITEM_STACK.outputKey("result");
    RecipeSchema SCHEMA = new RecipeSchema(MODE, OUTPUT, INPUT);
}
