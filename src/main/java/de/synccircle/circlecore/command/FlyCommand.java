package de.synccircle.circlecore.command;

import de.synccircle.circlecore.CircleCore;
import de.synccircle.circlecore.config.Message;
import de.synccircle.circlecore.manager.FlyManager;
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

import java.util.Map;

public class FlyCommand implements CommandExecutor {

    private final CircleCore plugin;

    public FlyCommand(CircleCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if(!sender.hasPermission("circle.command.fly")) {
            sender.sendMessage(MiniMessage.miniMessage().deserialize(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION)));
            return true;
        }

        //Fly self
        if(args.length == 0) {
            if(!(sender instanceof Player player)) return true;

            if(!player.hasPermission("circle.command.fly.self")) {
                player.sendMessage(MiniMessage.miniMessage().deserialize(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION)));
                return true;
            }

            if(player.getGameMode() == GameMode.CREATIVE) {
                player.sendMessage(MiniMessage.miniMessage().deserialize(Message.getMessageWithPrefix(Message.COMMAND_FLY_FAILED_SELF)));
                return true;
            }

            if(!new FlyManager().isFlying(player)) {
                new FlyManager().setFlying(player, true);
                player.sendMessage(MiniMessage.miniMessage().deserialize(Message.getMessageWithPrefix(Message.COMMAND_FLY_ON_SELF)));
            } else {
                new FlyManager().setFlying(player, false);
                player.sendMessage(MiniMessage.miniMessage().deserialize(Message.getMessageWithPrefix(Message.COMMAND_FLY_OFF_SELF)));
            }
            return true;
        }

        //Fly other
        if(args.length == 1) {
            if(!sender.hasPermission("circle.command.fly.other")) {
                sender.sendMessage(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION));
                return true;
            }

            Player target = this.plugin.getServer().getPlayer(args[0]);
            if(target == null) {
                sender.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(MainMessage.getMessageWithPrefix(MainMessage.INVALID_PLAYER), Map.of("%suggestion%", new ComparisonUtil<>(args[0], this.plugin.getServer().getOnlinePlayers(), Player::getName).getBestMatch()))));
                return true;
            }

            if(target.getGameMode() == GameMode.CREATIVE) {
                sender.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(Message.getMessageWithPrefix(Message.COMMAND_FLY_FAILED_OTHER), Map.of("%player%", target.getName()))));
                return true;
            }

            if(!new FlyManager().isFlying(target)) {
                new FlyManager().setFlying(target, true);
                target.sendMessage(MiniMessage.miniMessage().deserialize(Message.getMessageWithPrefix(Message.COMMAND_FLY_ON_SELF)));
                sender.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(Message.getMessageWithPrefix(Message.COMMAND_FLY_ON_OTHER), Map.of("%player%", target.getName()))));
            } else {
                new FlyManager().setFlying(target, false);
                target.sendMessage(MiniMessage.miniMessage().deserialize(Message.getMessageWithPrefix(Message.COMMAND_FLY_OFF_SELF)));
                sender.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(Message.getMessageWithPrefix(Message.COMMAND_FLY_OFF_OTHER), Map.of("%player%", target.getName()))));
            }
            return true;
        }

        sender.sendMessage(MiniMessage.miniMessage().deserialize(Message.getHelpMessage(Message.COMMAND_FLY_HELP)));
        return true;
    }
}
