package com.narxoz.rpg.quest;

import java.util.ArrayList;
import java.util.List;

public class QuestLog {

    private final List<Quest> quests = new ArrayList<>();

    public void addQuest(Quest quest) {
        quests.add(quest);
    }

    protected List<Quest> snapshot() {
        return new ArrayList<>(quests);
    }

    public QuestIterator ordered() {
        return new OrderedQuestIterator(snapshot());
    }

    public QuestIterator reverse() {
        return new ReverseQuestIterator(snapshot());
    }

    public QuestIterator priorityAtLeast(QuestPriority priority) {
        return new PriorityQuestIterator(snapshot(), priority);
    }

    public QuestIterator rewardSorted() {
        return new RewardSortedQuestIterator(snapshot());
    }
}
