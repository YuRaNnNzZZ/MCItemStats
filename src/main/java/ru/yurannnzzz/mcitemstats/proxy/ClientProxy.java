package ru.yurannnzzz.mcitemstats.proxy;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import ru.yurannnzzz.mcitemstats.config.ModConfig;
import ru.yurannnzzz.mcitemstats.events.ItemTooltipEventHandler;

public class ClientProxy extends CommonProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        ModConfig.CONFIG.init(event.getSuggestedConfigurationFile());

        MinecraftForge.EVENT_BUS.register(ModConfig.CONFIG);
    }

    @Override
    public void init(FMLInitializationEvent event) {
        super.init(event);

        MinecraftForge.EVENT_BUS.register(new ItemTooltipEventHandler());

        if (Loader.isModLoaded("Baubles")) {
            ItemTooltipEventHandler.baublesLoaded = true;
        }
    }
}
