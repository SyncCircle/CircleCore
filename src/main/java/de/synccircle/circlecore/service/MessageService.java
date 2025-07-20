package de.synccircle.circlecore.service;

import de.synccircle.circlecore.config.Message;
import de.synccircle.circledeveloperapi.CircleDeveloperAPI;
import de.synccircle.circledeveloperapi.util.Configuration;
import org.bukkit.plugin.Plugin;

import java.io.IOException;

public class MessageService {

    private final Plugin plugin;

    public MessageService(Plugin plugin) {
        this.plugin = plugin;
    }

    public void load() {
        for(Message message : Message.values()) {
            Configuration configuration;
            try {
                configuration = CircleDeveloperAPI.getInstance().getConfigService().loadMessageConfig(this.plugin.getName());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if(configuration.configuration().getString(message.name().toLowerCase()) == null) {
                configuration.configuration().set(message.name().toLowerCase(), message.getDefaultMessage());
                try {
                    configuration.configuration().save(configuration.file());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                message.setMessage(message.getDefaultMessage());
                continue;
            }
            message.setMessage(configuration.configuration().getStringList(message.name().toLowerCase()).toArray(new String[0]));
        }
    }
}
