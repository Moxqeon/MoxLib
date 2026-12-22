package org.moxqeon.bukkit.util;

import io.lumine.mythic.api.adapters.AbstractEntity;
import io.lumine.mythic.api.adapters.AbstractLocation;
import io.lumine.mythic.api.adapters.AbstractPlayer;
import io.lumine.mythic.api.config.MythicConfig;
import io.lumine.mythic.api.mobs.GenericCaster;
import io.lumine.mythic.api.mobs.MythicMob;
import io.lumine.mythic.api.skills.Skill;
import io.lumine.mythic.api.skills.SkillMetadata;
import io.lumine.mythic.bukkit.BukkitAdapter;
import io.lumine.mythic.bukkit.MythicBukkit;
import io.lumine.mythic.core.skills.MetaSkill;
import io.lumine.mythic.core.skills.SkillMetadataImpl;
import io.lumine.mythic.core.skills.SkillTriggers;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.bukkit.api.Constructor;

import java.util.HashSet;
import java.util.Optional;

/**
 * MythicMobs 相关工具类。
 * <p>
 * 提供神话生物类型判断、等级获取、技能冷却查询、技能释放
 * 以及 MythicMob 配置读取等辅助方法。
 */
public final class MythicUtil {

    private static final String NAMESPACE = "mythicmobs";

    private MythicUtil() {
        throw new IllegalStateException();
    }

    public static boolean isMythicMob(@NotNull Entity entity, @NotNull String type) {
        String mobType = entity.getPersistentDataContainer()
                .get(Constructor.namespacedKey(NAMESPACE, "type"), PersistentDataType.STRING);
        return mobType != null && mobType.equals(type);
    }

    public static int getMobLevel(@NotNull Entity entity) {
        Integer mobLevel = entity.getPersistentDataContainer()
                .get(Constructor.namespacedKey(NAMESPACE, "level"), PersistentDataType.INTEGER);
        return mobLevel != null ? mobLevel : 0;
    }

    public static float cooldownInSeconds(@NotNull Player player, @NotNull String skillName) {
        Optional<Skill> optionalSkill = MythicBukkit.inst().getSkillManager().getSkill(skillName);
        if (optionalSkill.isEmpty()) return -1f;
        MetaSkill skill = (MetaSkill) optionalSkill.get();
        return skill.getCooldown(new GenericCaster(BukkitAdapter.adapt(player)));
    }

    public static boolean castMythicSkill(@NotNull Player player, @NotNull String skillName, float skillPower, int skillMana) {
        AbstractPlayer abstractPlayer = BukkitAdapter.adapt(player);
        GenericCaster caster = new GenericCaster(abstractPlayer);
        Optional<Skill> optionalSkill = MythicBukkit.inst().getSkillManager().getSkill(skillName);
        if (optionalSkill.isEmpty()) return false;
        Skill skill = optionalSkill.get();
        SkillMetadata skillMetadata = new SkillMetadataImpl(
                SkillTriggers.API,
                caster,
                abstractPlayer,
                BukkitAdapter.adapt(player.getLocation()),
                new HashSet<AbstractEntity>(),
                new HashSet<AbstractLocation>(),
                skillPower
        );
        if (skill.isUsable(skillMetadata)) {
            skill.execute(skillMetadata);
            return true;
        } else return false;
    }

    public static boolean castMythicSkill(@NotNull Player player, @NotNull String skillName, float skillPower) {
        return castMythicSkill(player, skillName, skillPower, 0);
    }

    public static boolean castMythicSkill(@NotNull Player player, @NotNull String skillName, int skillMana) {
        return castMythicSkill(player, skillName, 1.0f, skillMana);
    }

    public static boolean castMythicSkill(@NotNull Player player, @NotNull String skillName) {
        return castMythicSkill(player, skillName, 1.0f, 0);
    }

    public static MythicConfig getConfig(@NotNull MythicMob mobType, @NotNull Plugin plugin) {
        return mobType.getConfig().getNestedConfig(plugin.getName());
    }
}