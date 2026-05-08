package com.narxoz.rpg.quest;

public class Quest {

    private final String title;
    private final QuestPriority priority;
    private final int reward;

    public Quest(String title, QuestPriority priority, int reward) {
        this.title = title;
        this.priority = priority;
        this.reward = reward;
    }

    public String getTitle() {
        return title;
    }

    public QuestPriority getPriority() {
        return priority;
    }

    public int getReward() {
        return reward;
    }

    @Override
    public String toString() {
        return title + " | " + priority + " | Reward: " + reward;
    }
}