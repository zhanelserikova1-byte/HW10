package com.narxoz.rpg.guild;

public class Quartermaster extends GuildMember {

    public Quartermaster(String name,
                         GuildMediator mediator) {
        super(name, mediator);
    }

    public void requestSupplies(String text) {
        getMediator().dispatch(
                "supplies",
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
                    + ": Preparing supplies.");
        }
    }
}
