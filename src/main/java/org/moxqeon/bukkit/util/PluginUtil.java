package org.moxqeon.bukkit.util;

import net.kyori.adventure.key.Key;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.api.IOResult;
import org.moxqeon.bukkit.api.Constructor;
import org.moxqeon.util.FileUtil;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/**
 * 插件工具类。
 * <p>
 * 提供从插件资源写入文件以及构造命名空间键 / Adventure 键的辅助方法。
 */
public final class PluginUtil {

    private PluginUtil() {
        throw new IllegalStateException();
    }

    public static IOResult write(@NotNull Plugin plugin, @NotNull String resourcePath, @NotNull File file, @NotNull Charset charset) {
        try (InputStream input = plugin.getResource(resourcePath)) {
            if (input == null) return IOResult.FAIL;
            return FileUtil.write(file, new String(input.readAllBytes(), charset), charset);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static IOResult write(@NotNull Plugin plugin, @NotNull String resourcePath, @NotNull File file) {
        return write(plugin, resourcePath, file, Charset.defaultCharset());
    }

    public static NamespacedKey getKey(@NotNull Plugin plugin, @NotNull String key, boolean lenient) {
        return Constructor.namespacedKey(plugin.getName().toLowerCase(Locale.getDefault()), key, lenient);
    }

    public static Key getAdventureKey(@NotNull Plugin plugin, @NotNull String key, boolean lenient) {
        return Constructor.adventureKey(plugin.getName().toLowerCase(Locale.getDefault()), key, lenient);
    }

    public static NamespacedKey getKey(@NotNull Plugin plugin, @NotNull String key) {
        return getKey(plugin, key, false);
    }

    public static Key getAdventureKey(@NotNull Plugin plugin, @NotNull String key) {
        return getAdventureKey(plugin, key, false);
    }

    public static NamespacedKey pluginOrVanillaKey(@NotNull Plugin plugin, @NotNull String key, boolean lenient) {
        return key.startsWith("minecraft:") ? NamespacedKey.fromString(key) : getKey(plugin, key, lenient);
    }

    public static NamespacedKey pluginOrVanillaKey(@NotNull Plugin plugin, @NotNull String key) {
        return pluginOrVanillaKey(plugin, key, false);
    }
}