package fr.santa.magic.character.werewolf;

import java.util.Comparator;

/**
 * Orders werewolves by level or strength.
 */
public final class WerewolfComparators {
    /**
     * Orders werewolves from the highest level to the lowest.
     */
    public static final Comparator<Werewolf> BY_LEVEL = Comparator.comparingInt(Werewolf::getLevel).reversed();

    /**
     * Orders werewolves from the strongest to the weakest.
     */
    public static final Comparator<Werewolf> BY_STRENGTH = Comparator.comparingInt(Werewolf::getStrength).reversed();

    /**
     * Prevents instantiation of this utility class.
     */
    private WerewolfComparators() {

    }
}
