package fr.santa.magic.building;

import fr.santa.magic.exception.MaintenanceRefusedException;

/**
 * A building that gets dirty over time and can be cleaned.
 * Santa's house, the clock tower and the storehouse are not maintainable.
 */
public interface Maintainable {

    /**
     * Checks whether the building needs maintenance.
     *
     * @return {@code true} if the building is dirty and should be cleaned
     */
    boolean needsMaintenance();

    /**
     * Cleans the building and brings it back to GOOD
     *
     * @throws MaintenanceRefusedException if the building is not dirty enough or not empty
     */
    void maintain() throws MaintenanceRefusedException;

    /**
     * Makes the building one level dirtier, down to BAD
     */
    void getDirtier();

    /**
     * Returns the chance that the building gets dirtier.
     *
     * @return the chance, out of 100, that the building gets dirtier during a turn
     */
    int getDirtChance();
}