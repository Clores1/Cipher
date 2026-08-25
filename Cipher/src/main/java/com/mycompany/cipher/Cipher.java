package com.mycompany.cipher;

/**
 *
 * @author CompLabC209-PC12
 */
public class Cipher {

    public static void main(String[] args) {
        displayGreetings();
        displayInfo();
    }

    private static void displayInfo() {
        System.out.print("-An old god exiled due to their glutton for power, now punished and forced into a vessel they once made.");
        displayCharacter();
        displayClass();
    }

    private static void displayGreetings() {
        System.out.print("Creatures made from the flesh of the unfortunate, HEED MY CALL.");
    }

    private static void displayCharacter() {
        System.out.print("Hyroth is a mimic. Mimics are known for infamously fooling naive adventurers with their ability to shapeshift usually transforming into a chest full of gold and jewelry. Hyroth's ability makes them have a vast array of appearances.");
    }

    private static void displayClass() {
        System.out.print("All-Rounder = Hyroth is a flexible unit, who can adapt to their partys needs.");
        displaySkills();
    }

    private static void displaySkills() {
        passiveBloodlust();
        skillShapeshift();
        skillEviscerate();
        skillCrimsonCall();
        ultimateCrimsonRetribution();
    }

    private static void passiveBloodlust() {
       System.out.print("Bloodlust(passive) - Hyroth's attacks apply 'Bleed', dealing 1% of the enemy's HP per second.(Up to 3 stacks, with each stack adding +1% to its dps.)");
    }

    private static void skillShapeshift() {
        System.out.print("Shapeshift(Transform) - Hyroth changes into an enemy unit and applies an additional +2 on his own stat based on the enemy's highest stat.");
    }

    private static void skillEviscerate() {
        System.out.print("Eviscerate(Damage/Debuff) - Hyroth charges forward and claws at the enemy, inflicting 'Bleed' including those near the targeted unit.");
    }

    private static void skillCrimsonCall() {
        System.out.print("Crimson Call(Summon) - Summons a low-level Mimic at the cost of some HOP.");
    }

    private static void ultimateCrimsonRetribution() {
        System.out.print("Bloody Retribution(Ultimate/AoE) - Hyroth reforms and merges with their summoned Mimics into a large mutant pile of living flesh before devouring every unit on the field, consuming their stacks of 'Bleed' for extra dmg.");
    }
}
