package fr.santa.magic.building;

/**
 * Marks a building as a rest place; fatigue recovery itself is done by {@code Character.endOfTurn}.
 */
public class RestActivity implements Activity {

    @Override
    public void perform(Building building) {
        // recovery is handled by Character.endOfTurn, only in a rest building
    }
}