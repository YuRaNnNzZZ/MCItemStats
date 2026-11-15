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

package ru.yurannnzzz.mcitemstats.events;

import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.*;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import ru.yurannnzzz.mcitemstats.util.BaublesUtil;

import java.util.HashMap;
import java.util.Map;

import static ru.yurannnzzz.mcitemstats.config.ModConfig.CONFIG;

@SideOnly(Side.CLIENT)
public class ItemTooltipEventHandler {
    private final Map<ItemFood, PotionEffect> potionEffectCache = new HashMap<>();
    private final Map<String, Block> toolClasses;

    public static boolean baublesLoaded = false;

    public ItemTooltipEventHandler() {
        toolClasses = new HashMap<>();
        toolClasses.put("pickaxe", Blocks.stone);
        toolClasses.put("shovel", Blocks.dirt);
        toolClasses.put("axe", Blocks.log);
        toolClasses.put("sickle", Blocks.leaves);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void handleItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.itemStack;
        if (stack == null) return;

        Item item = stack.getItem();

        if (CONFIG.showDurability && event.showAdvancedItemTooltips && stack.isItemDamaged()) {
            String origDurabilityLine = "Durability: " + (stack.getMaxDamage() - stack.getItemDamageForDisplay()) + " / " + stack.getMaxDamage();

            for (String line : event.toolTip) {
                if (line.equals(origDurabilityLine)) {
                    event.toolTip.remove(line);

                    break;
                }
            }
        }

        if (CONFIG.showArmorStats && item instanceof ItemArmor) {
            ItemArmor armor = (ItemArmor) item;

            int reduction = armor.getArmorMaterial().getDamageReductionAmount(armor.armorType);

            if (reduction > 0) {
                event.toolTip.add(EnumChatFormatting.AQUA + StatCollector.translateToLocalFormatted("gui.mcitemstats.protection", reduction));
            }
        }

        if (CONFIG.showToolStats) {
            for (String toolClass : item.getToolClasses(stack)) {
                int harvestLevel = item.getHarvestLevel(stack, toolClass);
                if (harvestLevel < 0) continue;

                event.toolTip.add(EnumChatFormatting.DARK_GREEN + StatCollector.translateToLocalFormatted("gui.mcitemstats.harvestlevel", harvestLevel, toolClass));

                if (toolClasses.containsKey(toolClass)) {
                    event.toolTip.add(EnumChatFormatting.DARK_GREEN + StatCollector.translateToLocalFormatted("gui.mcitemstats.harvestspeed", item.getDigSpeed(stack, toolClasses.get(toolClass), 0), toolClass));
                }
            }
        }

        if (item instanceof ItemFood) {
            ItemFood food = (ItemFood) item;

            if (CONFIG.showFoodStats) {
                int healAmount = food.func_150905_g(stack);
                float saturationModifier = food.func_150906_h(stack);

                if (healAmount > 0) {
                    event.toolTip.add(EnumChatFormatting.DARK_GREEN + StatCollector.translateToLocalFormatted("gui.mcitemstats.food.heal", healAmount));

                    if (saturationModifier > 0.0F) {
                        event.toolTip.add(EnumChatFormatting.GOLD + StatCollector.translateToLocalFormatted("gui.mcitemstats.food.saturation", String.format("%.1f", healAmount * saturationModifier * 2.0F)));
                    }
                }

            }

            if (CONFIG.showFoodEffects && food.potionId > 0 && food.potionEffectProbability > 0.0F) {
                if (!potionEffectCache.containsKey(food)) {
                    potionEffectCache.put(food, new PotionEffect(food.potionId, food.potionDuration * 20, food.potionAmplifier));
                }

                PotionEffect potionEffect = potionEffectCache.get(food);

                String potionName = StatCollector.translateToLocal(potionEffect.getEffectName()).trim();
                if (potionEffect.getAmplifier() > 0) {
                    potionName = potionName + " " + StatCollector.translateToLocal("potion.potency." + potionEffect.getAmplifier()).trim();
                }

                event.toolTip.add((Potion.potionTypes[food.potionId].isBadEffect() ? EnumChatFormatting.RED : EnumChatFormatting.AQUA) + StatCollector.translateToLocalFormatted("gui.mcitemstats.food.potion", potionName, Potion.getDurationString(potionEffect), Math.round(food.potionEffectProbability * 100.0F)));
            }
        }

        if (CONFIG.showBaubleSlot && baublesLoaded && BaublesUtil.isBauble(stack)) {
            String baubleSlot = BaublesUtil.getBaubleType(stack);

            if (baubleSlot != null) {
                event.toolTip.add(EnumChatFormatting.GOLD + StatCollector.translateToLocalFormatted("gui.mcitemstats.bauble.slot", StatCollector.translateToLocal("gui.mcitemstats.bauble.type." + baubleSlot.toLowerCase())));
            }
        }

        if (CONFIG.showDurability && stack.isItemStackDamageable()) {
            event.toolTip.add(EnumChatFormatting.GRAY + StatCollector.translateToLocalFormatted("gui.mcitemstats.durability", stack.getMaxDamage() - stack.getItemDamageForDisplay(), stack.getMaxDamage()));
        }
    }

    @SubscribeEvent
    public void onGuiScreenOpen(GuiOpenEvent event) {
        this.potionEffectCache.clear();
    }
}
