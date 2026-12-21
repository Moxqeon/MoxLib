package org.moxqeon.bukkit.api.compound;

import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.potion.PotionEffect;
import org.moxqeon.api.compound.ParsableCompound;

/**
 * 药水效果序列化数据。
 * <p>
 * 用于在字符串与 PotionEffect 之间进行序列化与反序列化，
 * 依次存储药水类型、持续时间、等级、是否环境以及是否显示粒子。
 */
public class PotionCompound extends ParsableCompound<PotionEffect> {

    public PotionCompound(PotionEffect potionEffect) {
        super(
                potionEffect.getType().getKey().toString(),
                String.valueOf(potionEffect.getDuration()),
                String.valueOf(potionEffect.getAmplifier()),
                String.valueOf(potionEffect.isAmbient()),
                String.valueOf(potionEffect.hasParticles())
        );
    }

    public PotionCompound(String compound, String split) {
        super(compound, split);
    }

    public PotionCompound(String compound) {
        super(compound);
    }

    @Override
    public PotionEffect parse() {
        return new PotionEffect(
                Registry.POTION_EFFECT_TYPE.get(NamespacedKey.fromString(get(0))),
                Integer.parseInt(get(1)),
                Integer.parseInt(get(2)),
                Boolean.parseBoolean(get(3)),
                Boolean.parseBoolean(get(4))
        );
    }
}