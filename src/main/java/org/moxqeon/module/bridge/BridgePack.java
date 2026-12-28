package org.moxqeon.module.bridge;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import manifold.ext.props.rt.api.val;
import org.apache.commons.codec.digest.HmacAlgorithms;
import org.apache.commons.codec.digest.HmacUtils;
import org.jetbrains.annotations.NotNull;

import javax.crypto.Mac;
import java.nio.charset.StandardCharsets;

public final class BridgePack {
    @val String channel;

    @val byte[] data;
    @val long timestamp = System.currentTimeMillis();

    public BridgePack(@NotNull String channel, byte[] data) {
        this.channel = channel;
        this.data = data;
    }

}
