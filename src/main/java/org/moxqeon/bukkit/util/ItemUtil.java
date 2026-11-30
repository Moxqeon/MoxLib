package org.moxqeon.bukkit.util;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.moxqeon.module.reflect.Reflect;

import java.util.function.Consumer;

/**
 * 物品工具类。
 *
 * 提供药水类型判断与物品元数据编辑等辅助方法。
 */
public final class ItemUtil {

    private ItemUtil() {
        throw new IllegalStateException();
    }

    public static boolean isPotion(Material material) {
        return material == Material.POTION || material == Material.SPLASH_POTION
                || material == Material.LINGERING_POTION;
    }

    public static <T extends ItemMeta> T editMeta(ItemStack itemStack, Class<T> tClass, Consumer<T> consumer) {
        T meta = Reflect.cast(itemStack.getItemMeta(), tClass);
        consumer.accept(meta);
        itemStack.setItemMeta(meta);
        return meta;
    }
}