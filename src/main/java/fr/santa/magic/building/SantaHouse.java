package fr.santa.magic.building;

import fr.santa.magic.character.Character;

/**
 * Santa's house. No character is allowed in.
 */
public class SantaHouse extends Building{
    /**
     * Creates Santa's house.
     *
     * @param area building area
     * @param capacity maximum number of occupants
     */
    public SantaHouse(int area, int capacity){
            super(area, capacity);
    }

    /**
     * Refuses every character.
     *
     * @param c character who wants to enter
     * @return always false
     */
    @Override
    protected boolean canWelcome(Character c){
        return false;
    }
}
