package org.moxqeon.bukkit.api.compound;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.moxqeon.api.compound.ParsableCompound;

/**
 * 坐标序列化数据。
 * <p>
 * 用于在字符串与 Location 之间进行序列化与反序列化，
 * 依次存储世界名称、X、Y、Z、俯仰角（pitch）以及偏航角（yaw）。
 */
public class LocationCompound extends ParsableCompound<Location> {

    public LocationCompound(Location location) {
        super(
                location.getWorld().getName(),
                String.valueOf(location.getX()),
                String.valueOf(location.getY()),
                String.valueOf(location.getZ()),
                String.valueOf(location.getPitch()),
                String.valueOf(location.getYaw())
        );
    }

    public LocationCompound(String compound, String split) {
        super(compound, split);
    }

    public LocationCompound(String compound) {
        super(compound);
    }

    @Override
    public Location parse() {
        if (size() < 6) {
            return new Location(
                    Bukkit.getWorld(get(0)),
                    Double.parseDouble(get(1)),
                    Double.parseDouble(get(2)),
                    Double.parseDouble(get(3))
            );
        } else {
            return new Location(
                    Bukkit.getWorld(get(0)),
                    Double.parseDouble(get(1)),
                    Double.parseDouble(get(2)),
                    Double.parseDouble(get(3)),
                    Float.parseFloat(get(4)),
                    Float.parseFloat(get(5))
            );
        }
    }
}