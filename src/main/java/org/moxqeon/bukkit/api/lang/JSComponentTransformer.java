package org.moxqeon.bukkit.api.lang;

import manifold.ext.props.rt.api.val;
import net.kyori.adventure.text.Component;
import org.moxqeon.bukkit.api.context.LanguageContext;
import org.moxqeon.module.script.JavaScriptFunction;

/**
 * 基于 JavaScript 函数的文本组件转换器。
 * <p>
 * 通过调用脚本中的 JavaScriptFunction 对文本组件进行转换，
 * 允许使用脚本动态处理本地化文本。
 */
public class JSComponentTransformer implements ComponentTransformer {

    @val JavaScriptFunction function;

    public JSComponentTransformer( JavaScriptFunction function) {
        this.function = function;
    }

    public JavaScriptFunction getFunction() {
        return function;
    }

    @Override
    public Component transform(Component component, LanguageContext context) {
        return function.<Component>invoke(component, context);
    }
}