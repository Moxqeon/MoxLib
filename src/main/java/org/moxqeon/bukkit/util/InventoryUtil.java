package org.moxqeon.bukkit.util;

import com.google.gson.JsonObject;
import org.bukkit.Bukkit;
import org.bukkit.UnsafeValues;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.util.EncodeUtil;

/**
 * 背包工具类。
 * <p>
 * 提供将玩家背包序列化为 {@link JsonObject} 的辅助方法。
 */
public final class InventoryUtil {

    @SuppressWarnings("deprecation")
    private static final UnsafeValues unsafe = Bukkit.getUnsafe();

    private InventoryUtil() {
        throw new IllegalStateException();
    }

    public static JsonObject serializeAsJson(@NotNull PlayerInventory inv) {
        JsonObject result = new JsonObject();
        for (int i = 0; i < inv.getSize(); i++) {
            result.addProperty(Integer.toString(i), EncodeUtil.bytesToHex(unsafe.serializeItem(inv.getItem(i))));
        }
        return result;
    }
}