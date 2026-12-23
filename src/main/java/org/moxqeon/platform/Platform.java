package org.moxqeon.platform;

import com.google.common.base.Preconditions;
import org.jetbrains.annotations.NotNull;

/**
 * 平台枚举。
 * <p>
 * 表示 MoxLib 当前运行的平台（Bukkit 或 Bungee）。
 */
public enum Platform {
    BUKKIT, BUNGEE;

    static Platform instance;

    public static void set(@NotNull Platform platform) {
        if (instance == null) instance = platform;
    }

    @NotNull public static Platform get() {
        return instance;
    }

    public void check() {
        Preconditions.checkState(instance == this, "Platform is not set to " + this);
    }
}