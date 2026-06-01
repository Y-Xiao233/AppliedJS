package net.yxiao233.appliedjs.kubejs.schema;

import appeng.recipes.entropy.EntropyMode;
import appeng.recipes.entropy.EntropyRecipe;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.yxiao233.appliedjs.kubejs.component.entropy.EntropyModeComponent;
import net.yxiao233.appliedjs.kubejs.component.entropy.InputComponent;
import net.yxiao233.appliedjs.kubejs.component.entropy.OutputComponent;

public interface EntropySchema {
    RecipeKey<EntropyMode> MODE = EntropyModeComponent.SINGLE.inputKey("mode");
    RecipeKey<EntropyRecipe.Input> INPUT = InputComponent.SINGLE.inputKey("input");
    RecipeKey<EntropyRecipe.Output> OUTPUT = OutputComponent.SINGLE.outputKey("output");
    RecipeSchema SCHEMA = new RecipeSchema(MODE, OUTPUT, INPUT);
}
