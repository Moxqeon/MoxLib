package org.moxqeon.module.script;

import org.bukkit.NamespacedKey;
import org.moxqeon.MoxLib;

/**
 * 简单代理引擎。
 * <p>
 */
public final class SimpleProxyEngine extends ProxyEngine<NamespacedKey> {
    public SimpleProxyEngine() {
        super(MoxLib.class);
    }
}