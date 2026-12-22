package org.moxqeon.bukkit.util;

import org.bukkit.block.Campfire;
import org.jetbrains.annotations.NotNull;

/**
 * 营火工具类。
 * <p>
 * 用于判断营火是否正在烹饪。
 */
public final class CampfireUtil {

    private CampfireUtil() {
        throw new IllegalStateException();
    }

    public static boolean isCooking(@NotNull Campfire campfire) {
        for (int i = 0; i <= 3; i++) {
            if (campfire.getItem(i) != null) return true;
        }
        return false;
    }
}