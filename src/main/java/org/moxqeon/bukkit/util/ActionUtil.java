package org.moxqeon.bukkit.util;

import org.bukkit.event.block.Action;
import org.jetbrains.annotations.NotNull;

/**
 * 交互动作工具类。
 * <p>
 * 提供对点击动作（左键 / 右键 / 方块 / 空中）的判断。
 */
public final class ActionUtil {

    private ActionUtil() {
        throw new IllegalStateException();
    }

    public static boolean isRightClick(@NotNull Action action) {
        return switch (action) {
            case RIGHT_CLICK_AIR, RIGHT_CLICK_BLOCK -> true;
            default -> false;
        };
    }

    public static boolean isLeftClick(@NotNull Action action) {
        return switch (action) {
            case LEFT_CLICK_AIR, LEFT_CLICK_BLOCK -> true;
            default -> false;
        };
    }

    public static boolean isOnBlock(@NotNull Action action) {
        return switch (action) {
            case RIGHT_CLICK_BLOCK, LEFT_CLICK_BLOCK, PHYSICAL -> true;
            default -> false;
        };
    }

    public static boolean isClickBlock(@NotNull Action action) {
        return switch (action) {
            case RIGHT_CLICK_BLOCK, LEFT_CLICK_BLOCK -> true;
            default -> false;
        };
    }

    public static boolean isInAir(@NotNull Action action) {
        return switch (action) {
            case RIGHT_CLICK_AIR, LEFT_CLICK_AIR -> true;
            default -> false;
        };
    }
}