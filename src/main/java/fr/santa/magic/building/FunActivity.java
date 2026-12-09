package fr.santa.magic.building;

import fr.santa.magic.ability.Playful;
import fr.santa.magic.character.Character;

/**
 * Every occupant that can have fun ({@link Playful}) has fun.
 */
public class FunActivity implements Activity {

    @Override
    public void perform(Building building) {
        for (Character c : building.getOccupants()) {
            if (c instanceof Playful playful) {
                playful.haveFun();
            }
        }
    }
}