package de.synccircle.circlecore.command;

import de.synccircle.circlecore.CircleCore;
import de.synccircle.circlecore.config.Message;
import de.synccircle.circledeveloperapi.config.MainMessage;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.attribute.Attribute;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class HealAllCommand implements CommandExecutor {

    private final CircleCore plugin;

    public HealAllCommand(CircleCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if(!sender.hasPermission("circle.command.heal.all")) {
            sender.sendMessage(MiniMessage.miniMessage().deserialize(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION)));
            return true;
        }

        for(Player player : this.plugin.getServer().getOnlinePlayers()) {
            player.setHealth(player.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue());
            player.sendMessage(MiniMessage.miniMessage().deserialize(Message.getMessageWithPrefix(Message.COMMAND_HEAL_SUCCESS_SELF)));
        }
        sender.sendMessage(MiniMessage.miniMessage().deserialize(Message.getMessageWithPrefix(Message.COMMAND_HEAL_SUCCESS_ALL)));
        return true;
    }
}
