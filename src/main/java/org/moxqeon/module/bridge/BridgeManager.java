package org.moxqeon.module.bridge;

import org.jetbrains.annotations.NotNull;
import org.moxqeon.platform.Platform;

public final class BridgeManager {
    private final Bridge bridge;

    public BridgeManager(@NotNull Platform platform) {
        switch (platform) {
            case BUKKIT -> this.bridge = Bridge.createBridge("org.moxqeon.module.bridge.BridgeBukkit");
            case BUNGEE -> this.bridge = Bridge.createBridge("org.moxqeon.module.bridge.BridgeBungee");
            default ->  throw new IllegalStateException("Unsupported platform: " + platform);
        }
    }



    public <T extends Bridge> T getBridge() {
        return this.bridge.cast();
    }
}
