package com.boyninja1555.discordbotking;

import com.boyninja1555.discordbotking.commands.lib.BotC;
import com.boyninja1555.discordbotking.lib.ErrorHandler;
import com.boyninja1555.discordbotking.lib.RuntimeProperties;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BotCommands {
    private static final Map<String, BotC> cachedCommands = new HashMap<>();

    public static List<BotC> asList() {
        return new ArrayList<>(cachedCommands.values());
    }

    public static void register(Class<? extends BotC> commandClass) {
        try {
            BotC command = commandClass.getConstructor().newInstance();
            if (command.forStaff()) cachedCommands.put("!" + command.name(), command);
            else cachedCommands.put(command.name(), command);
        } catch (InvocationTargetException | InstantiationException | IllegalAccessException |
                 NoSuchMethodException ex) {
            ErrorHandler.warning("Could not register command named", commandClass.getName() + "!", ex);
        }
    }

    public static void handle(MessageReceivedEvent event) {
        String rawMessage = event.getMessage().getContentRaw().strip();
        if (!rawMessage.startsWith("!")) return;

        String[] commandParts = rawMessage.substring(1).split("\\s+");
        String commandName = commandParts[0].toLowerCase();
        long currentChannelId = event.getChannel().getIdLong();
        long staffChannelId = RuntimeProperties.staffCommandsChannelId();
        long publicChannelId = RuntimeProperties.commandsChannelId();

        BotC command = cachedCommands.values().stream().filter(c -> c.name().equalsIgnoreCase(commandName)).filter(c -> (c.forStaff() && currentChannelId == staffChannelId) || (!c.forStaff() && currentChannelId == publicChannelId)).findFirst().orElse(null);
        if (command == null) return;

        String[] commandArgs = new String[commandParts.length - 1];
        System.arraycopy(commandParts, 1, commandArgs, 0, commandArgs.length);
        command.execute(commandArgs, event);
    }
}
