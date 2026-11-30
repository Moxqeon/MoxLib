package org.moxqeon.bukkit.api.context;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

/**
 * 玩家语言环境上下文。
 * <p>
 * 继承自 LanguageContext，额外提供玩家的 UUID 作为占位符变量。
 */
public class PlayerContext extends LanguageContext {
    private final UUID uuid;

    public PlayerContext(Plugin plugin, String key, Player player) {
        super(plugin, key);
        this.uuid = player.getUniqueId();
    }

    @Override
    public Object get(String fieldName) {
        if (fieldName.equalsIgnoreCase("uuid")) return uuid;
        return null;
    }
}