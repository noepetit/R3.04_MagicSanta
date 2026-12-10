package fr.santa.magic.character.werewolf;

/**
 * Announces an aggressive reaction.
 */
public final class AggressivenessHowl extends Howl {

    /**
     * Creates an aggressiveness howl.
     *
     * @param emitter the werewolf that howls
     * @param response true if this howl answers another howl, false otherwise
     */
    public AggressivenessHowl(Werewolf emitter, boolean response) {
        super(emitter, response);
    }

    @Override
    public void react(Werewolf listener) {
        
    }
}