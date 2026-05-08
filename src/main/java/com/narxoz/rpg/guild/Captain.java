package com.narxoz.rpg.guild;

public class Captain extends GuildMember {

    public Captain(String name,
                   GuildMediator mediator) {
        super(name, mediator);
    }

    public void giveOrder(String text) {

        getMediator().dispatch(
                "orders",
                this,
                text
        );
    }

    @Override
    public void receive(String topic,
                        GuildMember from,
                        String payload) {

        System.out.println(getName()
                + " received "
                + topic
                + " from "
                + from.getName());
    }
}
