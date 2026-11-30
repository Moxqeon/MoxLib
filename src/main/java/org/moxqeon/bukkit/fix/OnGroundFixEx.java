package org.moxqeon.bukkit.fix;

import org.bukkit.entity.Player;
import org.moxqeon.bukkit.MoxBukkit;

/**
 * 判断玩家当前是否处于地面。
 * <p>
 * 通过 OnGroundFix 记录的着地状态进行判断。
 */
public final class OnGroundFixEx {

    private OnGroundFixEx() {
        throw new IllegalStateException();
    }

    public static boolean isOnGroundFix(Player player) {
        return MoxBukkit.instance().getOnGroundFix().isOnGround(player);
    }
}