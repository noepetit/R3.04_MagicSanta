package fr.santa.magic.character.humanoid;


import fr.santa.magic.ability.Playful;
import fr.santa.magic.character.Humanoid;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

/**
 * Represents a visiting child, who has fun and gains twice as much magic.
 */
public class Visitor extends Humanoid implements Playful {
    /**
     * Creates a visitor.
     *
     * @param name the name of the visitor
     * @param sex the sex of the visitor
     * @param age the age of the visitor
     */
    public Visitor(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    /**
     * Doubles any magic gain received by a visitor.
     *
     * @param amount the magic gain before doubling
     */
    @Override
    public void increaseChristmasMagic(int amount) {
        super.increaseChristmasMagic(amount * 2);
    }


    @Override
    public boolean haveFun() {
        return this.performActivity(GameConfig.FUN_MAGIC_GAIN, GameConfig.FUN_FATIGUE_COST);
    }
}
