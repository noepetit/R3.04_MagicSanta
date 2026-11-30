package fr.santa.magic.character.humanoid;
 import fr.santa.magic.ability.Fantastic;
 import fr.santa.magic.ability.Playful;
 import fr.santa.magic.ability.Worker;
 import fr.santa.magic.character.Humanoid;
 import fr.santa.magic.character.Sex;
 import fr.santa.magic.config.GameConfig;

public class Sprite extends Humanoid implements Playful, Fantastic, Worker {
    public Sprite(String name, Sex sex, int age) {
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

    @Override
    public boolean haveFun() {
        if (!isActive()) {
            return false;
        }else {
            increaseChristmasMagic(GameConfig.FANTASTIC_MAGIC_GAIN);
            return true;
        }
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
