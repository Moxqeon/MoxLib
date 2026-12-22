package org.moxqeon.util;

import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Minecraft 字符串列表工具类。
 * <p>
 * 提供对字符串列表的格式化与原始文本转换。
 */
public final class MCListUtil {

    private MCListUtil() {
        throw new IllegalStateException();
    }

    public static List<String> toFormatted(@NotNull List<String> strings) {
        strings.replaceAll(MCStringUtil::toFormatted);
        return strings;
    }

    public static List<String> toRaw(@NotNull List<String> strings, boolean keepColorChar) {
        strings.replaceAll(string -> MCStringUtil.toRaw(string, keepColorChar));
        return strings;
    }

    public static List<String> toRaw(@NotNull List<String> strings) {
        strings.replaceAll(MCStringUtil::toRaw);
        return strings;
    }
}