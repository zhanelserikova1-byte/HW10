package com.narxoz.rpg.guild;

public class Healer extends GuildMember {

    public Healer(String name,
                  GuildMediator mediator) {
        super(name, mediator);
    }

    public void healTeam(String text) {
        getMediator().dispatch(
                "healing",
                this,
                text
        );
    }

    @Override
    public void receive(String topic,
                        GuildMember from,
                        String payload) {

        if (topic.equals("battle")) {
            System.out.println(getName()
                    + ": Healing wounded heroes.");
        }
    }
}
