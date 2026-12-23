package org.moxqeon.bungee;

import com.google.common.base.Preconditions;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.MoxLib;
import org.moxqeon.module.bridge.BridgeBungee;
import org.moxqeon.platform.Platform;
import org.moxqeon.platform.PlatformPluginSupplier;

import java.util.Map;

/**
 * MoxLib 的 Bungee 平台插件主类。
 * <p>
 * 负责初始化 API 与桥接管理器，并提供各模块管理器的访问入口。
 */
public final class MoxBungee extends Plugin implements PlatformPluginSupplier<MoxLib> {
    private static MoxBungee instance;
    private MoxLib api;
    private Map<String, Object> config;

    public static MoxBungee instance() {
        return Preconditions.checkNotNull(instance);
    }

    public void onEnable() {
        Preconditions.checkState((instance == null), "Plugin shouldn't be enabled multiple times");
        instance = this;
        api = new MoxLib(Platform.BUNGEE);
        BridgeBungee bridge = api.bridgeManager.getBridge();
        ProxyServer.getInstance().getPluginManager().registerListener(this, bridge);
    }

    public void onDisable() {
        instance = null;
    }

    @NotNull
    @Override
    public MoxLib get() {
        return api;
    }

}