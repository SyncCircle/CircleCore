package de.synccircle.circleCore.command;

import de.synccircle.circleCore.CircleCore;
import de.synccircle.circleCore.config.Message;
import de.synccircle.circledeveloperapi.config.MainMessage;
import de.synccircle.circledeveloperapi.util.ComparisonUtil;
import de.synccircle.circledeveloperapi.util.StringUtil;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.attribute.Attribute;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class HealCommand implements CommandExecutor {

    private final CircleCore plugin;

    public HealCommand(CircleCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if(!sender.hasPermission("circle.command.heal")) {
            sender.sendMessage(MiniMessage.miniMessage().deserialize(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION)));
            return true;
        }

        //Heal self
        if(args.length == 0) {
            if(!(sender instanceof Player player)) return true;

            if(!player.hasPermission("circle.command.heal.self")) {
                player.sendMessage(MiniMessage.miniMessage().deserialize(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION)));
                return true;
            }

            player.setHealth(player.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue());
            player.sendMessage(MiniMessage.miniMessage().deserialize(Message.getMessageWithPrefix(Message.COMMAND_HEAL_SUCCESS_SELF)));
            return true;
        }

        //Heal other
        if(args.length == 1) {
            if(!sender.hasPermission("circle.command.heal.other")) {
                sender.sendMessage(MiniMessage.miniMessage().deserialize(MainMessage.getMessageWithPrefix(MainMessage.NO_PERMISSION)));
                return true;
            }

            Player target = this.plugin.getServer().getPlayer(args[0]);
            if(target == null) {
                sender.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(MainMessage.getMessageWithPrefix(MainMessage.INVALID_PLAYER), Map.of("%suggestion%", new ComparisonUtil<>(args[0], this.plugin.getServer().getOnlinePlayers(), Player::getName).getBestMatch()))));
                return true;
            }

            target.setHealth(target.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue());
            target.sendMessage(MiniMessage.miniMessage().deserialize(Message.getMessageWithPrefix(Message.COMMAND_HEAL_SUCCESS_SELF)));
            sender.sendMessage(MiniMessage.miniMessage().deserialize(StringUtil.replacePlaceholder(Message.getMessageWithPrefix(Message.COMMAND_HEAL_SUCCESS_OTHER), Map.of("%player%", target.getName()))));
            return true;
        }
        sender.sendMessage(MiniMessage.miniMessage().deserialize(Message.getHelpMessage(Message.COMMAND_HEAL_HELP)));
        return true;
    }
}
