package fr.santa.magic.character.creature;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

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

    /**
     * Counts one more consecutive turn spent indoors.
     */
    public void spendTurnIndoors() {
        this.turnsIndoors += 1;
    }

    /**
     * Resets the count of consecutive turns spent indoors.
     */
    public void spendTurnOutdoors() {
        this.turnsIndoors = 0;
    }

    /**
     * Checks whether the snowman has melted.
     *
     * @return true if it spent at least {@code SNOWMAN_MAX_TURNS_INDOORS} turns indoors, false otherwise
     */
    public boolean isMelted() {
        return this.turnsIndoors >= GameConfig.SNOWMAN_MAX_TURNS_INDOORS;
    }

    @Override
    public boolean beFantastic() {
        return false;
    }
}
