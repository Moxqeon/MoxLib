package org.moxqeon.bukkit.module.bridge;

import com.google.common.base.Preconditions;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.bukkit.MoxBukkit;
import org.moxqeon.module.bridge.Bridge;
import org.moxqeon.module.bridge.BridgePack;
import org.moxqeon.platform.Platform;

import java.util.function.Consumer;
import java.util.function.Supplier;

public final class BridgeBukkit extends Bridge implements Supplier<MoxBukkit> {
    private final MoxBukkit moxBukkit;

    public BridgeBukkit(@NotNull MoxBukkit moxBukkit) {
        Platform.BUKKIT.check();
        this.moxBukkit = moxBukkit;
    }

    @Override public void sendPack(@NotNull String dest, @NotNull BridgePack pack) {
        Preconditions.checkArgument(dest.equals("proxy"), "Destination must be \"proxy\"");
        String channel = "bridge:${pack.channel}";
        Player player = Bukkit.getServer().getOnlinePlayers().stream().findFirst().orElse(null);
        if (player == null) return;
        String algorithm = moxBukkit.getConfig().getString("Bukkit.Bridge.Algorithm", "SHA_256");
        String secret = moxBukkit.getConfig().getString("Bukkit.Bridge.Secret", "");
        player.sendPluginMessage(MoxBukkit.instance(), channel, encodePack(pack, algorithm, secret));
    }

    @Override public void registerChannel(@NotNull String channel, @NotNull Consumer<BridgePack> handler) {
        Preconditions.checkArgument(channel.isLowerCase(), "Channel must be in lower case");
        String finalChannel = "bridge:$channel";
        Bukkit.getServer().getMessenger().registerOutgoingPluginChannel(MoxBukkit.instance(), finalChannel);
        Bukkit.getServer().getMessenger().registerIncomingPluginChannel(MoxBukkit.instance(), finalChannel, (channel0, player, message) -> {
            MoxBukkit.instance().getLogger().info("Received message from channel: ${channel0}");
            String algorithm = moxBukkit.getConfig().getString("Bukkit.Bridge.Algorithm", "SHA_256");
            String secret = moxBukkit.getConfig().getString("Bukkit.Bridge.Secret", "");
            BridgePack pack = decodePack(message, algorithm, secret);
            if (pack == null) return;
            handler.accept(pack);
        });
    }

    @Override public MoxBukkit get() {
        return moxBukkit;
    }
}