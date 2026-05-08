package com.narxoz.rpg.guild;

public class Scout extends GuildMember {

    public Scout(String name,
                 GuildMediator mediator) {
        super(name, mediator);
    }

    public void scoutArea(String text) {
        getMediator().dispatch(
                "scouting",
                this,
                text
        );
    }

    @Override
    public void receive(String topic,
                        GuildMember from,
                        String payload) {

        if (topic.equals("orders")) {
            System.out.println(getName()
                    + ": Scouting route.");
        }
    }
}
