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

package ru.yurannnzzz.mcitemstats.util;

import baubles.api.BaubleType;
import baubles.api.IBauble;
import net.minecraft.item.ItemStack;

import javax.annotation.Nullable;

public class BaublesUtil {
    @Nullable
    public static String getBaubleType(ItemStack stack) {
        if (stack != null && stack.getItem() instanceof IBauble) {
            BaubleType type = ((IBauble) stack.getItem()).getBaubleType(stack);

            if (type != null) {
                return type.name();
            }
        }

        return null;
    }

    public static boolean isBauble(ItemStack stack) {
        return stack != null && stack.getItem() instanceof IBauble;
    }
}
