package fr.santa.magic.character.werewolf;

/**
 * A howl sent by a werewolf.
 */
public abstract sealed class Howl permits BelongingHowl, DominationHowl, SubmissionHowl, AggressivenessHowl {

    private final Werewolf emitter;
    private final boolean response;

    /**
     * Creates a howl.
     *
     * @param emitter the werewolf that howls
     * @param response true if this howl answers another howl, false otherwise
     */
    protected Howl(Werewolf emitter, boolean response) {
        this.emitter = emitter;
        this.response = response;
    }

    /**
     * Returns the werewolf that howled.
     *
     * @return the emitter of the howl
     */
    public Werewolf getEmitter() {
        return emitter;
    }

    /**
     * Checks whether this howl answers another howl.
     *
     * @return true if it is a response, false otherwise
     */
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