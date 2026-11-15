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

package ru.yurannnzzz.mcitemstats;

import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import ru.yurannnzzz.mcitemstats.proxy.CommonProxy;

@Mod(
        modid = MCItemStatsMod.MODID,
        acceptableRemoteVersions = "*",
        useMetadata = true
)
public class MCItemStatsMod
{
    public static final String MODID = "mcitemstats";

    @SidedProxy(clientSide = "ru.yurannnzzz.mcitemstats.proxy.ClientProxy", serverSide = "ru.yurannnzzz.mcitemstats.proxy.CommonProxy")
    public static CommonProxy proxy;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }

    @EventHandler
    public void init(FMLInitializationEvent event)
    {
        proxy.init(event);
    }
}
