package com.narxoz.rpg.character;

public interface Character {

    String getName();
    int getHealth();
    int getMana();
    int getStrength();
    int getIntelligence();

    void useSpecialAbility();
    void getStats();
}
