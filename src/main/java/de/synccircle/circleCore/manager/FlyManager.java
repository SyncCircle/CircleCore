package de.synccircle.circleCore.manager;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FlyManager {

    private static final List<UUID> flyingPlayers = new ArrayList<>();

    public boolean isFlying(Player player) {
        return flyingPlayers.contains(player.getUniqueId());
    }

    public void setFlying(Player player, boolean value) {
        if(value) {
            if(!flyingPlayers.contains(player.getUniqueId())) {
                flyingPlayers.add(player.getUniqueId());
                player.setAllowFlight(true);
            }
        } else {
            flyingPlayers.remove(player.getUniqueId());
            player.setAllowFlight(false);
        }
    }

    public void shutdown() {
        for(Player player : Bukkit.getOnlinePlayers()) {
            if(this.isFlying(player)) {
                this.setFlying(player, false);
            }
        }
    }
}
