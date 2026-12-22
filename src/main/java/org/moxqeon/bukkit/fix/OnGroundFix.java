package org.moxqeon.bukkit.fix;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition;
import io.github.retrooper.packetevents.util.SpigotConversionUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.moxqeon.bukkit.MoxBukkit;
import org.moxqeon.bukkit.api.Constructor;
import org.moxqeon.bukkit.event.PlayerLandEvent;
import org.moxqeon.bukkit.module.persistent.PersistentBoolean;

import java.util.ArrayList;
import java.util.List;

/**
 * 玩家着地状态修复器。
 * <p>
 * 监听客户端移动数据包以判断玩家是否处于地面，将状态写入持久化数据容器，
 * 并按固定周期派发 PlayerLandEvent 玩家着地事件。
 */
public final class OnGroundFix implements PacketListener {
    private static final NamespacedKey ON_GROUND_KEY = Constructor.namespacedKey("moxlib", "on_ground");

    private final List<PlayerLandEvent> eventQueue = new ArrayList<>();

    public OnGroundFix(MoxBukkit moxBukkit) {
        Bukkit.getScheduler().runTaskTimer(moxBukkit, () -> {
            if (eventQueue.isEmpty()) return;
            for (PlayerLandEvent event : eventQueue) Bukkit.getPluginManager().callEvent(event);
            eventQueue.clear();
        }, 0, 1);
    }

    @Override
    public void onPacketReceive(PacketReceiveEvent event) {
        if (event.getPacketType() == PacketType.Play.Client.PLAYER_POSITION || event.getPacketType() == PacketType.Play.Client.PLAYER_POSITION_AND_ROTATION) {
            Player player = Bukkit.getPlayer(event.getUser().getUUID());
            WrapperPlayClientPlayerPosition packet = new WrapperPlayClientPlayerPosition(event);
            boolean onGround = packet.isOnGround();
            PersistentDataContainer container = player.getPersistentDataContainer();
            if (!container.has(ON_GROUND_KEY, PersistentBoolean.INSTANCE) || container.get(ON_GROUND_KEY, PersistentBoolean.INSTANCE) != onGround) {
                container.set(ON_GROUND_KEY, PersistentBoolean.INSTANCE, onGround);
            }
            Location from = player.getLocation();
            Location to = SpigotConversionUtil.toBukkitLocation(player.getWorld(), packet.getLocation());
            eventQueue.add(new PlayerLandEvent(player, from, to));
        }
    }

    public boolean isOnGround(Player player) {
        PersistentDataContainer container = player.getPersistentDataContainer();
        if (container.has(ON_GROUND_KEY, PersistentBoolean.INSTANCE)) return container.get(ON_GROUND_KEY, PersistentBoolean.INSTANCE);
        else return true;
    }
}