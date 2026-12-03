package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.exception.AccessDeniedException;
import fr.santa.magic.exception.BuildingFullException;

import java.util.List;
import java.util.ArrayList;

public abstract class Building {
    private Cleanliness cleanliness;
    private int area;
    private int capacity;
    private List<Character> occupants;
    private boolean closed;

    public Building(int area, int capacity) {
        this(area, capacity, true);
    }

    public Building(int area, int capacity, boolean closed) {
        this.cleanliness = Cleanliness.GOOD;
        this.area = area;
        this.capacity = capacity;
        this.occupants = new ArrayList<>();
        this.closed = closed;
    }

    public int getArea() {
        return this.area;
    }

    public boolean isClosed() {
        return this.closed;
    }

    public Cleanliness getCleanliness() {
        return this.cleanliness;
    }

    public int getCapacity() {
        return this.capacity;
    }

    public int getOccupantCount() {
        return this.occupants.size();
    }

    public List<Character> getOccupants() {
        return List.copyOf(this.occupants);
    }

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

    protected boolean canWelcome(Character c) {
        return true;
    }

    public void release(Character c){
        this.occupants.remove(c);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[ " + this.getArea() + " : " + this.getOccupantCount() + "/" +  this.getCapacity() + " occupants, " + this.getCleanliness() + ", " + (closed ? "fermé" : "ouvert")+ " ]";
    }
}