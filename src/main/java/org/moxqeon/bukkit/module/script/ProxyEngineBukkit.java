package org.moxqeon.bukkit.module.script;

import com.google.common.base.Preconditions;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.MoxLib;
import org.moxqeon.module.script.ProxyEngine;

public class ProxyEngineBukkit extends ProxyEngine<NamespacedKey> {
    public ProxyEngineBukkit() {
        super(MoxLib.class);
    }
    public void importClass(@NotNull ConfigurationSection config) throws ClassNotFoundException {
        for (String key : config.getKeys(false)) {
            importClass(key, Preconditions.checkNotNull(config.getString(key)));
        }
    }
}
