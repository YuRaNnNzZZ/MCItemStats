/*
 * Copyright (C) 2025-2026 YuRaNnNzZZ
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

package ru.yurannnzzz.mcitemstats.config;

import cpw.mods.fml.client.event.ConfigChangedEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.Configuration;
import ru.yurannnzzz.mcitemstats.MCItemStatsMod;

import java.io.File;

public class ModConfig {
    public static ModConfig CONFIG = new ModConfig();

    public boolean showDurability = true;
    public boolean showArmorStats = true;
    public boolean showToolStats = true;
    public boolean showFoodStats = true;
    public boolean showFoodEffects = true;
    public boolean showBaubleSlot = true;

    private static Configuration config;

    public void init(File file) {
        config = new Configuration(file);

        update(true);
    }

    private void update(boolean load) {
        if (load) config.load();

        showDurability = config.getBoolean("showDurability", Configuration.CATEGORY_GENERAL, true, "Force show durability without advanced tooltips enabled");
        showArmorStats = config.getBoolean("showArmorStats", Configuration.CATEGORY_GENERAL, true, "Show armor stats");
        showToolStats = config.getBoolean("showToolStats", Configuration.CATEGORY_GENERAL, true, "Show tool stats (break speed, level)");
        showFoodStats = config.getBoolean("showFoodStats", Configuration.CATEGORY_GENERAL, true, "Show food stats");
        showFoodEffects = config.getBoolean("showFoodEffects", Configuration.CATEGORY_GENERAL, true, "Show food effects (if food stats are enabled)");
        showBaubleSlot = config.getBoolean("showBaubleSlot", Configuration.CATEGORY_GENERAL, true, "Show Baubles slot (if installed)");

        if (config.hasChanged()) config.save();
    }

    @SubscribeEvent
    public void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.modID.equals(MCItemStatsMod.MODID)) {
            update(false);
        }
    }
}
