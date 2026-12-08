package fr.santa.magic.character.werewolf;

/**
 * Announces that a werewolf submits.
 */
public final class SubmissionHowl extends Howl {

    public SubmissionHowl(Werewolf emitter, boolean response) {
        super(emitter, response);
    }

    @Override
    public void react(Werewolf listener) {
        
    }
}