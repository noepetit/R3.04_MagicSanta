package fr.santa.magic.character.werewolf;

/**
 * Announces a challenge.
 */
public final class DominationHowl extends Howl {

    /**
     * Creates a domination howl.
     *
     * @param emitter the werewolf that howls
     * @param response true if this howl answers another howl, false otherwise
     */
    public DominationHowl(Werewolf emitter, boolean response) {
        super(emitter, response);
    }

    @Override
    public void react(Werewolf listener) {
        // #36
    }
}