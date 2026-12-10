package fr.santa.magic.building;

/**
 * School where characters learn magic. Welcomes every character.
 */
public class MagicSchool extends MaintainableBuilding {
    /**
     * Creates a magic school where the occupants are fantastic.
     *
     * @param area building area
     * @param capacity maximum number of occupants
     */
    public MagicSchool(int area, int capacity){
        super(area, capacity);
        addActivity(new FantasticActivity());
    }
}
