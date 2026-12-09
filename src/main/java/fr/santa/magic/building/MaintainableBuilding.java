package fr.santa.magic.building;

import fr.santa.magic.config.GameConfig;
import fr.santa.magic.exception.MaintenanceRefusedException;

/**
 * Building that welcomes characters and therefore gets dirty.
 * It holds the maintenance rules once, so that the eight maintainable buildings do not repeat them.
 */
public abstract class MaintainableBuilding extends Building implements Maintainable {

    /**
     * Creates a closed, clean and empty building.
     *
     * @param area     the building area
     * @param capacity the maximum number of occupants
     */
    protected MaintainableBuilding(int area, int capacity) {
        super(area, capacity);
    }

    /**
     * Creates a clean and empty building, open or closed.
     *
     * @param area     the building area
     * @param capacity the maximum number of occupants
     * @param closed   {@code true} for a closed building, {@code false} for an open one
     */
    protected MaintainableBuilding(int area, int capacity, boolean closed) {
        super(area, capacity, closed);
    }

    @Override
    public boolean needsMaintenance() {
        return getCleanliness() == Cleanliness.BAD;
    }

    /**
     * Cleans the building, only when it is dirty ({@link Cleanliness#BAD}) and empty.
     *
     * @throws MaintenanceRefusedException if the building is not dirty or still has occupants
     */
    @Override
    public void maintain() throws MaintenanceRefusedException {
        if (!needsMaintenance()) {
            throw new MaintenanceRefusedException(getClass().getSimpleName() + " n'est pas assez sale pour être entretenu");
        }
        if (getOccupantCount() > 0) {
            throw new MaintenanceRefusedException(getClass().getSimpleName() + " doit être vide pour être entretenu");
        }
        setCleanliness(Cleanliness.GOOD);
    }

    @Override
    public void getDirtier() {
        if (getCleanliness() == Cleanliness.GOOD) {
            setCleanliness(Cleanliness.CORRECT);
        } else {
            setCleanliness(Cleanliness.BAD);
        }
    }

    @Override
    public int getDirtChance() {
        return GameConfig.DIRT_CHANCE;
    }
}
