package com.boyninja1555.discordbotking.commands;

import com.boyninja1555.discordbotking.BotCommands;
import com.boyninja1555.discordbotking.commands.lib.BotC;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class HelpC extends BotC {

    @Override
    public @NotNull String name() {
        return "help";
    }

    @Override
    public @NotNull String description() {
        return "(This message) explains how to use commands";
    }

    @Override
    public boolean forStaff() {
        return false;
    }

    @Override
    public void execute(String[] args, MessageReceivedEvent event) {
        List<String> messageLines = new ArrayList<>();
        messageLines.add("**] Command Help**");

        for (BotC command : BotCommands.asList().stream().filter(c -> !c.forStaff()).toList())
            messageLines.add("`!" + command.name() + "` — " + command.description());

        event.getChannel().sendMessage(String.join("\n", messageLines)).queue();
    }
}
