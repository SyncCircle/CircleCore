package de.synccircle.circleCore.listener;

import de.synccircle.circleCore.manager.FlyManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinListener implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if(FlyManager.isFlying(event.getPlayer()) && !event.getPlayer().hasPermission("circle.command.fly.self")) FlyManager.setFlying(event.getPlayer(), false);
    }
}
