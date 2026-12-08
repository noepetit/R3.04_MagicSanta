package fr.santa.magic.character.werewolf;

/**
 * Holds the alpha male and the alpha female of a pack.
 */
public class AlphaCouple {
    private final Werewolf male;
    private final Werewolf female;


/**
     * Creates an alpha couple with the given male and female.
     *
     * @param male   the alpha male
     * @param female the alpha female
     */
    public AlphaCouple(Werewolf male, Werewolf female) {
        this.male = male;
        this.female = female;
    }

    public Werewolf getMale() {
        return male;
    }

    public Werewolf getFemale() {
        return female;
    }

    /**
     * Checks if the couple has both alphas.
     *
     * @return true if both male and female are present, false otherwise
     */
    public boolean isComplete() {
        return male != null && female != null;
    }

    @Override
    public String toString() {
        return "Alpha couple [male=" + male + ", female=" + female + "]";
    }
}