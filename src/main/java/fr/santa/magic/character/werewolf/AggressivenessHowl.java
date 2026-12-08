package fr.santa.magic.character.werewolf;

/**
 * Announces an aggressive reaction.
 */
public final class AggressivenessHowl extends Howl {

    public AggressivenessHowl(Werewolf emitter, boolean response) {
        super(emitter, response);
    }

    @Override
    public void react(Werewolf listener) {
        
    }
}