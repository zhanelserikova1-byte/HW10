package com.narxoz.rpg.council;

import com.narxoz.rpg.quest.*;

public class CouncilEngine {

    public CouncilRunResult runCouncil(QuestLog log) {

        int count = 0;

        System.out.println("\n=== ORDERED QUESTS ===");

        QuestIterator ordered = log.ordered();

        while (ordered.hasNext()) {

            Quest q = ordered.next();

            System.out.println(q);

            count++;
        }

        System.out.println("\n=== REVERSE QUESTS ===");

        QuestIterator reverse = log.reverse();

        while (reverse.hasNext()) {
            System.out.println(reverse.next());
        }

        System.out.println("\n=== HIGH PRIORITY ===");

        QuestIterator urgent =
                log.priorityAtLeast(
                        QuestPriority.HIGH
                );

        while (urgent.hasNext()) {
            System.out.println(urgent.next());
        }

        System.out.println("\n=== REWARD SORTED ===");

        QuestIterator rewards =
                log.rewardSorted();

        while (rewards.hasNext()) {
            System.out.println(rewards.next());
        }

        return new CouncilRunResult(count);
    }
}
