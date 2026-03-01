package com.boyninja1555.discordbotking;

import com.boyninja1555.discordbotking.commands.HelpC;
import com.boyninja1555.discordbotking.commands.staff.HelpSC;
import com.boyninja1555.discordbotking.commands.staff.RoleNickSyncSC;
import com.boyninja1555.discordbotking.features.RoleNickSync;
import com.boyninja1555.discordbotking.lib.PersistentData;
import com.boyninja1555.discordbotking.lib.RuntimeProperties;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.events.guild.member.GuildMemberJoinEvent;
import net.dv8tion.jda.api.events.guild.member.GuildMemberRoleAddEvent;
import net.dv8tion.jda.api.events.guild.member.GuildMemberRoleRemoveEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.utils.ChunkingFilter;
import net.dv8tion.jda.api.utils.MemberCachePolicy;

public class KingBot extends ListenerAdapter {

    public void init() {
        // Help
        BotCommands.register(HelpC.class);
        BotCommands.register(HelpSC.class);

        // Role management
        BotCommands.register(RoleNickSyncSC.class);
    }

    // Role syncing

    @Override
    public void onGuildMemberJoin(GuildMemberJoinEvent event) {
        RoleNickSync.syncFor(event.getGuild(), event.getUser());
    }

    @Override
    public void onGuildMemberRoleAdd(GuildMemberRoleAddEvent event) {
        RoleNickSync.syncFor(event.getGuild(), event.getUser());
    }

    @Override
    public void onGuildMemberRoleRemove(GuildMemberRoleRemoveEvent event) {
        RoleNickSync.syncFor(event.getGuild(), event.getUser());
    }

    // Command detection

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;
        long channelId = event.getChannel().getIdLong();
        if (channelId != RuntimeProperties.commandsChannelId() && channelId != RuntimeProperties.staffCommandsChannelId())
            return;

        BotCommands.handle(event);
    }

    private static JDA bot;

    public static JDA bot() {
        return bot;
    }

    static void main() {
        RuntimeProperties.init();
        PersistentData.load();
        KingBot kingBot = new KingBot();
        bot = JDABuilder.createDefault(RuntimeProperties.botToken()).enableIntents(GatewayIntent.MESSAGE_CONTENT, GatewayIntent.GUILD_MEMBERS).setMemberCachePolicy(MemberCachePolicy.ALL).setChunkingFilter(ChunkingFilter.ALL).setActivity(Activity.playing("Obeying your every command")).addEventListeners(kingBot).build();
        kingBot.init();
    }
}
