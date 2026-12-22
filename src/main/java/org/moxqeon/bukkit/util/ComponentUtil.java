package org.moxqeon.bukkit.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.jetbrains.annotations.NotNull;

/**
 * 组件工具类。
 *
 * 将文本组件转换为带颜色与装饰标记的字符串。
 */
public final class ComponentUtil {

    private ComponentUtil() {
        throw new IllegalStateException();
    }

    public static String asString(@NotNull TextComponent textComponent) {
        StringBuilder builder = new StringBuilder(textComponent.content());
        for (Component child : textComponent.children()) {
            TextColor color = child.color();
            if (color != null) builder.append("<").append(color.asHexString()).append(">");
            if (child.hasDecoration(TextDecoration.OBFUSCATED)) builder.append("&k");
            if (child.hasDecoration(TextDecoration.BOLD)) builder.append("&l");
            if (child.hasDecoration(TextDecoration.STRIKETHROUGH)) builder.append("&m");
            if (child.hasDecoration(TextDecoration.UNDERLINED)) builder.append("&n");
            if (child.hasDecoration(TextDecoration.ITALIC)) builder.append("&o");
            builder.append(((TextComponent) child).content()).append("&r");
        }
        return builder.toString();
    }
}