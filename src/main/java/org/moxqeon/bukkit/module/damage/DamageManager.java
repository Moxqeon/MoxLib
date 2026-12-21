package org.moxqeon.bukkit.module.damage;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

/**
 * 伤害管理器。
 * <p>
 *
 * 监听实体伤害事件，对低于阈值的极小伤害进行统一处理。
 */
public class DamageManager implements Listener {

    public static final double DAMAGE_THRESHOLD = 1.401298464324818E-45;

    @EventHandler
    private void onEntityDamage(EntityDamageEvent event) {
        if (event.getDamage() < DAMAGE_THRESHOLD)
            Bukkit.broadcast(Component.text("Test"));
    }
}