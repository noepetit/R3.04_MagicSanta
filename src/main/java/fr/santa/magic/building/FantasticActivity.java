package fr.santa.magic.building;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.character.Character;

/**
 * Every occupant that can be fantastic ({@link Fantastic}) uses its magic.
 */
public class FantasticActivity implements Activity {

    @Override
    public void perform(Building building) {
        for (Character c : building.getOccupants()) {
            if (c instanceof Fantastic fantastic) {
                fantastic.beFantastic();
            }
        }
    }
}