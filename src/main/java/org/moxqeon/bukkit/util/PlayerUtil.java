package org.moxqeon.bukkit.util;

import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.bukkit.MoxBukkit;

/**
 * 玩家相关工具类。
 * <p>
 * 提供玩家头部位置、爬行状态判断、准星目标方块与目标面等辅助方法。
 */
public final class PlayerUtil {

    private PlayerUtil() {
        throw new IllegalStateException();
    }

    public static Location headLocation(@NotNull Player player) {
        return player.getLocation().clone().add(0.0, player.getEyeHeight(), 0.0);
    }

    public static boolean isCrawling(@NotNull Player player) {
        return player.getEyeHeight() == 0.4 && !(player.isSwimming() || player.isGliding());
    }

    public static Block targetBlock(@NotNull Player player, boolean considerFluid) {
        RayTraceResult result = player.rayTraceBlocks(4.5, considerFluid ? FluidCollisionMode.ALWAYS : FluidCollisionMode.NEVER);
        return result != null ? result.getHitBlock() : null;
    }

    public static Block targetBlock(@NotNull Player player) {
        return targetBlock(player, false);
    }

    public static BlockFace targetBlockFace(@NotNull Player player) {
        RayTraceResult result = player.rayTraceBlocks(4.5);
        return result != null ? result.getHitBlockFace() : null;
    }

    public static boolean isOnGround(@NotNull Player player) {
        return MoxBukkit.instance().getOnGroundFix().isOnGround(player);
    }
}