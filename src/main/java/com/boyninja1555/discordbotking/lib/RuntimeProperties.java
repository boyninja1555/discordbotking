package com.boyninja1555.discordbotking.lib;

import org.jetbrains.annotations.Nullable;

public class RuntimeProperties {
    private static @Nullable String botToken;
    private static long commandsChannelId;
    private static long staffCommandsChannelId;

    public static @Nullable String botToken() {
        return botToken;
    }

    public static long commandsChannelId() {
        return commandsChannelId;
    }

    public static long staffCommandsChannelId() {
        return staffCommandsChannelId;
    }

    public static void init() {
        String lBotToken = System.getenv("BOT_TOKEN");
        String lCommandsChannelId = System.getenv("COMMANDS_CHANNEL_ID");
        String lStaffCommandsChannelId = System.getenv("STAFF_COMMANDS_CHANNEL_ID");

        if (lBotToken == null || lBotToken.isEmpty()) {
            ErrorHandler.crash("Missing bot token! Please set the BOT_TOKEN environment variable, or the bot will not run.");
            return;
        }

        if (lCommandsChannelId == null || lCommandsChannelId.isEmpty()) {
            ErrorHandler.crash("Missing commands channel ID! Please set the COMMANDS_CHANNEL_ID environment variable, or the bot will not run.");
            return;
        }

        if (lStaffCommandsChannelId == null || lStaffCommandsChannelId.isEmpty()) {
            ErrorHandler.crash("Missing staff commands channel ID! Please set the STAFF_COMMANDS_CHANNEL_ID environment variable, or the bot will not run.");
            return;
        }

        botToken = lBotToken;
        commandsChannelId = Long.parseLong(lCommandsChannelId);
        staffCommandsChannelId = Long.parseLong(lStaffCommandsChannelId);
    }
}
