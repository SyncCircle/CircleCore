package de.synccircle.circleCore.command;

import de.synccircle.circleCore.CircleCore;
import de.synccircle.circleCore.config.Message;
import de.synccircle.circledeveloperapi.config.MainMessage;
import de.synccircle.circledeveloperapi.util.ComparisonUtil;
import de.synccircle.circledeveloperapi.util.StringUtil;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public class GamemodeCommand implements CommandExecutor {

    private final CircleCore plugin;

    public GamemodeCommand(CircleCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if(!commandSender.hasPermission("circle.command.gamemode")) {
            commandSender.sendMessage(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION));
            return true;
        }

        GameMode gamemode = null;
        String gamemodeName = "";
        if(strings.length != 0) {
            switch (strings[0]) {
                case "survival", "0" -> {
                    gamemode = GameMode.SURVIVAL;
                    gamemodeName = "Überlebensmodus";
                }
                case "creative", "1" -> {
                    gamemode = GameMode.CREATIVE;
                    gamemodeName = "Kreativmodus";
                }
                case "adventure", "2" -> {
                    gamemode = GameMode.ADVENTURE;
                    gamemodeName = "Abenteuermodus";
                }
                case "spectator", "3" -> {
                    gamemode = GameMode.SPECTATOR;
                    gamemodeName = "Zuschauermodus";
                }
            }
        }

        //GameMode self
        if(strings.length == 1) {
            if(!(commandSender instanceof Player player)) return true;

            if(!player.hasPermission("circle.command.gamemode." + gamemode)) {
                player.sendMessage(MiniMessage.miniMessage().deserialize((MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION))));
                return true;
            }

            if(gamemode == null) {
                player.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(Message.getMessageWithPrefix(Message.COMMAND_GAMEMODE_INVALID), Map.of("%suggestion%", new ComparisonUtil<>(strings[0], List.of("0", "1", "2", "3", "survival", "creative", "adventure", "spectator")).getBestMatch()))));
                return true;
            }

            player.setGameMode(gamemode);
            player.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(Message.getMessageWithPrefix(Message.COMMAND_GAMEMODE_CHANGED), Map.of("%gamemode%", gamemodeName))));
            return true;
        }

        //GameMode other
        if(strings.length == 2) {
            if(!commandSender.hasPermission("circle.command.gamemode." + gamemode + ".other")) {
                commandSender.sendMessage(MiniMessage.miniMessage().deserialize(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION)));
                return true;
            }

            if(gamemode == null) {
                commandSender.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(Message.getMessageWithPrefix(Message.COMMAND_GAMEMODE_INVALID), Map.of("%suggestion%", new ComparisonUtil<>(strings[0], List.of("0", "1", "2", "3", "survival", "creative", "adventure", "spectator")).getBestMatch()))));
                return true;
            }

            Player target = this.plugin.getServer().getPlayer(strings[1]);
            if(target == null) {
                commandSender.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(Message.getMessageWithPrefix(Message.COMMAND_GAMEMODE_INVALID_PLAYER), Map.of("%suggestion%", new ComparisonUtil<>(strings[1], this.plugin.getServer().getOnlinePlayers(), Player::getName).getBestMatch()))));
                return true;
            }

            target.setGameMode(gamemode);
            target.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(Message.getMessageWithPrefix(Message.COMMAND_GAMEMODE_CHANGED), Map.of("%gamemode%", gamemodeName))));
            commandSender.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(Message.getMessageWithPrefix(Message.COMMAND_GAMEMODE_CHANGED_OTHER), Map.of("%player%", target.getName(), "%gamemode%", gamemodeName))));
            return true;
        }
        commandSender.sendMessage(MiniMessage.miniMessage().deserialize(Message.getHelpMessage(Message.COMMAND_GAMEMODE_HELP)));
        return true;
    }
}
