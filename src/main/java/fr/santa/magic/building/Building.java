package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.exception.AccessDeniedException;
import fr.santa.magic.exception.BuildingFullException;

import java.util.List;
import java.util.ArrayList;

/**
 * Building of the village that can welcome characters, up to its capacity.
 */
public abstract class Building {
    private Cleanliness cleanliness;
    private int area;
    private int capacity;
    private List<Character> occupants;
    private boolean closed;

    /**
     * Creates a closed building in good cleanliness.
     * @param area building area
     * @param capacity maximum number of occupants
     */
    public Building(int area, int capacity) {
        this(area, capacity, true);
    }

    /**
     * Creates a building in good cleanliness.
     * @param area building area
     * @param capacity maximum number of occupants
     * @param closed true if the building is closed, false if it is open-air
     */
    public Building(int area, int capacity, boolean closed) {
        this.cleanliness = Cleanliness.GOOD;
        this.area = area;
        this.capacity = capacity;
        this.occupants = new ArrayList<>();
        this.closed = closed;
    }

    /**
     * @return building area
     */
    public int getArea() {
        return this.area;
    }

    /**
     * @return true if the building is closed, false if it is open-air
     */
    public boolean isClosed() {
        return this.closed;
    }

    /**
     * @return current cleanliness of the building
     */
    public Cleanliness getCleanliness() {
        return this.cleanliness;
    }

    /**
     * Changes the cleanliness level. Only buildings of this package may do it,
     * so cleaning always goes through the maintenance rules.
     *
     * @param cleanliness the new cleanliness level
     */
    protected void setCleanliness(Cleanliness cleanliness) {
        this.cleanliness = cleanliness;
    }

    /**
     * @return maximum number of occupants
     */
    public int getCapacity() {
        return this.capacity;
    }

    /**
     * @return current number of occupants
     */
    public int getOccupantCount() {
        return this.occupants.size();
    }

    /**
     * @return unmodifiable copy of the current occupants
     */
    public List<Character> getOccupants() {
        return List.copyOf(this.occupants);
    }

    /**
     * Lets a character enter the building.
     * @param c character to welcome
     * @throws BuildingFullException if the building has reached its capacity
     * @throws AccessDeniedException if the character is not allowed in this building
     */
    public void welcome(Character c) throws BuildingFullException, AccessDeniedException {
        if (this.canWelcome(c)) {
            if (this.getOccupantCount() >= this.getCapacity()) {
                throw new BuildingFullException(getClass().getSimpleName()+ " est plein");
            }
            this.occupants.add(c);
        } else {
            throw new AccessDeniedException(c.getName() + " n'a pas le droit de rentrer ici");
        }
    }

    /**
     * Lets a character enter while skipping the entry rule — only the capacity is checked.
     * Used only for the night pass granted to strong lone werewolves (#43).
     * @param c character to welcome
     * @throws BuildingFullException if the building has reached its capacity
     */
    public void forceWelcome(Character c) throws BuildingFullException {
        if (this.getOccupantCount() >= this.getCapacity()) {
            throw new BuildingFullException(getClass().getSimpleName() + " est plein");
        }
        this.occupants.add(c);
    }

    /**
     * Tells whether a character is allowed in this building. Subclasses override it to restrict access.
     * @param c character who wants to enter
     * @return true if the character is allowed, true by default
     */
    protected boolean canWelcome(Character c) {
        return true;
    }

    /**
     * Makes a character leave the building. Does nothing if it is not inside.
     * @param c character to release
     */
    public void release(Character c){
        this.occupants.remove(c);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[ " + this.getArea() + " : " + this.getOccupantCount() + "/" +  this.getCapacity() + " occupants, " + this.getCleanliness() + ", " + (closed ? "fermé" : "ouvert")+ " ]";
    }
}