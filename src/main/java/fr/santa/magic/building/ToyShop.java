package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.character.Humanoid;

/**
 * Toy shop. Only humanoids are allowed in.
 */
public class ToyShop extends MaintainableBuilding {
    /**
     * Creates a toy shop.
     *
     * @param area building area
     * @param capacity maximum number of occupants
     */
    public ToyShop(int area, int capacity){
        super(area, capacity);
        addActivity(new FunActivity());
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
