package org.moxqeon.bukkit.util;

import org.bukkit.event.block.Action;

/**
 * 交互动作工具类。
 *
 * 提供对点击动作（左键 / 右键 / 方块 / 空中）的判断。
 */
public final class ActionUtil {

    private ActionUtil() {
        throw new IllegalStateException();
    }

    public static boolean isRightClick(Action action) {
        switch (action) {
            case RIGHT_CLICK_AIR:
            case RIGHT_CLICK_BLOCK:
                return true;
            default:
                return false;
        }
    }

    public static boolean isLeftClick(Action action) {
        switch (action) {
            case LEFT_CLICK_AIR:
            case LEFT_CLICK_BLOCK:
                return true;
            default:
                return false;
        }
    }

    public static boolean isOnBlock(Action action) {
        switch (action) {
            case RIGHT_CLICK_BLOCK:
            case LEFT_CLICK_BLOCK:
            case PHYSICAL:
                return true;
            default:
                return false;
        }
    }

    public static boolean isClickBlock(Action action) {
        switch (action) {
            case RIGHT_CLICK_BLOCK:
            case LEFT_CLICK_BLOCK:
                return true;
            default:
                return false;
        }
    }

    public static boolean isInAir(Action action) {
        switch (action) {
            case RIGHT_CLICK_AIR:
            case LEFT_CLICK_AIR:
                return true;
            default:
                return false;
        }
    }
}