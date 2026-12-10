package fr.santa.magic.character.creature;

import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Sex;

/**
 * Represents a reindeer of the village.
 */
public class Reindeer extends Creature {
    /**
     * Creates a reindeer.
     *
     * @param name the name of the reindeer
     * @param sex the sex of the reindeer
     * @param age the age of the reindeer
     */
    public Reindeer(String name, Sex sex, int age) {
        super(name, sex, age);
    }
}