package fr.santa.magic.character.humanoid;

import fr.santa.magic.ability.Worker;
import fr.santa.magic.character.Humanoid;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

/**
 * Represents a postal elf, who works.
 */
public class Elf extends Humanoid implements Worker {
    /**
     * Creates a elf.
     *
     * @param name the name of the elf
     * @param sex the sex of the elf
     * @param age the age of the elf
     */
    public Elf(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public boolean work() {
        return this.performActivity(GameConfig.WORK_MAGIC_GAIN, GameConfig.WORK_FATIGUE_COST);
    }
}
