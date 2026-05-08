package com.narxoz.rpg.council;

public class CouncilRunResult {

    private final int questsReviewed;

    public CouncilRunResult(int questsReviewed) {
        this.questsReviewed = questsReviewed;
    }

    @Override
    public String toString() {
        return "\nCouncil completed. Quests reviewed: "
                + questsReviewed;
    }
}
