package fr.santa.magic.building;

import fr.santa.magic.character.Character;

/**
 * Storehouse where toys and food are kept. No character is allowed in.
 */
public class Storehouse extends Building{
    /**
     * @param area building area
     * @param capacity maximum number of occupants
     */
    public Storehouse(int area, int capacity){
            super(area, capacity);
    }

    /**
     * @param c character who wants to enter
     * @return always false
     */
    @Override
    protected boolean canWelcome(Character c){
        return false;
    }
}
