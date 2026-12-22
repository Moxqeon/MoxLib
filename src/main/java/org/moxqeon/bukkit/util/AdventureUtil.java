package org.moxqeon.bukkit.util;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Adventure 组件工具类。
 * <p>
 * 提供递归遍历组件子节点的辅助方法。
 */
public final class AdventureUtil {

    private AdventureUtil() {
        throw new IllegalStateException();
    }

    public static List<Component> recursive(@NotNull Component component) {
        List<Component> result = new ArrayList<>();
        result.add(component);
        for (Component child : component.children()) result.addAll(recursive(child));
        return result;
    }
}