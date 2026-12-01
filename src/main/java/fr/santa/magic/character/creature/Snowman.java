package fr.santa.magic.character.creature;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Sex;

public class Snowman extends Creature implements Fantastic {
    public Snowman(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public void makeSound() {

    }

    @Override
    public boolean beFantastic() {
        return false;
    }
}