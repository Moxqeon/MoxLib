package org.moxqeon.bukkit.util;

import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.Metadatable;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.moxqeon.bukkit.MoxBukkit;

/**
 * 元数据工具类。
 * <p>
 * 提供按插件获取与设置实体元数据的辅助方法。
 */
public final class MetadataUtil {

    private MetadataUtil() {
        throw new IllegalStateException();
    }

    @Nullable
    public static MetadataValue metaGet(@NotNull Metadatable metadatable, @NotNull Plugin plugin, @NotNull String key) {
        for (MetadataValue value : metadatable.getMetadata(key))
            if (value.getOwningPlugin() == plugin) return value;
        return null;
    }

    @Nullable
    public static MetadataValue metaGet(@NotNull Metadatable metadatable, @NotNull String key) {
        return metaGet(metadatable, MoxBukkit.instance(), key);
    }

    public static void metaSet(@NotNull Metadatable metadatable, @NotNull Plugin plugin, @NotNull String key, Object obj) {
        metadatable.setMetadata(key, new FixedMetadataValue(plugin, obj));
    }

    public static void metaSet(@NotNull Metadatable metadatable, @NotNull String key, Object obj) {
        metaSet(metadatable, MoxBukkit.instance(), key, obj);
    }
}