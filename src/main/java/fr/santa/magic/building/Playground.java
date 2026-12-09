package fr.santa.magic.building;

/**
 * Open-air playground. Welcomes every character.
 */
public class Playground extends Building{
    /**
     * Creates an open-air playground.
     * @param area building area
     * @param capacity maximum number of occupants
     */
    public Playground(int area, int capacity){
        super(area, capacity, false);
    }
}
