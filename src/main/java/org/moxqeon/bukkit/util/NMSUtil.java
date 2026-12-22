package org.moxqeon.bukkit.util;

import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;

/**
 * NMS 工具类。
 * <p>
 * 通过反射获取 CraftBukkit（OBC）与 NMS 相关类，辅助跨版本兼容处理。
 */
public final class NMSUtil {

    public static final boolean LEGACY = true;
    private static final String SERVER_CLASS_NAME = Bukkit.getServer().getClass().getName();

    private NMSUtil() {
        throw new IllegalStateException();
    }

    public static Class<?> obcClass(@NotNull String className) throws ClassNotFoundException {
        return Class.forName(SERVER_CLASS_NAME.replaceFirst("CraftServer", className));
    }

    public static Class<?> nmsClass(@NotNull String className) throws ClassNotFoundException {
        return Class.forName(
                SERVER_CLASS_NAME.replaceFirst("org.bukkit.craftbukkit", "net.minecraft.server")
                        .replaceFirst("CraftServer", className)
        );
    }

    public static Class<?> nbtClass(@NotNull String className) throws ClassNotFoundException {
        if (!LEGACY) {
            return Class.forName("net.minecraft.nbt." + className);
        } else {
            return nmsClass(className);
        }
    }
}