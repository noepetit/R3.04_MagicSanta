package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.character.Humanoid;

/**
 * Post office where letters to Santa are sorted. Only humanoids are allowed in.
 */
public class PostOffice extends MaintainableBuilding {
    /**
     * Creates a post office.
     *
     * @param area building area
     * @param capacity maximum number of occupants
     */
    public PostOffice(int area, int capacity){
        super(area, capacity);
        addActivity(new WorkActivity());
    }

    /**
     * @param c character who wants to enter
     * @return true if the character is a humanoid
     */
    @Override
    protected boolean canWelcome(Character c){
        return c instanceof Humanoid;
    }
}
