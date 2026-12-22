package org.moxqeon.bukkit.util;

import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.util.MathUtil;

/**
 * 向量工具类。
 * <p>
 * 提供由绝对速度 / 朝向、欧拉角以及数组构造向量的辅助方法。
 */
public final class VectorUtil {

    private VectorUtil() {
        throw new IllegalStateException();
    }

    public static Vector fromAbs(double abs, double yaw, double pitch) {
        double y = MathUtil.sinWithDegree(-pitch) * abs;
        double horizontal = MathUtil.cosWithDegree(pitch) * abs;
        double x = MathUtil.sinWithDegree(-yaw) * horizontal;
        double z = MathUtil.cosWithDegree(-yaw) * horizontal;
        return new Vector(x, y, z);
    }

    public static Vector createVector(@NotNull EulerAngle eulerAngle, double abs) {
        double multiple = abs / Math.hypot(Math.hypot(eulerAngle.getX(), eulerAngle.getY()), eulerAngle.getZ());
        return new Vector(eulerAngle.getX() * multiple, eulerAngle.getY() * multiple, eulerAngle.getZ() * multiple);
    }

    public static Vector fromArray(int[] array) {
        return new Vector(array[0], array[1], array[2]);
    }

    public static Vector fromArray(double[] array) {
        return new Vector(array[0], array[1], array[2]);
    }
}