package com.narxoz.rpg;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.council.CouncilEngine;
import com.narxoz.rpg.council.CouncilRunResult;
import com.narxoz.rpg.guild.*;
import com.narxoz.rpg.quest.*;

public class Main {

    public static void main(String[] args) {

        Hero hero1 =
                new Hero("Arthas", 120);

        Hero hero2 =
                new Hero("Luna", 90);

        System.out.println(hero1);
        System.out.println(hero2);

        QuestLog log = new QuestLog();

        log.addQuest(new Quest(
                "Goblin Hunt",
                QuestPriority.LOW,
                100
        ));

        log.addQuest(new Quest(
                "Escort Caravan",
                QuestPriority.NORMAL,
                250
        ));

        log.addQuest(new Quest(
                "Dragon Cave",
                QuestPriority.URGENT,
                1000
        ));

        log.addQuest(new Quest(
                "Ancient Curse",
                QuestPriority.HIGH,
                700
        ));

        log.addQuest(new Quest(
                "Bandit Camp",
                QuestPriority.NORMAL,
                400
        ));

        GuildMediator hall = new GuildHall();

        Quartermaster q =
                new Quartermaster(
                        "Borin",
                        hall
                );

        Scout s =
                new Scout(
                        "Valeera",
                        hall
                );

        Healer h =
                new Healer(
                        "Anduin",
                        hall
                );

        Captain c =
                new Captain(
                        "Ragnar",
                        hall
                );

        Loremaster l =
                new Loremaster(
                        "Medivh",
                        hall
                );

        c.giveOrder(
                "Prepare for campaign"
        );

        s.scoutArea(
                "Enemy tracks north"
        );

        q.requestSupplies(
                "Need food and arrows"
        );

        h.healTeam(
                "Healing potions ready"
        );

        l.studyLore(
                "Curse detected"
        );

        CouncilEngine engine =
                new CouncilEngine();

        CouncilRunResult result =
                engine.runCouncil(log);

        System.out.println(result);
    }
}