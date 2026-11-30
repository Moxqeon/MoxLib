package org.moxqeon.util;

import com.google.common.base.Preconditions;
import net.md_5.bungee.api.ChatColor;

import java.util.HashMap;
import java.util.List;

/**
 * Minecraft 字符串工具类。
 *
 * 提供字符图形宽度计算、颜色格式化、原始文本转换与字符偏移等辅助功能。
 */
public final class MCStringUtil {

    private static final HashMap<Integer, String> offsetMap = new HashMap<>();

    private static final HashMap<Integer, String> offsetCache = new HashMap<>();

    static {
        offsetMap.put(1, "\uf821");
        offsetMap.put(2, "\uf822");
        offsetMap.put(3, "\uf823");
        offsetMap.put(4, "\uf824");
        offsetMap.put(5, "\uf825");
        offsetMap.put(6, "\uf826");
        offsetMap.put(7, "\uf827");
        offsetMap.put(8, "\uf828");
        offsetMap.put(16, "\uf829");
        offsetMap.put(32, "\uf82a");
        offsetMap.put(64, "\uf82b");
        offsetMap.put(128, "\uf82c");
        offsetMap.put(256, "\uf82d");
        offsetMap.put(512, "\uf82e");
        offsetMap.put(1024, "\uf82f");
        offsetMap.put(-1, "\uf801");
        offsetMap.put(-2, "\uf802");
        offsetMap.put(-3, "\uf803");
        offsetMap.put(-4, "\uf804");
        offsetMap.put(-5, "\uf805");
        offsetMap.put(-6, "\uf806");
        offsetMap.put(-7, "\uf807");
        offsetMap.put(-8, "\uf808");
        offsetMap.put(-16, "\uf809");
        offsetMap.put(-32, "\uf80a");
        offsetMap.put(-64, "\uf80b");
        offsetMap.put(-128, "\uf80c");
        offsetMap.put(-256, "\uf80d");
        offsetMap.put(-512, "\uf80e");
        offsetMap.put(-1024, "\uf80f");
    }

    private MCStringUtil() {
        throw new IllegalStateException();
    }

    public static int getStandardGraphicalWidth(char c) {
        if (StringUtil.isChineseChar(c)) return 9;
        if (c == 'I' || c == 't' || c == ' ') return 4;
        if (c == 'f' || c == 'k') return 5;
        if (c == 'i') return 2;
        if (c == 'l') return 3;
        if (String.valueOf(c).matches("\\w")) return 6;
        throw new IllegalArgumentException();
    }

    public static int getStandardGraphicalWidth(String string) {
        int result = 0;
        for (char c : string.toCharArray()) result += getStandardGraphicalWidth(c);
        return result;
    }

    public static String toFormatted(String string) {
        String str = string;
        str = ChatColor.translateAlternateColorCodes('&', str);
        List<String> colorTags = StringUtil.find(str, "<#[0-9a-fA-F]+>");
        for (String colorTag : colorTags) {
            if (colorTag.length() == 9) {
                str = str.replaceFirst(colorTag, ChatColor.of(colorTag.substring(1, colorTag.length() - 1)).toString());
            }
        }
        return str;
    }

    public static String toRaw(String string, boolean keepColorChar) {
        if (!keepColorChar) return string.replaceAll("§[0-9a-fA-fk-oK-ORr]", "");
        return string.replaceAll("§0", "&0").replaceAll("§1", "&1").replaceAll("§2", "&2")
                .replaceAll("§3", "&3").replaceAll("§4", "&4").replaceAll("§5", "&5")
                .replaceAll("§6", "&6").replaceAll("§7", "&7").replaceAll("§8", "&8")
                .replaceAll("§9", "&9").replaceAll("§[Aa]", "&a").replaceAll("§[Bb]", "&b")
                .replaceAll("§[Cc]", "&c").replaceAll("§[Dd]", "&d").replaceAll("§[Ee]", "&e")
                .replaceAll("§[Ff]", "&f").replaceAll("§[Kk]", "&k").replaceAll("§[Ll]", "&l")
                .replaceAll("§[Mm]", "&m").replaceAll("§[Nn]", "&n").replaceAll("§[Oo]", "&o")
                .replaceAll("§[Rr]", "&r").replaceAll("§[Xx]", "&x");
    }

    public static String toRaw(String string) {
        return toRaw(string, false);
    }

    public static String applyOffset(String string, int offset) {
        return getOffset(offset) + string;
    }

    private static String getOffset(int offset) {
        if (offsetMap.containsKey(offset)) return offsetMap.get(offset);
        if (offsetCache.containsKey(offset)) return offsetCache.get(offset);
        else {
            StringBuilder offsetString = new StringBuilder();
            Preconditions.checkArgument(offset != 0);
            int[] offsetMeta = new int[7];
            if (offset > 0) {
                int i = 7;
                while (i > 0) {
                    i--;
                    int tmp = (int) Math.pow(2.0, (i + 4));
                    offsetMeta[i] = offset / tmp;
                    offset -= offsetMeta[i] * tmp;
                    for (int count = 0; count < offsetMeta[i]; count++) {
                        offsetString.append(offsetMap.get(tmp));
                    }
                }
                if (offset > 8) {
                    offset -= 8;
                    offsetString.append(offsetMap.get(8));
                }
                offsetString.append(offsetMap.get(offset));
            } else {
                int i = 7;
                while (i > 0) {
                    i--;
                    int tmp = (int) Math.pow(2.0, (i + 4)) * -1;
                    offsetMeta[i] = offset / tmp;
                    offset -= offsetMeta[i] * tmp;
                    for (int count = 0; count < offsetMeta[i]; count++) offsetString.append(offsetMap.get(tmp));
                }
                if (offset < -8) {
                    offset += 8;
                    offsetString.append(offsetMap.get(-8));
                }
                offsetString.append(offsetMap.get(offset));
            }
            offsetCache.put(offset, offsetString.toString());
            return offsetString.toString();
        }
    }
}