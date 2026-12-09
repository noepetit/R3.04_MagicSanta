package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.character.Sex;

/**
 * Single-sex dormitory: it only welcomes the sex chosen when it is built.
 */
public class Dormitory extends MaintainableBuilding {
    private final Sex allowedSex;

    public Dormitory(int area, int capacity, Sex allowedSex) {
        super(area, capacity);
        addActivity(new RestActivity());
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