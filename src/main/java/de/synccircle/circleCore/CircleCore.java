package de.synccircle.circleCore;

import de.synccircle.circleCore.command.*;
import de.synccircle.circleCore.listener.PlayerJoinListener;
import de.synccircle.circleCore.manager.FlyManager;
import de.synccircle.circleCore.service.MessageService;
import de.synccircle.circledeveloperapi.CircleDeveloperAPI;
import de.synccircle.circledeveloperapi.util.Command;
import org.bukkit.plugin.java.JavaPlugin;

public final class CircleCore extends JavaPlugin {

    private MessageService messageService;

    @Override
    public void onEnable() {
        this.messageService = new MessageService(this);

        this.init();
    }

    @Override
    public void onDisable() {
        new FlyManager().shutdown();
    }

    private void init() {
        this.messageService.load();

        this.getServer().getPluginManager().registerEvents(new PlayerJoinListener(), this);

        CircleDeveloperAPI.getInstance().getCommandService().registerCommand(new Command(this, "enderchest", new EnderChestCommand(this)));

        CircleDeveloperAPI.getInstance().getCommandService().registerCommand(new Command(this, "feedall", new FeedAllCommand(this)));
        CircleDeveloperAPI.getInstance().getCommandService().registerCommand(new Command(this, "feed", new FeedCommand(this)));

        CircleDeveloperAPI.getInstance().getCommandService().registerCommand(new Command(this, "fly", new FlyCommand(this)));

        CircleDeveloperAPI.getInstance().getCommandService().registerCommand(new Command(this, "gamemode", new GamemodeCommand(this)));

        CircleDeveloperAPI.getInstance().getCommandService().registerCommand(new Command(this, "healall", new HealAllCommand(this)));
        CircleDeveloperAPI.getInstance().getCommandService().registerCommand(new Command(this, "heal", new HealCommand(this)));
    }
}
