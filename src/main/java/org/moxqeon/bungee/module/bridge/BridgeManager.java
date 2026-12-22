package org.moxqeon.bungee.module.bridge;

import com.google.gson.JsonObject;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.util.JsonUtil;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * 桥接管理器。
 * <p>
 * 用于处理 Bungee 插件消息，并将消息数据分发到已注册的处理器。
 */
public class BridgeManager implements Listener {

    private final Map<String, Consumer<JsonObject>> handlerMap = new HashMap<>();

    @EventHandler
    public void onMessage(PluginMessageEvent event) {
        BridgePack pack = JsonUtil.GSON.fromJson(new String(event.getData(), StandardCharsets.UTF_8), BridgePack.class);
        handlerMap.get(pack.handler).accept(pack.data);
    }

    public void registerHandler(@NotNull String handler, @NotNull Consumer<JsonObject> consumer) {
        handlerMap.put(handler, consumer);
    }

    /**
     * 桥接消息数据包，包含处理器标识与消息数据。
     */
    public static final class BridgePack {

        public String handler;

        public JsonObject data;
    }
}