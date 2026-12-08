package fr.santa.magic.character.werewolf;

/**
 * Announces a challenge.
 */
public final class DominationHowl extends Howl {

    public DominationHowl(Werewolf emitter, boolean response) {
        super(emitter, response);
    }

    @Override
    public void react(Werewolf listener) {
        // #36
    }
}