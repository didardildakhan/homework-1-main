package com.narxoz.rpg;

import com.narxoz.rpg.character.Character;
import com.narxoz.rpg.factory.*;
import com.narxoz.rpg.equipment.*;

public class Main {

    public static void main(String[] args) {

        // Factory Method
        CharacterFactory factory = new WarriorFactory();
        Character warrior = factory.createCharacter("Arthur");

        warrior.getStats();
        warrior.useSpecialAbility();

        System.out.println("-------------------");

        // Abstract Factory
        EquipmentFactory equipmentFactory = new MedievalFactory();

        Weapon weapon = equipmentFactory.createWeapon();
        Armor armor = equipmentFactory.createArmor();

        weapon.getDescription();
        System.out.println("Armor: " + armor.getArmorInfo());
        System.out.println("Defense: " + armor.getDefense());
    }
}
