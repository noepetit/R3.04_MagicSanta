package fr.santa.magic.character.creature;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

public class Werewolf extends Creature implements Fantastic {
    public Werewolf(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public void makeSound() {

    }

    @Override
    public boolean beFantastic() {
        if (!isActive()) {
            return false;
        }else {
            increaseChristmasMagic(GameConfig.FANTASTIC_MAGIC_GAIN);
            return true;
        }
    }
}
