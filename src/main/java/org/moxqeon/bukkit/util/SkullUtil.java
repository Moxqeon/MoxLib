package org.moxqeon.bukkit.util;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import org.bukkit.Bukkit;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.UUID;

/**
 * 头颅工具类。
 * <p>
 * 用于通过纹理 URL 为头颅元数据设置皮肤。
 */
public final class SkullUtil {

    private SkullUtil() {
        throw new IllegalStateException();
    }

    public static SkullMeta setSkinURL(@NotNull SkullMeta skullMeta, @NotNull String url) {
        String base64 = Base64.getEncoder()
                .encodeToString(("{\"textures\":{\"SKIN\":{\"url\":\"" + url + "\"}}}").getBytes(StandardCharsets.UTF_8));
        ProfileProperty property = new ProfileProperty("textures", base64);
        PlayerProfile playerProfile = skullMeta.getPlayerProfile();
        if (playerProfile == null) {
            playerProfile = Bukkit.createProfile(UUID.randomUUID());
        } else {
            playerProfile.removeProperty("textures");
        }
        playerProfile.setProperty(property);
        skullMeta.setPlayerProfile(playerProfile);
        return skullMeta;
    }
}