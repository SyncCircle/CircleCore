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

public class InventorySeeCommand implements CommandExecutor {

    private final CircleCore plugin;

    public InventorySeeCommand(CircleCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if(!sender.hasPermission("circle.command.inventorysee")) {
            sender.sendMessage(MiniMessage.miniMessage().deserialize(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION)));
            return true;
        }

        if(!(sender instanceof Player player)) return true;

        if(args.length == 1) {
            Player target = this.plugin.getServer().getPlayer(args[0]);
            if(target == null) {
                sender.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(MainMessage.getMessageWithPrefix(MainMessage.INVALID_PLAYER), Map.of("%suggestion%", new ComparisonUtil<>(args[0], this.plugin.getServer().getOnlinePlayers(), Player::getName).getBestMatch()))));
                return true;
            }

            player.openInventory(target.getInventory());
            return true;
        }

        player.sendMessage(MiniMessage.miniMessage().deserialize(Message.getMessageWithPrefix(Message.COMMAND_INVENTORYSEE_HELP)));
        return true;
    }
}
