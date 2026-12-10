package fr.santa.magic.character.werewolf;

import fr.santa.magic.character.CharacterFactory;

import java.util.List;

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

    /**
     * Returns the alpha male.
     *
     * @return the alpha male, or null if there is none
     */
    public Werewolf getMale() {
        return male;
    }

    /**
     * Returns the alpha female.
     *
     * @return the alpha female, or null if there is none
     */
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

    /**
     * Creates a litter if both alphas are present.
     *
     * @param factory the factory that creates the newborns
     * @return the newborns, or an empty list if the couple is incomplete
     */
    public List<Werewolf> reproduce(CharacterFactory factory) {
        if (!isComplete()) {
            return List.of();
        }

        Pack pack = male.getPack();

        if (pack != null) {
            for (Werewolf wolf : pack.getMembers()) {
                if (wolf.getRank() == Rank.BETA) {
                    return factory.createLitter(Rank.GAMMA);
                }
            }
        }

        return factory.createLitter(Rank.BETA);
    }

    @Override
    public String toString() {
        return "Alpha couple [male=" + male + ", female=" + female + "]";
    }
}