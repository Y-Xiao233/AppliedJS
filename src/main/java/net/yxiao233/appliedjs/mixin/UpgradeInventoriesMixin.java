package net.yxiao233.appliedjs.mixin;

import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.MachineUpgradesChanged;
import appeng.api.upgrades.UpgradeInventories;
import appeng.util.inv.AppEngInternalInventory;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.yxiao233.appliedjs.kubejs.event.UpgradesEventJS;
import net.yxiao233.appliedjs.utils.ReflectionUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.lang.reflect.InvocationTargetException;

@Mixin(UpgradeInventories.class)
public class UpgradeInventoriesMixin {
    @ModifyReturnValue(method = "forMachine", at = @At("RETURN"))
    private static IUpgradeInventory appliedjs$forMachine(IUpgradeInventory original){
        try {
            Class<?> upgradeInventoryClass = Class.forName("appeng.api.upgrades.UpgradeInventory");
            Class<?> machineUpgradeInventoryClass = Class.forName("appeng.api.upgrades.MachineUpgradeInventory");
            Item machine = ReflectionUtil.getFirstPrivateField(Item.class, original, upgradeInventoryClass);
            if(machine != null){
                ResourceLocation id = BuiltInRegistries.ITEM.getKey(machine);
                if(UpgradesEventJS.map.containsKey(id)){
                    AppEngInternalInventory inventory = (AppEngInternalInventory) original;
                    MachineUpgradesChanged changed = ReflectionUtil.getFirstPrivateField(MachineUpgradesChanged.class, original, machineUpgradeInventoryClass);
                    return (IUpgradeInventory) machineUpgradeInventoryClass.getConstructor(ItemLike.class,int.class, MachineUpgradesChanged.class).newInstance(machine,inventory.size() + UpgradesEventJS.map.get(id).get(),changed);
                }
            }
            return original;
        } catch (ClassNotFoundException | InvocationTargetException | InstantiationException | IllegalAccessException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
}
