package org.moxqeon.module.bridge;

import org.moxqeon.bukkit.MoxBukkit;
import org.moxqeon.bungee.MoxBungee;
import org.moxqeon.platform.Platform;

public final class BridgeManager {
    private final Bridge bridge;

    public BridgeManager() {
        switch (Platform.get()) {
            case BUKKIT -> this.bridge = Bridge.createBridge("org.moxqeon.bukkit.module.bridge.BridgeBukkit", MoxBukkit.instance());
            case BUNGEE -> this.bridge = Bridge.createBridge("org.moxqeon.bungee.module.bridge.BridgeBungee", MoxBungee.instance());
            default -> throw new RuntimeException();
        }
    }


    public <T extends Bridge> T getBridge() {
        return this.bridge.cast();
    }
}
