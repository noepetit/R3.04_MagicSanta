package fr.santa.magic.building;
import fr.santa.magic.config.GameConfig;

/**
 * Open-air playground. Welcomes every character.
 */
public class Playground extends MaintainableBuilding {
    /**
     * Creates an open-air playground.
     * @param area building area
     * @param capacity maximum number of occupants
     */
    public Playground(int area, int capacity){
        super(area, capacity, false);
        addActivity(new FunActivity());
    }

    /**
     * A playground gets dirty much faster than the other buildings.
     *
     * @return the chance, out of 100, that the playground gets dirtier this turn
     */
    @Override
    public int getDirtChance() {
        return GameConfig.PLAYGROUND_DIRT_CHANCE;
    }
}
