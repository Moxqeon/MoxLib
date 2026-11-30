package org.moxqeon.bukkit.util;

import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.Metadatable;
import org.bukkit.plugin.Plugin;
import org.moxqeon.bukkit.MoxBukkit;

/**
 * 元数据工具类。
 *
 * 提供按插件获取与设置实体元数据的辅助方法。
 */
public final class MetadataUtil {

    private MetadataUtil() {
        throw new IllegalStateException();
    }

    public static MetadataValue metaGet(Metadatable metadatable, Plugin plugin, String key) {
        for (MetadataValue value : metadatable.getMetadata(key)) {
            if (value.getOwningPlugin() == plugin) return value;
        }
        return null;
    }

    public static MetadataValue metaGet(Metadatable metadatable, String key) {
        return metaGet(metadatable, MoxBukkit.instance(), key);
    }

    public static void metaSet(Metadatable metadatable, Plugin plugin, String key, Object obj) {
        metadatable.setMetadata(key, new FixedMetadataValue(plugin, obj));
    }

    public static void metaSet(Metadatable metadatable, String key, Object obj) {
        metaSet(metadatable, MoxBukkit.instance(), key, obj);
    }
}