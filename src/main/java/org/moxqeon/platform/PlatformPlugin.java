package org.moxqeon.platform;

import org.jetbrains.annotations.NotNull;
import org.moxqeon.util.FileUtil;

import java.io.File;
import java.util.logging.Logger;

/**
 * 平台插件统一接口。
 * <p>
 * 抽象了不同平台插件共有的数据目录、配置文件与日志记录器。
 */
public interface PlatformPlugin {
    @NotNull
    File getDataFolder();

    @NotNull
    default File getConfigFile() {
        return FileUtil.subFile(getDataFolder(), "config.yml");
    }

    @NotNull
    Logger getLogger();
}