package net.yxiao233.appliedjs.kubejs;

import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.event.EventGroupRegistry;
import dev.latvian.mods.kubejs.event.EventHandler;
import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchemaRegistry;
import dev.latvian.mods.kubejs.script.BindingRegistry;
import net.yxiao233.appliedjs.kubejs.component.entropy.EntropyRecipeWrapper;
import net.yxiao233.appliedjs.kubejs.component.inscriber.InscriberRecipeWrapper;
import net.yxiao233.appliedjs.kubejs.component.transform.TransformRecipeWrapper;
import net.yxiao233.appliedjs.kubejs.event.UpgradesEventJS;
import net.yxiao233.appliedjs.kubejs.schema.ChargeSchema;
import net.yxiao233.appliedjs.kubejs.schema.EntropySchema;
import net.yxiao233.appliedjs.kubejs.schema.InscriberSchema;
import net.yxiao233.appliedjs.kubejs.schema.TransformSchema;

public class ModKubePlugin implements KubeJSPlugin {
    public static EventGroup GROUP = EventGroup.of("AE2Events");
    public static EventHandler UPGRADES = ModKubePlugin.GROUP.startup("upgrades", () -> UpgradesEventJS.class);
    @Override
    public void registerEvents(EventGroupRegistry registry) {
        registry.register(GROUP);
    }

    @Override
    public void registerBindings(BindingRegistry bindings) {
        bindings.add("EntropyRecipe", EntropyRecipeWrapper.class);
        bindings.add("InscriberRecipe", InscriberRecipeWrapper.class);
        bindings.add("TransformRecipe", TransformRecipeWrapper.class);
    }

    @Override
    public void registerRecipeSchemas(RecipeSchemaRegistry registry) {
        registry.namespace("ae2")
                .register("entropy", EntropySchema.SCHEMA)
                .register("charger", ChargeSchema.SCHEMA)
                .register("inscriber", InscriberSchema.SCHEMA)
                .register("transform", TransformSchema.SCHEMA);
    }
}
