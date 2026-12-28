package org.moxqeon.bungee.module.bridge;

import com.google.gson.JsonObject;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.bungee.MoxBungee;
import org.moxqeon.module.bridge.Bridge;
import org.moxqeon.module.bridge.BridgePack;
import org.moxqeon.platform.Platform;
import org.moxqeon.util.EncodeUtil;
import org.moxqeon.util.JsonUtil;

import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class BridgeBungee extends Bridge implements Listener, Supplier<MoxBungee> {
    private final MoxBungee moxBungee;
    private final Map<String, Consumer<BridgePack>> channelMap = new LinkedHashMap<>();

    public BridgeBungee(@NotNull MoxBungee moxBungee) {
        Platform.BUNGEE.check();
        this.moxBungee = moxBungee;
    }

    @EventHandler public void onMessage(PluginMessageEvent event) {
        if (!event.getTag().startsWith("bridge:")) return;
        if (!(event.getReceiver() instanceof Server)) return;
        MoxBungee.instance().getLogger().info("Received message");
        MoxBungee.instance().getLogger().info("Channel is " + event.getTag());
        String algorithm = moxBungee.getConfig().getString("Bungee.Bridge.Algorithm", "SHA_256");
        String secret = moxBungee.getConfig().getString("Bungee.Bridge.Secret", "");
        BridgePack pack = Bridge.decodePack(event.getData(), algorithm, secret);
        if (pack == null) return;
        channelMap.get(pack.channel).accept(pack);
        event.setCancelled(true);
    }

    @Override public void sendPack(@NotNull BridgePack pack) {
        String channel = "bridge:${pack.channel}";
        ProxiedPlayer player = ProxyServer.getInstance().getPlayers().stream().findFirst().orElse(null);
        if (player == null) return;
        String algorithm = moxBungee.getConfig().getString("Bungee.Bridge.Algorithm", "SHA_256");
        String secret = moxBungee.getConfig().getString("Bungee.Bridge.Secret", "");
        player.getServer().getInfo().sendData(channel, Bridge.encodePack(pack, algorithm, secret));
    }

    @Override public void registerChannel(@NotNull String channel, @NotNull Consumer<BridgePack> handler) {
        channel = "bridge:$channel";
        ProxyServer.getInstance().registerChannel(channel);
        channelMap.put(channel, handler);
    }


    @Override public MoxBungee get() {
        return moxBungee;
    }
}
