package org.moxqeon.bungee.module.script;

import net.md_5.bungee.config.Configuration;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.MoxLib;
import org.moxqeon.module.script.ProxyEngine;

public class ProxyEngineBungee extends ProxyEngine<String> {
    public ProxyEngineBungee() {
        super(MoxLib.class);
    }
    public void importClass(@NotNull Configuration config) throws ClassNotFoundException {
        for (String key : config.getKeys())
            importClass(key, config.getString(key));
    }
}
