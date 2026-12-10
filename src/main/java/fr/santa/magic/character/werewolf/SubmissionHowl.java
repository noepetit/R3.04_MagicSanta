package fr.santa.magic.character.werewolf;

/**
 * Announces that a werewolf submits.
 */
public final class SubmissionHowl extends Howl {

    /**
     * Creates a submission howl.
     *
     * @param emitter the werewolf that howls
     * @param response true if this howl answers another howl, false otherwise
     */
    public SubmissionHowl(Werewolf emitter, boolean response) {
        super(emitter, response);
    }

    @Override
    public void react(Werewolf listener) {
        
    }
}