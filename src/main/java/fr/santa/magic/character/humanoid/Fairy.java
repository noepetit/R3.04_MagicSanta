package fr.santa.magic.character.humanoid;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.ability.Worker;
import fr.santa.magic.character.Humanoid;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

public class Fairy extends Humanoid implements Worker, Fantastic {
    public Fairy(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public void makeSound() {

    }

    @Override
    public boolean work() {
        return this.performActivity(GameConfig.WORK_MAGIC_GAIN, GameConfig.WORK_FATIGUE_COST);
    }

    @Override
    public boolean beFantastic() {
        return this.performActivity(GameConfig.FANTASTIC_MAGIC_GAIN, GameConfig.FANTASTIC_FATIGUE_COST);
    }
}
