package com.narxoz.rpg.character;

public class Warrior implements Character {

    private String name;
    private int health = 150;
    private int mana = 30;
    private int strength = 120;
    private int intelligence = 40;

    public Warrior(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public int getMana() {
        return mana;
    }

    @Override
    public int getStrength() {
        return strength;
    }

    @Override
    public int getIntelligence() {
        return intelligence;
    }

    @Override
    public void useSpecialAbility() {
        System.out.println(name + " uses Berserk Rage!");
    }

    @Override
    public void getStats() {
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Mana: " + mana);
        System.out.println("Strength: " + strength);
        System.out.println("Intelligence: " + intelligence);
    }
}
