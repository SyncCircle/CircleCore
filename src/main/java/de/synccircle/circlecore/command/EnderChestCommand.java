package de.synccircle.circlecore.command;

import de.synccircle.circlecore.CircleCore;
import de.synccircle.circlecore.config.Message;
import de.synccircle.circledeveloperapi.config.MainMessage;
import de.synccircle.circledeveloperapi.util.ComparisonUtil;
import de.synccircle.circledeveloperapi.util.StringUtil;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class EnderChestCommand implements CommandExecutor {

    private final CircleCore plugin;

    public EnderChestCommand(CircleCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if(!sender.hasPermission("circle.command.enderchest")) {
            sender.sendMessage(MiniMessage.miniMessage().deserialize(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION)));
            return true;
        }

        if(!(sender instanceof Player player)) return true;

        //Enderchest self
        if(args.length == 0) {
            if(!player.hasPermission("circle.command.enderchest.self")) {
                player.sendMessage(MiniMessage.miniMessage().deserialize(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION)));
                return true;
            }

            player.openInventory(player.getEnderChest());
            return true;
        }

        //Enderchest other
        if(args.length == 1) {
            if(!player.hasPermission("circle.command.enderchest.other")) {
                player.sendMessage(MiniMessage.miniMessage().deserialize(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION)));
                return true;
            }

            Player target = this.plugin.getServer().getPlayer(args[0]);
            if(target == null) {
                sender.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(MainMessage.getMessageWithPrefix(MainMessage.INVALID_PLAYER), Map.of("%suggestion%", new ComparisonUtil<>(args[0], this.plugin.getServer().getOnlinePlayers(), Player::getName).getBestMatch()))));
                return true;
            }

            player.openInventory(target.getEnderChest());
            return true;
        }

        player.sendMessage(MiniMessage.miniMessage().deserialize(Message.getMessageWithPrefix(Message.COMMAND_ENDERCHEST_HELP)));
        return true;
    }
}
