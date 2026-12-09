package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.werewolf.Pack;
import fr.santa.magic.character.werewolf.Werewolf;

import java.util.List;

/**
 * Enclosure that welcomes a single species of creature at a time.
 * The species is set by the first creature that enters and is freed when the enclosure is empty.
 * It holds at most one pack, plus lone werewolves.
 */
public class Enclosure extends MaintainableBuilding {
    private Pack pack;

    public Enclosure(int area, int capacity) {
        super(area, capacity);
        addActivity(new FantasticActivity());
    }

    public Enclosure(int area, int capacity, boolean closed) {
        super(area, capacity, closed);
        addActivity(new FantasticActivity());
    }

    public Pack getPack() {
        return this.pack;
    }

    public void setPack(Pack pack) {
        this.pack = pack;
    }

    @Override
    protected boolean canWelcome(Character c) {
        if (!(c instanceof Creature)) {
            return false;
        }
        List<Character> occupants = getOccupants();
        if (!occupants.isEmpty() && occupants.getFirst().getClass() != c.getClass()) {
            return false;
        }
        if (c instanceof Werewolf wolf && !wolf.isLone() && this.pack != null) {
            return this.pack.getMembers().contains(wolf);
        }
        return true;
    }
}