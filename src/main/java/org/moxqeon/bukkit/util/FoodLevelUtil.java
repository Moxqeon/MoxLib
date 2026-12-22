package org.moxqeon.bukkit.util;

import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.bukkit.api.FoodLevelChangeType;

/**
 * 饥饿值工具类。
 * <p>
 * 用于判断饥饿值变化事件的增减方向。
 */
public final class FoodLevelUtil {

    private FoodLevelUtil() {
        throw new IllegalStateException();
    }

    public static FoodLevelChangeType getFoodLevelChangeType(@NotNull FoodLevelChangeEvent event) {
        return event.getFoodLevel() < event.getEntity().getFoodLevel() ? FoodLevelChangeType.DOWN : FoodLevelChangeType.UP;
    }
}