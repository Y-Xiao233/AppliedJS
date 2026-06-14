package net.yxiao233.appliedjs.utils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.function.Supplier;

public class KubeUtil {
    public static Supplier<Item> getItemFromObject(Object obj){
        return switch (obj){
            case Item item -> () -> item;
            case Identifier location -> getItemFromId(location);
            case String s -> getItemFromString(s);
            case ItemStack stack -> stack::getItem;
            case ItemLike itemLike -> itemLike::asItem;
            case null -> () -> Items.AIR;
            default -> throw new UnsupportedOperationException("Type Unknown");
        };
    }

    public static Supplier<Block> getBlockFromObject(Object obj){
        return switch (obj){
            case Block block -> () -> block;
            case Identifier location -> getBlockFromId(location);
            case String s -> getBlockFromString(s);
            case BlockState state -> state::getBlock;
            case null -> () -> Blocks.AIR;
            default -> throw new UnsupportedOperationException("Type Unknown");
        };
    }

    public static Supplier<Fluid> getFluidFromObject(Object obj){
        return switch (obj){
            case Fluid fluid -> () -> fluid;
            case Identifier location -> getFluidFromId(location);
            case String s -> getFluidFromString(s);
            case FluidStack stack -> stack::getFluid;
            default -> throw new UnsupportedOperationException("Type Unknown");
        };
    }

    @SuppressWarnings("unchecked")
    public static TagKey<Fluid> getFluidTagFromObject(Object obj){
        return switch (obj){
            case TagKey<?> key when key.isFor(Registries.FLUID) -> (TagKey<Fluid>) key;
            case Identifier location  -> TagKey.create(Registries.FLUID, location);
            case String s -> TagKey.create(Registries.FLUID, getIdFromString(s));
            default -> throw new UnsupportedOperationException("Type Unknown");
        };
    }

    public static Supplier<ItemStack> getItemStackFromObject(Object obj){
        return switch (obj){
            case Item item -> () -> new ItemStack(item,1);
            case Identifier location -> () -> new ItemStack(getItemFromId(location).get(),1);
            case String s -> getItemStackFromString(s);
            case ItemStack stack -> () -> stack;
            case ItemLike itemLike -> () -> new ItemStack(itemLike.asItem(),1);
            case null -> Items.AIR::getDefaultInstance;
            default -> throw new UnsupportedOperationException("Type Unknown");
        };
    }

    public static Supplier<ItemStack> getItemStackFromString(String s){
        if(s.contains("x ")){
            String[] split = s.split("x ");
            Item item = getItemFromString(split[1]).get();
            return () -> new ItemStack(item,Integer.parseInt(split[0]));
        }
        return () -> new ItemStack(getItemFromString(s).get(),1);
    }

    public static Supplier<Item> getItemFromString(String s){
        return getItemFromId(getIdFromString(s));
    }

    public static Supplier<Block> getBlockFromString(String s){
        return getBlockFromId(getIdFromString(s));
    }
    public static Supplier<Fluid> getFluidFromString(String s){
        return getFluidFromId(getIdFromString(s));
    }

    public static Supplier<Item> getItemFromId(Identifier location){
        if(BuiltInRegistries.ITEM.containsKey(location)){
            return () -> BuiltInRegistries.ITEM.getValue(location);
        }
        return () -> Items.AIR;
    }

    public static Supplier<Block> getBlockFromId(Identifier location){
        if(BuiltInRegistries.BLOCK.containsKey(location)){
            return () -> BuiltInRegistries.BLOCK.getValue(location);
        }
        return () -> Blocks.AIR;
    }

    public static Supplier<Fluid> getFluidFromId(Identifier location){
        if(BuiltInRegistries.FLUID.containsKey(location)){
            return () -> BuiltInRegistries.FLUID.getValue(location);
        }
        return () -> Fluids.WATER;
    }

    public static Identifier getIdFromString(String s){
        String[] split = s.split(":");
        return Identifier.fromNamespaceAndPath(split[0],split[1]);
    }

    public static Identifier getIdFromObject(Object o){
        return switch (o){
            case Identifier id -> id;
            case String s -> getIdFromString(s);
            case null -> Identifier.fromNamespaceAndPath("minecraft","air");
            default -> throw new UnsupportedOperationException("Type Unknown");
        };
    }
}
