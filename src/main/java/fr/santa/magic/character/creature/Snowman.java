package fr.santa.magic.character.creature;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Sex;

/**
 * Represents a living snowman that melts after spending too many consecutive turns indoors.
 */
public class Snowman extends Creature implements Fantastic {
    private int turnsIndoors;

    /**
     * Creates a snowman with no turn spent indoors.
     *
     * @param name the name of the snowman
     * @param sex the sex of the snowman
     * @param age the age of the snowman
     */
    public Snowman(String name, Sex sex, int age) {
        super(name, sex, age);
        this.turnsIndoors = 0;
    }

    @Override
    public void makeSound() {
    }

    @Override
    public boolean beFantastic() {
        return false;
    }
}
