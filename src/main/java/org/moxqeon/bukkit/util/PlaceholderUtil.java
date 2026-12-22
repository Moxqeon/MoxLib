package org.moxqeon.bukkit.util;

import org.bukkit.configuration.ConfigurationSection;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.api.placeholder.Placeholder;

/**
 * 占位符工具类。
 *
 * 从配置节读取并解析占位符。
 */
public final class PlaceholderUtil {

    private PlaceholderUtil() {
        throw new IllegalStateException();
    }

    public static Placeholder<?> getPlaceholder(@NotNull ConfigurationSection config, @NotNull String key) {
        return Placeholder.fromString(config.getString(key));
    }
}