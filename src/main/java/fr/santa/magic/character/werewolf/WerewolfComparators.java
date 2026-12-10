package fr.santa.magic.character.werewolf;

import java.util.Comparator;

/**
 * Orders werewolves by level or strength.
 */
public final class WerewolfComparators {
    public static final Comparator<Werewolf> BY_LEVEL = Comparator.comparingInt(Werewolf::getLevel).reversed();

    public static final Comparator<Werewolf> BY_STRENGTH = Comparator.comparingInt(Werewolf::getStrength).reversed();

    private WerewolfComparators() {

    }
}
