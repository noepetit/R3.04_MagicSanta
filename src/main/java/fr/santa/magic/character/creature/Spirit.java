package fr.santa.magic.character.creature;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

/**
 * Represents a spirit, who can be fantastic.
 */
public class Spirit extends Creature implements Fantastic {
    /**
     * Creates a spirit.
     *
     * @param name the name of the spirit
     * @param sex the sex of the spirit
     * @param age the age of the spirit
     */
    public Spirit(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public boolean beFantastic() {
        return this.performActivity(GameConfig.FANTASTIC_MAGIC_GAIN, GameConfig.FANTASTIC_FATIGUE_COST);
    }
}