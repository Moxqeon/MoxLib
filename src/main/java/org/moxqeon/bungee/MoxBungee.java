package org.moxqeon.bungee;

import com.google.common.base.Preconditions;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.MoxLib;
import org.moxqeon.bungee.module.bridge.BridgeBungee;
import org.moxqeon.platform.Platform;
import org.moxqeon.platform.PlatformPluginSupplier;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * MoxLib 的 Bungee 平台插件主类。
 * <p>
 * 负责初始化 API 与桥接管理器，并提供各模块管理器的访问入口。
 */
public final class MoxBungee extends Plugin implements PlatformPluginSupplier<MoxLib> {
    private static MoxBungee instance;
    private MoxLib api;
    private final File configFile = getDataFolder().subFile("config.yml");
    private final YamlConfiguration yaml = ConfigurationProvider.getProvider(YamlConfiguration.class).castAs(YamlConfiguration.class);
    private Configuration config = null;


    public static MoxBungee instance() {
        return Preconditions.checkNotNull(instance);
    }

    public void onEnable() {
        Preconditions.checkState((instance == null), "Plugin shouldn't be enabled multiple times");
        instance = this;
        api = new MoxLib(Platform.BUNGEE);
        if (!configFile.exists())
            configFile.writeResource(MoxLib.class.getClassLoader(), "config.yml", StandardCharsets.UTF_8);
        try {
            config = yaml.load(configFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        BridgeBungee bridge = api.bridgeManager.getBridge();
        ProxyServer.getInstance().getPluginManager().registerListener(this, bridge);
    }

    public void onDisable() {
        Preconditions.checkState((instance != null), "Plugin is not enabled");
        instance = null;
        try {
            yaml.save(config, configFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @NotNull @Override public MoxLib get() {
        return api;
    }

    @NotNull public Configuration getConfig() {
        return Preconditions.checkNotNull(config);
    }

}