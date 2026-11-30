package fr.santa.magic.character.humanoid;


import fr.santa.magic.ability.Playful;
import fr.santa.magic.character.Sex;

public class Visitor extends Humanoid implements Playful {
    public Visitor(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public void increaseOrDecreaseChristmasMagic(float amount) {
        super.increaseOrDecreaseChristmasMagic(amount);
    }

    @Override
    public void makeSound() {

    }

    @Override
    public void move() {

    }

    @Override
    public boolean haveFun() {
        if (!isActive()) {
            return false;
        }else {
            increaseOrDecreaseChristmasMagic(3);
            return true;
        }
    }
}
