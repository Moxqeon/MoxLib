package org.moxqeon.bukkit.module.scoreboard;

import org.bukkit.entity.Player;
import org.moxqeon.bukkit.MoxBukkit;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 计分板管理器。
 *
 * 维护玩家当前显示的计分板，并提供获取与创建计分板的方法。
 */
public class ScoreboardManager {

    private final MoxBukkit moxBukkit;
    private final Map<UUID, Scoreboard> displayedScoreboards = new ConcurrentHashMap<>();

    public ScoreboardManager(MoxBukkit moxBukkit) {
        this.moxBukkit = moxBukkit;
    }

    public void addBoard(Scoreboard scoreboard) {
        this.displayedScoreboards.put(scoreboard.player().getUniqueId(), scoreboard);
        if (scoreboard.isHidden()) scoreboard.show();
    }

    public void removeBoard(Scoreboard scoreboard) {
        this.displayedScoreboards.remove(scoreboard.player().getUniqueId());
        if (!scoreboard.isHidden()) scoreboard.hide();
    }

    public Scoreboard getBoard(Player player) {
        return this.displayedScoreboards.get(player.getUniqueId());
    }

    public Scoreboard getOrCreateBoard(Player player) {
        Scoreboard scoreboard = getBoard(player);
        return scoreboard != null ? scoreboard : new Scoreboard(this.moxBukkit, player);
    }
}