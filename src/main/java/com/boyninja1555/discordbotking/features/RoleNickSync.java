package com.boyninja1555.discordbotking.features;

import com.boyninja1555.discordbotking.RoleHierarchy;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.Role;
import net.dv8tion.jda.api.entities.User;

import java.util.ArrayList;

public class RoleNickSync {

    public static String syncedOf(String role, User user) {
        return role + " | " + user.getGlobalName();
    }

    public static boolean syncFor(Guild guild, User user) {
        Member member = guild.getMember(user);
        Role highestRole = null;

        if (member == null) return false;
        int level = -1;
        for (Role role : member.getRoles()) {
            int index = RoleHierarchy.ROLES.indexOf(role.getIdLong());
            if (index > level) {
                level = index;
                highestRole = role;
            }
        }

        if (highestRole == null) return true;
        if (!guild.getSelfMember().canInteract(member)) return false;
        member.modifyNickname(syncedOf(highestRole.getName(), user)).queue();
        return true;
    }

    public static boolean syncAll(Guild guild, ArrayList<Member> notSynced) {
        boolean fullySynced = true;
        for (Member member : guild.getMembers().stream().filter(m -> !m.getUser().isBot()).toList()) {
            boolean synced = syncFor(guild, member.getUser());
            if (!synced) {
                notSynced.add(member);
                fullySynced = false;
            }
        }

        return fullySynced;
    }
}
