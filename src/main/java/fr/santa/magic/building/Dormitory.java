package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.character.Sex;

/**
 * Chalet dortoir non mixte : accueille un seul sexe à la construction
 */
public class Dormitory extends Building {
    private final Sex allowedSex;

    public Dormitory(int area, int capacity, Sex allowedSex) {
        super(area, capacity);
        this.allowedSex = allowedSex;
    }

    public Sex getAllowedSex() {
        return this.allowedSex;
    }

    @Override
    protected boolean canWelcome(Character c) {
        return c.getSex() == this.allowedSex;
    }
}