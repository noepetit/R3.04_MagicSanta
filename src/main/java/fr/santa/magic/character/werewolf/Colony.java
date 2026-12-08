package fr.santa.magic.character.werewolf;

import fr.santa.magic.config.GameConfig;
import fr.santa.magic.util.EventSource;

import java.util.Random;

/**
 * Shares howls between registered werewolves.
 */
public class Colony {

    private final EventSource<Howl> howls = new EventSource<>();
    private final Random random;

    public Colony(Random random) {
        this.random = random;
    }

    /**
     * Connects a werewolf to this colony's howl channel.
     *
     * @param wolf the werewolf to register
     */
    public void register(Werewolf wolf) {
        if (wolf.getColony() != null && wolf.getColony() != this) {
            throw new IllegalArgumentException("The werewolf already belongs to another colony");
        }

        wolf.setColony(this);
        howls.subscribe(wolf);
    }

    /**
     * Removes a werewolf from this colony's howl channel.
     *
     * @param wolf the werewolf to unregister
     */
    public void unregister(Werewolf wolf) {
        if (wolf.getColony() == this) {
            howls.unsubscribe(wolf);
            wolf.setColony(null);
        }
    }

    public EventSource<Howl> getHowls() {
        return howls;
    }

    boolean oldWerewolfCanHear() {
        return random.nextInt(100) >= GameConfig.OLD_DEAFNESS_CHANCE;
    }
}