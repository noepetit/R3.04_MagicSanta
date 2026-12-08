package fr.santa.magic.character.werewolf;

/**
 * A howl sent by a werewolf.
 */
public abstract sealed class Howl permits BelongingHowl, DominationHowl, SubmissionHowl, AggressivenessHowl {

    private final Werewolf emitter;
    private final boolean response;

    protected Howl(Werewolf emitter, boolean response) {
        this.emitter = emitter;
        this.response = response;
    }

    public Werewolf getEmitter() {
        return emitter;
    }

    public boolean isResponse() {
        return response;
    }

    /**
     * Lets a werewolf react to this howl.
     *
     * @param listener the werewolf that hears the howl
     */
    public abstract void react(Werewolf listener);

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [emitter=" + emitter.getName() + ", response=" + response + "]";
    }
}