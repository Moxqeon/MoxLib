package org.moxqeon.module.bridge;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import org.apache.commons.codec.digest.HmacAlgorithms;
import org.apache.commons.codec.digest.HmacUtils;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.moxqeon.MoxLib;
import org.moxqeon.platform.Platform;
import org.moxqeon.platform.PlatformPluginSupplier;
import org.moxqeon.util.EncodeUtil;

import javax.crypto.Mac;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.function.Consumer;

public abstract class Bridge {
    public abstract void sendPack(@NotNull String dest, @NotNull BridgePack pack);

    public abstract void registerChannel(@NotNull String channel, @NotNull Consumer<BridgePack> handler);

    public static Bridge createBridge(@NotNull String className, @NotNull PlatformPluginSupplier<MoxLib> plugin) {
        if (Platform.get() == Platform.BUKKIT)
            if (!Bukkit.getServer().spigot().getSpigotConfig().getBoolean("settings.bungeecord")) return null;
        try {
            return Class.forName(className).getConstructors()[0].newInstance(plugin).castAs(Bridge.class);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException |
                 InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public static byte[] encodePack(@NotNull BridgePack pack, @NotNull String algorithm, byte[] secret) {
        ByteArrayDataOutput bodyStream = ByteStreams.newDataOutput();
        bodyStream.writeUTF(pack.channel);
        bodyStream.writeLong(pack.timestamp);
        bodyStream.writeInt(pack.data.length);
        bodyStream.write(pack.data);
        byte[] body = bodyStream.toByteArray();
        Mac mac = HmacUtils.getInitializedMac(HmacAlgorithms.valueOf("HMAC_$algorithm"), secret);
        byte[] sign = mac.doFinal(body);
        ByteArrayDataOutput packet = ByteStreams.newDataOutput();
        packet.writeInt(body.length);
        packet.write(body);
        packet.writeShort(sign.length);
        packet.write(sign);
        return packet.toByteArray();
    }

    public static byte[] encodePack(@NotNull BridgePack pack, @NotNull String algorithm, @NotNull String secret) {
        return encodePack(pack, algorithm, secret.getBytes(StandardCharsets.UTF_8));
    }

    @Nullable public static BridgePack decodePack(byte[] packet, @NotNull String algorithm, byte[] secret) {
        ByteArrayDataInput input = ByteStreams.newDataInput(packet);
        byte[] body = new byte[input.readInt()];
        input.readFully(body);
        byte[] sign = new byte[input.readShort()];
        input.readFully(sign);
        Mac mac = HmacUtils.getInitializedMac(HmacAlgorithms.valueOf("HMAC_$algorithm"), secret);
        byte[] trueSign = mac.doFinal(body);
        if (trueSign.length != sign.length || !MessageDigest.isEqual(trueSign, sign)) {
            MoxLib.instance().getLogger().info(EncodeUtil.bytesToHex(trueSign));
            MoxLib.instance().getLogger().info(EncodeUtil.bytesToHex(sign));
            MoxLib.instance().getLogger().severe("Invalid signature");
            return null;
        }
        ByteArrayDataInput bodyStream = ByteStreams.newDataInput(body);
        String channel = bodyStream.readUTF();
        long timestamp = bodyStream.readLong();
        byte[] data = new byte[bodyStream.readInt()];
        bodyStream.readFully(data);
        return new BridgePack(channel, data, timestamp);
    }

    @Nullable public static BridgePack decodePack(byte[] packet, @NotNull String algorithm, @NotNull String secret) {
        return decodePack(packet, algorithm, secret.getBytes(StandardCharsets.UTF_8));
    }
}
