package org.moxqeon.module.bridge;

import com.google.gson.JsonObject;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.bukkit.MoxBukkit;
import org.moxqeon.bungee.MoxBungee;
import org.moxqeon.platform.Platform;
import org.moxqeon.util.EncodeUtil;
import org.moxqeon.util.JsonUtil;

import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

public final class BridgeBungee extends Bridge implements Listener {
    private final Map<String, Consumer<JsonObject>> channelMap = new LinkedHashMap<>();

    public BridgeBungee() {
        Platform.BUNGEE.check();
    }

    @EventHandler public void onMessage(PluginMessageEvent event) {
        if (!event.getTag().startsWith("bridge:")) return;
        MoxBungee.instance().getLogger().info("Received message");
        MoxBungee.instance().getLogger().info("Channel is " + event.getTag());
        String json = EncodeUtil.decodeBase64(new String(event.getData(), StandardCharsets.UTF_8));
        BridgePack pack = JsonUtil.GSON.fromJson(json, BridgePack.class);
        channelMap.get(pack.channel).accept(pack.data);
        event.setCancelled(true);
    }

    @Override public void registerChannel(@NotNull String channel, @NotNull Consumer<JsonObject> consumer) {
        channel = "bridge:$channel";
        ProxyServer.getInstance().registerChannel(channel);
        channelMap.put(channel, consumer);
    }

    @Override public void sendData(@NotNull String channel, @NotNull JsonObject data) {
        channel = "bridge:$channel";
        ProxiedPlayer player = ProxyServer.getInstance().getPlayers().stream().findFirst().orElse(null);
        if (player == null) return;
        BridgePack bridgePack = new BridgePack();
        bridgePack.channel = channel;
        bridgePack.data = data;
        player.getServer().getInfo().sendData(channel, EncodeUtil.encodeBase64(JsonUtil.GSON.toJson(bridgePack)).getBytes(StandardCharsets.UTF_8));
    }

}
