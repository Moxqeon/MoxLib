package org.moxqeon.bukkit.module.persistent;

import com.google.gson.JsonObject;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.bukkit.persistence.PersistentDataType;
import org.moxqeon.util.EncodeUtil;
import org.moxqeon.util.JsonUtil;

/**
 * JsonObject 持久化数据类型。
 *
 * 将 JsonObject 以 Base64 编码的字符串形式进行存储。
 */
public class PersistentJsonObject implements PersistentDataType<String, JsonObject> {

    public static final PersistentJsonObject INSTANCE = new PersistentJsonObject();

    @Override
    public Class<String> getPrimitiveType() {
        return String.class;
    }

    @Override
    public Class<JsonObject> getComplexType() {
        return JsonObject.class;
    }

    @Override
    public String toPrimitive(JsonObject jsonObject, PersistentDataAdapterContext persistentDataAdapterContext) {
        return EncodeUtil.base64Encode(JsonUtil.GSON.toJson(jsonObject));
    }

    @Override
    public JsonObject fromPrimitive(String s, PersistentDataAdapterContext persistentDataAdapterContext) {
        return JsonUtil.PARSER.parse(EncodeUtil.base64Decode(s)).getAsJsonObject();
    }
}