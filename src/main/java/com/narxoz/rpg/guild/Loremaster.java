package com.narxoz.rpg.guild;

public class Loremaster extends GuildMember {

    public Loremaster(String name,
                      GuildMediator mediator) {
        super(name, mediator);
    }

    public void studyLore(String text) {

        getMediator().dispatch(
                "lore",
                this,
                text
        );
    }

    @Override
    public void receive(String topic,
                        GuildMember from,
                        String payload) {

        if (topic.equals("lore")
                || topic.equals("curse")) {

            System.out.println(getName()
                    + ": Ancient texts discovered.");
        }
    }
}
