package fr.santa.magic.character;

/**
 * Represents a creature of the village, such as a reindeer or a werewolf.
 */
public abstract non-sealed class Creature extends Character {
    /**
     * Creates a creature.
     *
     * @param name the name of the creature
     * @param sex the sex of the creature
     * @param age the age of the creature
     */
    public Creature(String name, Sex sex, int age) {
        super(name, sex, age);
    }
}

