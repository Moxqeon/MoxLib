package org.moxqeon.bukkit.util;

import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;

/**
 * 实体工具类。
 * <p>
 * 提供实体水平速度的获取与设置，以及伤害事件最终伤害的设置等辅助方法。
 */
public final class EntityUtil {

    private EntityUtil() {
        throw new IllegalStateException();
    }

    public static Vector getHorizontalVelocity(@NotNull Entity entity) {
        Vector v = entity.getVelocity();
        return new Vector(v.getX(), 0.0, v.getZ());
    }

    public static void setHorizontalVelocity(@NotNull Entity entity, double absVelocity) {
        entity.setVelocity(VectorUtil.fromAbs(absVelocity, entity.getLocation().getYaw(), 0.0));
    }

    public static void setHorizontalVelocity(@NotNull Entity entity, double x, double z) {
        entity.setVelocity(new Vector(x, 0.0, z));
    }

//    public static void setFinalDamage(@NotNull EntityDamageEvent event, double finalDamage) {
//        for (EntityDamageEvent.DamageModifier modifier : EntityDamageEvent.DamageModifier.values()) {
//            if (modifier != EntityDamageEvent.DamageModifier.BASE) event.setDamage(modifier, 0.0);
//            else event.setDamage(modifier, finalDamage);
//        }
//    }
}