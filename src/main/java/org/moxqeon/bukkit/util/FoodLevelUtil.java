package org.moxqeon.bukkit.util;

import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.moxqeon.bukkit.api.FoodLevelChangeType;

/**
 * 饥饿值工具类。
 *
 * 用于判断饥饿值变化事件的增减方向。
 */
public final class FoodLevelUtil {

    private FoodLevelUtil() {
        throw new IllegalStateException();
    }

    public static FoodLevelChangeType foodLevelChangeType(FoodLevelChangeEvent event) {
        return event.getFoodLevel() < event.getEntity().getFoodLevel() ? FoodLevelChangeType.DOWN : FoodLevelChangeType.UP;
    }
}