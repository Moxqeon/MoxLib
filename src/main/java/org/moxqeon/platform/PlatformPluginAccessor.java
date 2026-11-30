package org.moxqeon.platform;

import org.moxqeon.api.Accessor;

/**
 * 平台插件访问器接口。
 * <p>
 * 定义对指定平台插件实例 {@code P} 的访问能力。
 */
public interface PlatformPluginAccessor<P extends PlatformPlugin> extends Accessor<P> {
}