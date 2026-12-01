package org.moxqeon.bukkit.module.persistent;

import com.google.gson.JsonArray;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.util.EncodeUtil;
import org.moxqeon.util.JsonUtil;

/**
 * JsonArray 持久化数据类型。
 * <p>
 * 将 JsonArray 以 Base64 编码的字符串形式进行存储。
 */
public class PersistentJsonArray implements PersistentDataType<String, JsonArray> {

    public static final PersistentJsonArray INSTANCE = new PersistentJsonArray();

    @Override
    public Class<String> getPrimitiveType() {
        return String.class;
    }

    @Override
    public Class<JsonArray> getComplexType() {
        return JsonArray.class;
    }

    @Override
    public String toPrimitive(@NotNull JsonArray jsonArray, PersistentDataAdapterContext persistentDataAdapterContext) {
        return JsonUtil.GSON.toJson(jsonArray).encodeBase64();
    }

    @Override
    public JsonArray fromPrimitive(String s, PersistentDataAdapterContext persistentDataAdapterContext) {
        return JsonUtil.PARSER.parse(s.decodeBase64()).getAsJsonArray();
    }
}