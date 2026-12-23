package org.moxqeon.module.script;

import org.moxqeon.MoxLib;

/**
 * 简单代理引擎。
 * <p>
 */
public class SimpleProxyEngine<T> extends ProxyEngine<T> {
    public SimpleProxyEngine() {
        super(MoxLib.class);
    }
}