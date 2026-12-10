package fr.santa.magic.building;

import java.util.List;

/**
 * Confectionery where sweets are made. Welcomes every character.
 */
public class Confectionery extends MaintainableBuilding {
    /**
     * Creates a confectionery with no storehouse.
     *
     * @param area building area
     * @param capacity maximum number of occupants
     */
    public Confectionery(int area, int capacity){
        this(area, capacity, List.of());
    }

    /**
     * Creates a confectionery where the occupants eat the food of the given storehouses.
     *
     * @param area        the building area
     * @param capacity    the maximum number of occupants
     * @param storehouses the storehouses where the food is taken
     */
    public Confectionery(int area, int capacity, List<Storehouse> storehouses) {
        super(area, capacity);
        addActivity(new EatActivity(storehouses));
    }
}