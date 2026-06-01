package net.yxiao233.appliedjs.kubejs.event;

import dev.latvian.mods.kubejs.event.KubeEvent;
import dev.latvian.mods.rhino.util.HideFromJS;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.yxiao233.appliedjs.utils.KubeUtil;
import org.apache.commons.lang3.tuple.Pair;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public class UpgradesEventJS implements KubeEvent {
    @HideFromJS
    public static UpgradesEventJS INSTANCE = new UpgradesEventJS();
    @HideFromJS
    public static final HashMap<ResourceLocation, AtomicInteger> map = new HashMap<>();
    @HideFromJS
    public static final HashMap<Supplier<Item>, Pair<Supplier<Item>, Integer>> installedMap = new HashMap<>();
    public static void addSlotSize(Object id, int delta){
        ResourceLocation location = KubeUtil.getIdFromObject(id);
        if(map.containsKey(location)){
            map.get(location).addAndGet(delta);
        }else{
            map.put(location,new AtomicInteger(delta));
        }
    }

    public static void setMaxInstalledCount(Object card, Object machine, int delta){
        installedMap.put(KubeUtil.getItemFromObject(machine), Pair.of(KubeUtil.getItemFromObject(card),delta));
    }
}
