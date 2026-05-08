package com.narxoz.rpg.combatant;

public class Hero {

    private final String name;
    private final int hp;

    public Hero(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    @Override
    public String toString() {
        return name + " HP:" + hp;
    }
}
