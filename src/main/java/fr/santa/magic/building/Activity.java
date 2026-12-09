package fr.santa.magic.building;

/**
 * Something the occupants of a building do automatically on each turn.
 * Each building holds a list of activities: this is the Strategy design pattern.
 */
public interface Activity {

    /**
     * Makes every occupant of the building who is able to do this activity do it once.
     *
     * @param building the building whose occupants perform the activity
     */
    void perform(Building building);
}