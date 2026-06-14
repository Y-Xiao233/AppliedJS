package net.yxiao233.appliedjs.kubejs.component.entropy;

import appeng.recipes.entropy.EntropyMode;
import appeng.recipes.entropy.EntropyRecipe;
import appeng.recipes.entropy.PropertyValueMatcher;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.yxiao233.appliedjs.utils.KubeUtil;

import java.util.*;
import java.util.function.Supplier;

public class EntropyRecipeWrapper {
    public static final EntropyMode HEAT = EntropyMode.HEAT;
    public static final EntropyMode COOL = EntropyMode.COOL;
    public static EntropyMode mode(Object o){
        return switch (o){
            case EntropyMode mode -> mode;
            case String s when s.equals("heat") -> EntropyMode.HEAT;
            case String s when s.equals("cool") -> EntropyMode.COOL;
            default -> throw new UnsupportedOperationException("Type Unknown");
        };
    }

    public static EntropyRecipeWrapper.EntropyContentBuilder createWithBlock(Object o){
        return EntropyContentBuilder.createBlock(KubeUtil.getBlockFromObject(o));
    }

    public static EntropyRecipeWrapper.EntropyContentBuilder createWithFluid(Object o){
        return EntropyContentBuilder.createFluid(KubeUtil.getFluidFromObject(o));
    }

    public static class EntropyContentBuilder{
        Map<String, PropertyValueMatcher> blockProperties = new HashMap<>();
        Map<String, PropertyValueMatcher> fluidProperties = new HashMap<>();
        Map<String, String> outputBlockProperties = new HashMap<>();
        Map<String, String> outputFluidProperties = new HashMap<>();
        boolean keepBlockProperties = true;
        boolean keepFluidProperties = true;
        List<ItemStackTemplate> drops = new ArrayList<>();
        Supplier<Block> block;
        Supplier<Fluid> fluid;
        public EntropyContentBuilder(Supplier<Block> block, Supplier<Fluid> fluid){
            this.block = block;
            this.fluid = fluid;
        }

        public static EntropyContentBuilder createBlock(Supplier<Block> block){
            return new EntropyContentBuilder(block,null);
        }

        public static EntropyContentBuilder createFluid(Supplier<Fluid> fluid){
            return new EntropyContentBuilder(null,fluid);
        }

        public void setBlock(Supplier<Block> block) {
            this.block = block;
        }

        public void setFluid(Supplier<Fluid> fluid) {
            this.fluid = fluid;
        }

        public EntropyContentBuilder putBlockProperties(String key, PropertyValueMatcher matcher){
            blockProperties.put(key,matcher);
            return this;
        }

        public EntropyContentBuilder putFluidProperties(String key, PropertyValueMatcher matcher){
            fluidProperties.put(key,matcher);
            return this;
        }

        public EntropyContentBuilder putBlockOutputProperties(String key, String value){
            outputBlockProperties.put(key,value);
            return this;
        }

        public EntropyContentBuilder putFluidOutputProperties(String key, String value){
            outputFluidProperties.put(key,value);
            return this;
        }

        public EntropyRecipe.Input buildAsInput(){
            Optional<EntropyRecipe.BlockInput> blockInput = this.block == null ? Optional.empty() : Optional.of(new EntropyRecipe.BlockInput(block.get(),blockProperties));
            Optional<EntropyRecipe.FluidInput> fluidInput = this.fluid == null ? Optional.empty() : Optional.of(new EntropyRecipe.FluidInput(fluid.get(),fluidProperties));
            return new EntropyRecipe.Input(blockInput,fluidInput);
        }

        public EntropyRecipe.Output buildAsOutput(){
            Optional<EntropyRecipe.BlockOutput> blockOutput = this.block == null ? Optional.empty() : Optional.of(new EntropyRecipe.BlockOutput(block.get(),keepBlockProperties,outputBlockProperties));
            Optional<EntropyRecipe.FluidOutput> fluidOutput = this.fluid == null ? Optional.empty() : Optional.of(new EntropyRecipe.FluidOutput(fluid.get(),keepFluidProperties,outputFluidProperties));
            return new EntropyRecipe.Output(blockOutput,fluidOutput,drops);
        }
    }
}
