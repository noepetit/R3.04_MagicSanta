package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.character.Humanoid;
import fr.santa.magic.config.GameConfig;

/**
 * Humanoids recover from their fatigue. Creatures may be there but do not rest.
 */
public class RestActivity implements Activity {

    @Override
    public void perform(Building building) {
        for (Character c : building.getOccupants()) {
            if (c instanceof Humanoid) {
                c.increaseOrDecreaseFatigue(-GameConfig.REST_RECOVERY);
            }
        }
    }
}