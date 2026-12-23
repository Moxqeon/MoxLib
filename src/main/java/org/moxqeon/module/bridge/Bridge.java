package org.moxqeon.module.bridge;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.InvocationTargetException;
import java.util.function.Consumer;

public abstract class Bridge {
    public abstract void sendData(@NotNull String channel, @NotNull JsonObject data);

    public abstract void registerChannel(@NotNull String channel, @NotNull Consumer<JsonObject> consumer);

    public static Bridge createBridge(@NotNull String className) {
        try {
            return Class.forName(className).asSubclass(Bridge.class).getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException e) {
            throw new IllegalStateException("Failed to instantiate bridge: " + className, e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
}
