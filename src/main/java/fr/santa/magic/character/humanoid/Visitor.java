package fr.santa.magic.character.humanoid;


import fr.santa.magic.ability.Playful;
import fr.santa.magic.character.Humanoid;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

public class Visitor extends Humanoid implements Playful {
    public Visitor(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public void increaseChristmasMagic(int amount) {
        super.increaseChristmasMagic(amount * 2);
    }

    @Override
    public void makeSound() {

    }


    @Override
    public boolean haveFun() {
        if (!isActive()) {
            return false;
        }else {
            increaseChristmasMagic(GameConfig.FANTASTIC_MAGIC_GAIN);
            return true;
        }
    }
}
