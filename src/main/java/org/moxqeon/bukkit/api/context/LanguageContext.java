package org.moxqeon.bukkit.api.context;

import org.bukkit.plugin.Plugin;
import org.moxqeon.api.context.Context;

/**
 * 语言环境上下文。
 * <p>
 * 封装发起本地化的插件与语言键信息，用于本地化过程中的占位符替换等处理。
 */
public class LanguageContext implements Context {
    private final Plugin plugin;
    private final String key;

    public LanguageContext(Plugin plugin, String key) {
        this.plugin = plugin;
        this.key = key;
    }

    public Plugin getPlugin() {
        return plugin;
    }

    public String getKey() {
        return key;
    }

    @Override
    public Object get(String fieldName) {
        return Context.EMPTY.get(fieldName);
    }
}