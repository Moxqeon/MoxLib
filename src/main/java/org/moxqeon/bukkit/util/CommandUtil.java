package org.moxqeon.bukkit.util;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.bukkit.api.CommandSenderType;

/**
 * 命令工具类。
 * <p>
 * 根据命令执行者类型（玩家 / 控制台 / 临时 OP）执行命令。
 */
public final class CommandUtil {

    private CommandUtil() {
        throw new IllegalStateException();
    }

    public static boolean runCommand(@NotNull CommandSender sender, @NotNull String command, @NotNull CommandSenderType senderType) {
        switch (senderType) {
            case CONSOLE:
                return Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);
            case OP: {
                if (sender.isOp()) return Bukkit.dispatchCommand(sender, command);
                sender.setOp(true);
                boolean result = Bukkit.dispatchCommand(sender, command);
                sender.setOp(false);
                return result;
            }
            case PLAYER:
                return Bukkit.dispatchCommand(sender, command);
        }
        throw new IllegalStateException();
    }
}