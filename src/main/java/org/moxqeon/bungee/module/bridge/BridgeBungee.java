package org.moxqeon.bungee.module.bridge;

import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.bungee.MoxBungee;
import org.moxqeon.module.bridge.Bridge;
import org.moxqeon.module.bridge.BridgePack;
import org.moxqeon.platform.Platform;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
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
        if (!(event.getSender() instanceof Server)) return;
        MoxBungee.instance().getLogger().info("Received message from: ${event.getTag()}");
        String algorithm = moxBungee.getConfig().getString("Bungee.Bridge.Algorithm", "SHA_256");
        String secret = moxBungee.getConfig().getString("Bungee.Bridge.Secret", "");
        BridgePack pack = Bridge.decodePack(event.getData(), algorithm, secret);
        if (pack == null) return;
        channelMap.get(pack.channel).accept(pack);
        event.setCancelled(true);
    }

    @Override public void sendPack(@NotNull String dest, @NotNull BridgePack pack) {
        String channel = "bridge:${pack.channel}";
        ProxyServer proxyServer = ProxyServer.getInstance();
        String algorithm = moxBungee.getConfig().getString("Bungee.Bridge.Algorithm", "SHA_256");
        String secret = moxBungee.getConfig().getString("Bungee.Bridge.Secret", "");
        byte[] data = Bridge.encodePack(pack, algorithm, secret);
        if (dest.equals("*")) {
            for (ServerInfo server : proxyServer.getServers().values())
                server.sendData(channel, data);
        } else {
            ServerInfo server = proxyServer.getServerInfo(dest);
            if (server == null) server = proxyServer.getPlayer(UUID.fromString(dest)).getServer().getInfo();
            if (server == null) return;
            server.sendData(channel, data);
        }
    }

    @Override public void registerChannel(@NotNull String channel, @NotNull Consumer<BridgePack> handler) {
        channelMap.put(channel, handler);
        channel = "bridge:$channel";
        ProxyServer.getInstance().registerChannel(channel);
    }


    @Override public MoxBungee get() {
        return moxBungee;
    }
}
