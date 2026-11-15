/*
 * Copyright (C) 2022-2026 YuRaNnNzZZ
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program.  If not, see <https://gnu.org>.
 *
 */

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
