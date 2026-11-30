package fr.santa.magic.character.humanoid;

import fr.santa.magic.ability.Worker;
import fr.santa.magic.character.Sex;

public class Elf extends Humanoid implements Worker {
    public Elf(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public void makeSound() {

    }

    @Override
    public void move() {

    }

    @Override
    public boolean work() {
        if (!isActive()) {
            return false;
        }else {
            increaseOrDecreaseChristmasMagic(3);
            return true;
        }
    }
}
