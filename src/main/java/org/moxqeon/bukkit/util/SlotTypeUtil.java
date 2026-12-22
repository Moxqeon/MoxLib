package org.moxqeon.bukkit.util;

import com.destroystokyo.paper.event.player.PlayerArmorChangeEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.bukkit.api.SlotType;

/**
 * 槽位类型工具类。
 * <p>
 * 用于在 Bukkit 装备槽位与自定义 {@link SlotType} 之间进行转换。
 */
public final class SlotTypeUtil {

    private SlotTypeUtil() {
        throw new IllegalStateException();
    }

    public static SlotType adapt(@NotNull EquipmentSlot equipmentSlot) {
        return switch (equipmentSlot) {
            case HAND -> SlotType.MAINHAND;
            case OFF_HAND -> SlotType.OFFHAND;
            case HEAD -> SlotType.HELMET;
            case CHEST -> SlotType.CHESTPLATE;
            case LEGS -> SlotType.LEGGINGS;
            case FEET -> SlotType.BOOTS;
        };
    }

    public static SlotType adapt(@NotNull PlayerArmorChangeEvent.SlotType slotType) {
        return adapt(EquipmentSlot.valueOf(slotType.toString()));
    }
}