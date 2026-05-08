package com.narxoz.rpg.guild;

import java.util.ArrayList;
import java.util.List;

public class GuildHall implements GuildMediator {

    private final List<GuildMember> members = new ArrayList<>();

    @Override
    public void register(GuildMember member) {
        members.add(member);
    }

    @Override
    public void dispatch(String topic,
                         GuildMember from,
                         String payload) {

        System.out.println("\n[GuildHall] "
                + from.getName()
                + " sent topic: "
                + topic);

        for (GuildMember member : members) {

            if (member != from) {
                member.receive(topic, from, payload);
            }
        }
    }
}
