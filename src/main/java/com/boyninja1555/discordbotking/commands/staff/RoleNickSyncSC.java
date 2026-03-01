package com.boyninja1555.discordbotking.commands.staff;

import com.boyninja1555.discordbotking.commands.lib.BotC;
import com.boyninja1555.discordbotking.features.RoleNickSync;
import net.dv8tion.jda.api.entities.IMentionable;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class RoleNickSyncSC extends BotC {

    @Override
    public @NotNull String name() {
        return "rolenicksync";
    }

    @Override
    public @NotNull String description() {
        return "Syncs someone's nickname with their role, don't specify a username to sync all users (may cause minor lag)";
    }

    @Override
    public boolean forStaff() {
        return true;
    }

    @Override
    public void execute(String[] args, MessageReceivedEvent event) {
        if (args.length != 1) {
            ArrayList<Member> notSynced = new ArrayList<>();
            boolean fullySynced = RoleNickSync.syncAll(event.getGuild(), notSynced);
            if (fullySynced)
                event.getChannel().sendMessage("Everyone's nicknames were synced with their roles!").queue();
            else
                event.getChannel().sendMessage("Most users' nicknames were synced with their roles! The following could not be synced:\n" + String.join("\n", notSynced.stream().map(IMentionable::getAsMention).toList().toArray(new String[0]))).queue();

            return;
        }

        event.getGuild().findMembers(m -> m.getUser().getName().equalsIgnoreCase(args[0])).onSuccess(members -> {
            if (members.isEmpty()) {
                event.getChannel().sendMessage("Nobody was found with that username! Please ensure you didn't input a display or bot.").queue();
                return;
            }

            Member target = members.getFirst();
            boolean synced = RoleNickSync.syncFor(event.getGuild(), target.getUser());
            if (synced)
                event.getChannel().sendMessage("Synced the nickname of " + target.getAsMention() + " with their role").queue();
            else
                event.getChannel().sendMessage("The nickname of " + target.getAsMention() + " was not synced with their role! There was likely a permission issue. Try manually changing their nickname to `" + RoleNickSync.syncedOf("Expected Role", target.getUser()) + "`").queue();
        });
    }
}
