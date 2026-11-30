package org.moxqeon.bukkit.util;

import org.bukkit.block.Campfire;

/**
 * 营火工具类。
 *
 * 用于判断营火是否正在烹饪。
 */
public final class CampfireUtil {

    private CampfireUtil() {
        throw new IllegalStateException();
    }

    public static boolean isCooking(Campfire campfire) {
        for (int i = 0; i <= 3; i++) {
            if (campfire.getItem(i) != null) return true;
        }
        return false;
    }
}