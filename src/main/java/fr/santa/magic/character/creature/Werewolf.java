package fr.santa.magic.character.creature;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.character.werewolf.AgeCategory;

public class Werewolf extends Creature implements Fantastic {
    public Werewolf(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public void makeSound() {

    }

    
    public AgeCategory getAgeCategory() {
        int age = getAge();

        if(age >= GameConfig.OLD_AGE) {
            return AgeCategory.OLD;
        }
        if (age >= GameConfig.ADULT_AGE) {
            return AgeCategory.ADULT;
        }
        return AgeCategory.YOUNG;
    }

    @Override
    public boolean beFantastic() {
        if (!isActive()) {
            return false;
        }else {
            increaseChristmasMagic(GameConfig.WEREWOLF_MAGIC_GAIN);
            return true;
        }
    }
}
