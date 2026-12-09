package fr.santa.magic.building;

import fr.santa.magic.ability.Worker;
import fr.santa.magic.character.Character;

/**
 * Every occupant that can work ({@link Worker}) works.
 */
public class WorkActivity implements Activity {

    @Override
    public void perform(Building building) {
        for (Character c : building.getOccupants()) {
            if (c instanceof Worker worker) {
                worker.work();
            }
        }
    }
}