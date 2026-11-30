package org.moxqeon.bukkit.api.lang;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.plugin.Plugin;
import org.moxqeon.bukkit.api.context.LanguageContext;
import org.moxqeon.bukkit.util.PluginUtil;
import org.moxqeon.util.FileUtil;
import org.yaml.snakeyaml.Yaml;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 语言（本地化）管理器。
 * <p>
 * 负责加载各插件的语言文件（lang.yml）、注册特殊文本组件转换器，
 * 并将语言键本地化为 Adventure 文本组件。
 */
public final class Language {
    private static final Yaml yaml = new Yaml();
    private static final ConcurrentHashMap<Plugin, Map<String, String>> rawLanguageMap = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Plugin, Map<String, ComponentTransformer>> specialMap = new ConcurrentHashMap<>();

    private Language() {
        throw new IllegalStateException();
    }

    public static void register(Plugin plugin) {
        File langFile = FileUtil.subFile(plugin.getDataFolder(), "lang.yml");
        if (!langFile.exists()) PluginUtil.write(plugin, "lang.yml", langFile, StandardCharsets.UTF_8);
        try (BufferedInputStream input = new BufferedInputStream(new FileInputStream(langFile))) {
            rawLanguageMap.put(plugin, yaml.load(input));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void registerSpecial(Plugin plugin, String key, ComponentTransformer transformer) {
        if (localizeRaw(plugin, key) == null) return;
        specialMap.computeIfAbsent(plugin, k -> new ConcurrentHashMap<>()).put(key, transformer);
    }

    public static void registerSpecial(Plugin plugin, String[] keys, ComponentTransformer transformer) {
        for (String key : keys) registerSpecial(plugin, key, transformer);
    }

    public static void unregister(Plugin plugin) {
        rawLanguageMap.remove(plugin);
    }

    public static String localizeRaw(Plugin plugin, String key) {
        if (!rawLanguageMap.containsKey(plugin)) return null;
        return rawLanguageMap.get(plugin).get(key);
    }

    public static Component localize(Plugin plugin, String key, LanguageContext context) {
        if (!rawLanguageMap.containsKey(plugin)) return Component.text(key);
        Component component = MiniMessage.miniMessage().deserialize(rawLanguageMap.get(plugin).get(key));
        if (!specialMap.containsKey(plugin)) return component;
        if (!specialMap.get(plugin).containsKey(key)) return component;
        return specialMap.get(plugin).get(key).transform(component, context != null ? context : new LanguageContext(plugin, key));
    }
}