package org.moxqeon.bukkit.util;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.util.BoundingBox;

/**
 * 方块工具类。
 *
 * 提供方块中心点、表面中心点与位置字符串等辅助方法。
 */
public final class BlockUtil {

    private BlockUtil() {
        throw new IllegalStateException();
    }

    public static Location center(Block block) {
        return block.getBoundingBox().getCenter().toLocation(block.getWorld());
    }

    public static Location surfaceCenter(Block block, BlockFace blockFace) {
        BoundingBox boundingBox = block.getBoundingBox();
        switch (blockFace) {
            case UP:
                return new Location(
                        block.getWorld(),
                        boundingBox.getCenterX(),
                        boundingBox.getMaxY(),
                        boundingBox.getCenterZ()
                );
            case DOWN:
                return new Location(
                        block.getWorld(),
                        boundingBox.getCenterX(),
                        boundingBox.getMinY(),
                        boundingBox.getCenterZ()
                );
            case EAST:
                return new Location(
                        block.getWorld(),
                        boundingBox.getMaxX(),
                        boundingBox.getCenterY(),
                        boundingBox.getCenterZ()
                );
            case WEST:
                return new Location(
                        block.getWorld(),
                        boundingBox.getMinX(),
                        boundingBox.getCenterY(),
                        boundingBox.getCenterZ()
                );
            case SOUTH:
                return new Location(
                        block.getWorld(),
                        boundingBox.getCenterX(),
                        boundingBox.getCenterY(),
                        boundingBox.getMaxZ()
                );
            case NORTH:
                return new Location(
                        block.getWorld(),
                        boundingBox.getCenterX(),
                        boundingBox.getCenterY(),
                        boundingBox.getMinZ()
                );
            default:
                throw new IllegalArgumentException();
        }
    }

    public static String locationString(Block block) {
        Location loc = block.getLocation();
        return loc.getBlockX() + "_" + loc.getBlockY() + "_" + loc.getBlockZ();
    }
}