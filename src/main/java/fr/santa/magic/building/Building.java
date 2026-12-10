package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.exception.AccessDeniedException;
import fr.santa.magic.exception.BuildingFullException;
import fr.santa.magic.character.humanoid.Visitor;

import java.util.Iterator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
    private final List<Activity> activities = new ArrayList<>();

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
     * Returns the building area.
     *
     * @return building area
     */
    public int getArea() {
        return this.area;
    }

    /**
     * Checks whether the building is closed.
     *
     * @return true if the building is closed, false if it is open-air
     */
    public boolean isClosed() {
        return this.closed;
    }

    /**
     * Returns the cleanliness of the building.
     *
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
     * Returns the capacity of the building.
     *
     * @return maximum number of occupants
     */
    public int getCapacity() {
        return this.capacity;
    }

    /**
     * Returns the number of occupants.
     *
     * @return current number of occupants
     */
    public int getOccupantCount() {
        return this.occupants.size();
    }

    /**
     * Returns the occupants of the building.
     *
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
     * Adds an activity that the occupants will do on each turn.
     * Called by the constructors of the subclasses.
     *
     * @param activity the activity to add
     */
    protected void addActivity(Activity activity) {
        this.activities.add(activity);
    }

    /**
     * Returns the activities of the building.
     *
     * @return a read-only copy of the activities of this building
     */
    public List<Activity> getActivities() {
        return List.copyOf(this.activities);
    }

    /**
     * Checks whether this building is a workplace, that is, one of its activities is work.
     * @return true if the building has a {@code WorkActivity}, false otherwise
     */
    public boolean isWorkplace() {
        for (Activity activity : this.activities) {
            if (activity instanceof WorkActivity) {
                return true;
            }
        }
        return false;
    }

    /**
     * Makes the occupants do every activity of the building, once.
     * Visiting children have fun everywhere they go, even where fun is not one of the activities.
     */
    public void performActivities() {
        Map<Character, Integer> magicBefore = new HashMap<>();
        for (Character c : getOccupants()) {
            magicBefore.put(c, c.getChristmasMagic());
        }
        boolean hasFun = false;
        for (Activity activity : this.activities) {
            activity.perform(this);
            if (activity instanceof FunActivity) {
                hasFun = true;
            }
        }
        if (!hasFun) {
            for (Character c : getOccupants()) {
                if (c instanceof Visitor visitor) {
                    visitor.haveFun();
                }
            }
        }
        if (getCleanliness() == Cleanliness.BAD) {
            for (Character c : getOccupants()) {
                int gained = c.getChristmasMagic() - magicBefore.getOrDefault(c, c.getChristmasMagic());
                if (gained > 1) {
                    c.decreaseChristmasMagic(gained / 2);
                }
            }
        }
    }

    /**
     * Makes a character leave the building. Does nothing if it is not inside.
     * @param c character to release
     */
    public void release(Character c){
        this.occupants.remove(c);
    }

    /**
     * Returns an iterator over the occupants.
     *
     * @return an iterator over this building's occupants, safe to remove from while iterating
     */
    public Iterator<Character> occupantIterator() {
        return occupants.iterator();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[ " + this.getArea() + " : " + this.getOccupantCount() + "/" +  this.getCapacity() + " occupants, " + this.getCleanliness() + ", " + (closed ? "fermé" : "ouvert")+ " ]";
    }
}