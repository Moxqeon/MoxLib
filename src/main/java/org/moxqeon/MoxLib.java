package org.moxqeon;

import org.jetbrains.annotations.NotNull;
import org.moxqeon.bukkit.MoxBukkit;
import org.moxqeon.bungee.MoxBungee;
import org.moxqeon.platform.Platform;
import org.moxqeon.platform.PlatformPlugin;
import org.moxqeon.platform.PlatformPluginAccessor;
import org.moxqeon.util.FileUtil;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

/**
 * MoxLib 库的核心入口类。
 * <p>
 * 在对应平台（Bukkit / Bungee）加载时进行初始化：创建数据目录与配置文件，
 * 并根据当前平台获取对应的日志记录器。
 */
public final class MoxLib implements PlatformPlugin {
    @NotNull
    private final File dataFolder;

    @NotNull
    private final Logger logger;

    public MoxLib(@NotNull Platform platform) {
        Platform.set(platform);
        this.dataFolder = new File(System.getProperty("user.dir"), FileUtil.SLASH + "plugins" + FileUtil.SLASH + "MoxLib");
        FileUtil.createDir(this.dataFolder);
        if (!getConfigFile().exists()) {
            FileUtil.writeResource(getConfigFile(), MoxLib.class.getClassLoader(), "config.yml", StandardCharsets.UTF_8);
        }
        this.logger = switch (platform) {
            case BUKKIT -> MoxBukkit.instance().getLogger();
            case BUNGEE -> MoxBungee.instance().getLogger();
        };
        this.logger.info("Plugin load complete");
    }

    @Override
    @NotNull
    public File getDataFolder() {
        return this.dataFolder;
    }

    @Override
    @NotNull
    public Logger getLogger() {
        return this.logger;
    }

    @NotNull
    public static PlatformPluginAccessor<MoxLib> getAccessor() {
        return switch (Platform.get()) {
            case BUKKIT -> MoxBukkit.instance();
            case BUNGEE -> MoxBungee.instance();
        };
    }

    @NotNull
    public static MoxLib instance() {
        return getAccessor().getAccess();
    }
}