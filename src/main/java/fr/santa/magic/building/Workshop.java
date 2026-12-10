package fr.santa.magic.building;

import fr.santa.magic.character.Humanoid;
import fr.santa.magic.character.Character;

/**
 * Workshop where toys are built. Only humanoids are allowed in.
 */
public class Workshop extends MaintainableBuilding {
    /**
     * Creates a workshop.
     *
     * @param area building area
     * @param capacity maximum number of occupants
     */
    public Workshop(int area, int capacity){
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
