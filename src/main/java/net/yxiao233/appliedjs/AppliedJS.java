package net.yxiao233.appliedjs;

import appeng.api.upgrades.Upgrades;
import com.mojang.logging.LogUtils;
import dev.latvian.mods.kubejs.script.ScriptType;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.yxiao233.appliedjs.kubejs.ModKubePlugin;
import net.yxiao233.appliedjs.kubejs.event.UpgradesEventJS;
import org.slf4j.Logger;

@Mod(AppliedJS.MODID)
public class AppliedJS {
    public static final String MODID = "appliedjs";
    private static final Logger LOGGER = LogUtils.getLogger();
    public AppliedJS(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
    }

    public void commonSetup(FMLCommonSetupEvent event) {
        ModKubePlugin.UPGRADES.post(ScriptType.STARTUP,UpgradesEventJS.INSTANCE);
        UpgradesEventJS.installedMap.forEach((machine, info) ->{
            Upgrades.add(info.getKey().get(),machine.get(),info.getValue());
        });
    }

    public static ResourceLocation makeId(String path){
        return ResourceLocation.fromNamespaceAndPath(MODID,path);
    }
}
