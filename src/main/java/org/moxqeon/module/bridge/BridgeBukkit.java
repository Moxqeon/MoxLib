package org.moxqeon.module.bridge;

import com.google.common.base.Preconditions;
import com.google.gson.JsonObject;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.bukkit.MoxBukkit;
import org.moxqeon.platform.Platform;
import org.moxqeon.util.EncodeUtil;
import org.moxqeon.util.JsonUtil;

import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

public final class BridgeBukkit extends Bridge {

    public BridgeBukkit() {
        Platform.BUKKIT.check();
    }

    @Override public void sendData(@NotNull String channel, @NotNull JsonObject data) {
        channel = "bridge:$channel";
        Player player = Bukkit.getServer().getOnlinePlayers().stream().findFirst().orElse(null);
        if (player == null) return;
        BridgePack bridgePack = new BridgePack();
        bridgePack.channel = channel;
        bridgePack.data = data;
        player.sendPluginMessage(MoxBukkit.instance(), channel, EncodeUtil.encodeBase64(JsonUtil.GSON.toJson(bridgePack)).getBytes(StandardCharsets.UTF_8));

    }

    @Override public void registerChannel(@NotNull String channel, @NotNull Consumer<JsonObject> consumer) {
        Preconditions.checkArgument(channel.isLowerCase(), "Channel must be in lower case");
        String finalChannel = "bridge:$channel";
        Bukkit.getServer().getMessenger().registerOutgoingPluginChannel(MoxBukkit.instance(), finalChannel);
        Bukkit.getServer().getMessenger().registerIncomingPluginChannel(MoxBukkit.instance(), finalChannel, (channel0, player, message) -> {
            String json = EncodeUtil.decodeBase64(new String(message, StandardCharsets.UTF_8));
            BridgePack pack = JsonUtil.GSON.fromJson(json, BridgePack.class);
            Preconditions.checkArgument(pack.channel.equals(finalChannel), "Channel does not match");
            consumer.accept(pack.data);
        });
    }
}