package org.moxqeon.bukkit.api;

import net.kyori.adventure.key.Key;
import org.bukkit.NamespacedKey;
import org.moxqeon.util.StringUtil;

/**
 * 命名键构造工具类。
 * <p>
 * 用于便捷地创建 Bukkit 的 NamespacedKey 与 Adventure 的 Key，
 * 支持可选地将命名空间与键转换为蛇形命名。
 */
public final class Constructor {

    private Constructor() {
        throw new IllegalStateException();
    }

    public static NamespacedKey namespacedKey(String namespace, String key, boolean lenient) {
        return NamespacedKey.fromString(
                lenient ? (StringUtil.camelToSnake(namespace) + ":" + StringUtil.camelToSnake(key))
                        : (namespace + ":" + key)
        );
    }

    public static NamespacedKey namespacedKey(String namespace, String key) {
        return namespacedKey(namespace, key, false);
    }

    public static Key adventureKey(String namespace, String key, boolean lenient) {
        String ns = namespace;
        String k = key;
        ns = lenient ? StringUtil.camelToSnake(ns) : ns;
        k = lenient ? StringUtil.camelToSnake(k) : k;
        return Key.key(ns, k);
    }

    public static Key adventureKey(String namespace, String key) {
        return adventureKey(namespace, key, false);
    }
}