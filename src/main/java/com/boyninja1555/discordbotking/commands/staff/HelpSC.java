package com.boyninja1555.discordbotking.commands.staff;

import com.boyninja1555.discordbotking.BotCommands;
import com.boyninja1555.discordbotking.commands.lib.BotC;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class HelpSC extends BotC {

    @Override
    public @NotNull String name() {
        return "help";
    }

    @Override
    public @NotNull String description() {
        return "(This message) explains how to use staff commands";
    }

    @Override
    public boolean forStaff() {
        return true;
    }

    @Override
    public void execute(String[] args, MessageReceivedEvent event) {
        List<String> messageLines = new ArrayList<>();
        messageLines.add("**] Staff Command Help**");

        for (BotC command : BotCommands.asList().stream().filter(BotC::forStaff).toList())
            messageLines.add("`!" + command.name() + "` — " + command.description());

        event.getChannel().sendMessage(String.join("\n", messageLines)).queue();
    }
}
