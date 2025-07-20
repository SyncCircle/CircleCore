package de.synccircle.circlecore.config;

import de.synccircle.circledeveloperapi.config.MainMessage;
import de.synccircle.circledeveloperapi.util.StringUtil;
import lombok.Getter;
import lombok.Setter;

@Getter
public enum Message {

    COMMAND_ENDERCHEST_HELP(new String[]{"&7Nutze: /enderchest", "&7Nutze: /enderchest <spieler>"}),

    COMMAND_FEED_HELP(new String[]{"&7Nutze: /feed", "&7Nutze: /feed <spieler>"}),
    COMMAND_FEED_SUCCESS_SELF(new String[]{"&7Du wurdest gefüttert."}),
    COMMAND_FEED_SUCCESS_OTHER(new String[]{"&7Du hast &d%player% &7gefüttert."}),
    COMMAND_FEED_SUCCESS_ALL(new String[]{"&7Du hast alle Spieler gefüttert."}),

    COMMAND_FLY_HELP(new String[]{"&7Nutze: /fly", "&7Nutze: /fly <spieler>"}),
    COMMAND_FLY_ON_SELF(new String[]{"&7Du bist nun im Flugmodus."}),
    COMMAND_FLY_OFF_SELF(new String[]{"&7Du bist nun nicht mehr im Flugmodus."}),
    COMMAND_FLY_FAILED_SELF(new String[]{"&7Du bist im &dKreativmodus&7, weshalb du nicht den Flugmodus ändern kannst."}),
    COMMAND_FLY_ON_OTHER(new String[]{"&7Der Spieler &d%player% &7ist nun im Flugmodus."}),
    COMMAND_FLY_OFF_OTHER(new String[]{"&7Der Spieler &d%player% &7ist nun nicht mehr im Flugmodus."}),
    COMMAND_FLY_FAILED_OTHER(new String[]{"&7Der Spieler &d%player% ist im &dKreativmodus&7, weshalb du nicht den Flugmodus ändern kannst."}),

    COMMAND_GAMEMODE_HELP(new String[]{"&7Nutze: /gamemode <gamemode>", "&7Nutze: /gamemode <gamemode> <spieler>"}),
    COMMAND_GAMEMODE_INVALID(new String[]{"&7Dieser Gamemode ist ungültig. Meinst du: &d%suggestion%"}),
    COMMAND_GAMEMODE_CHANGED_SELF(new String[]{"&7Du bist nun im &d%gamemode%&7."}),
    COMMAND_GAMEMODE_CHANGED_OTHER(new String[]{"&7Du hast &d%player% &7in den &d%gamemode% &7gesetzt."}),

    COMMAND_HEAL_HELP(new String[]{"&7Nutze: /heal", "&7Nutze: /heal <spieler>"}),
    COMMAND_HEAL_SUCCESS_SELF(new String[]{"&7Du wurdest geheilt."}),
    COMMAND_HEAL_SUCCESS_OTHER(new String[]{"&7Du hast &d%player% &7geheilt."}),
    COMMAND_HEAL_SUCCESS_ALL(new String[]{"&7Du hast alle Spieler geheilt."}),

    COMMAND_INVENTORYSEE_HELP(new String[]{"&7Nutze: /inventorysee <spieler>"});

    private final String[] defaultMessage;

    @Setter
    private String[] message;

    Message(String[] defaultMessage) {
        this.defaultMessage = defaultMessage;
    }

    public static String getMessageWithPrefix(Message message) {
        return StringUtil.convertLegacyToMiniMessage(MainMessage.PREFIX.get() + message.get());
    }

    public static String getHelpMessage(Message message) {
        StringBuilder helpMessage = new StringBuilder(MainMessage.PREFIX.get() + MainMessage.LINE.get() + "\n");
        for(String var1000 : message.getMessage()) {
           helpMessage.append(MainMessage.PREFIX.get()).append(var1000).append("\n");
        }
        helpMessage.append(MainMessage.PREFIX.get()).append(MainMessage.LINE.get());
        helpMessage = new StringBuilder(StringUtil.convertLegacyToMiniMessage(helpMessage.toString()));
        return helpMessage.toString();
    }

    public String get() {
        return this.message[0];
    }
}
