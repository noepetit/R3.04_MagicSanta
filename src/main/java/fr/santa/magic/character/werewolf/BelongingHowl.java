package fr.santa.magic.character.werewolf;

/**
 * A howl that shows which pack a werewolf belongs to.
 */
public final class BelongingHowl extends Howl {

    public BelongingHowl(Werewolf emitter, boolean response) {
        super(emitter, response);
    }

    @Override
    public void react(Werewolf listener) {
        if (!isResponse() && !getEmitter().isLone() && !listener.isLone()) {
            listener.howl(new BelongingHowl(listener, true));
        }
    }
}