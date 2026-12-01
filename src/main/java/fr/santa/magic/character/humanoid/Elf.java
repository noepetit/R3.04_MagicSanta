package fr.santa.magic.character.humanoid;

import fr.santa.magic.ability.Worker;
import fr.santa.magic.character.Humanoid;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

public class Elf extends Humanoid implements Worker {
    public Elf(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public void makeSound() {

    }

    @Override
    public boolean work() {
        if (!isActive()) {
            return false;
        }else {
            increaseChristmasMagic(GameConfig.FANTASTIC_MAGIC_GAIN);
            return true;
        }
    }
}
