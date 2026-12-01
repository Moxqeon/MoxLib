package org.moxqeon.bukkit.module.persistent;

import org.bukkit.persistence.PersistentDataAdapterContext;
import org.bukkit.persistence.PersistentDataType;
import org.moxqeon.util.EncodeUtil;
import org.moxqeon.util.JsonUtil;

/**
 * 泛型 JSON 持久化数据类型基类。
 *
 * 将任意对象序列化为 JSON 后以 Base64 编码的字符串形式存储。
 *
 * @param <T> 被持久化对象的类型
 */
public abstract class PersistentJsonType<T> implements PersistentDataType<String, T> {

    protected final Class<T> tClass;

    protected PersistentJsonType(PersistentJsonTypeManager manager, Class<T> tClass) {
        this.tClass = tClass;
        manager.registerType(this);
    }

    @Override
    public Class<String> getPrimitiveType() {
        return String.class;
    }

    @Override
    public Class<T> getComplexType() {
        return tClass;
    }

    @Override
    public String toPrimitive(T t, PersistentDataAdapterContext persistentDataAdapterContext) {
        return EncodeUtil.encodeBase64(JsonUtil.GSON.toJson(t));
    }

    @Override
    public T fromPrimitive(String s, PersistentDataAdapterContext persistentDataAdapterContext) {
        return JsonUtil.GSON.fromJson(EncodeUtil.decodeBase64(s), tClass);
    }
}