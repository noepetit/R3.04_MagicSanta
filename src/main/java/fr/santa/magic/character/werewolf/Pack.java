package fr.santa.magic.character.werewolf;

import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;


/**
 * A group of werewolves with ranks and an alpha couple.
 */
public class Pack {
    private static final List<Rank> OTHER_RANKS =
            List.of(Rank.BETA, Rank.GAMMA, Rank.DELTA, Rank.EPSILON);

    private final List<Werewolf> members = new ArrayList<>();
    private AlphaCouple alphaCouple;

    
    public List<Werewolf> getMembers() {
        return List.copyOf(members);
    }

    public AlphaCouple getAlphaCouple() {
        return alphaCouple;
    }


    /**
     * Adds a werewolf to the pack.
     *
     * @param wolf the werewolf to add
     * @throws IllegalArgumentException if the werewolf is already in another pack
     */
    public void add(Werewolf wolf) {
        if (wolf.getPack() == this) {
            return;
        }

        if (wolf.getPack() != null) {
            throw new IllegalArgumentException("This werewolf already belongs to another pack");
        }

        members.add(wolf);
        wolf.setPack(this);
    }


    /**
     * Adds a group of werewolves to the pack.
     *
     * @param wolves the werewolves to add
     * @throws IllegalArgumentException if any werewolf is already in another pack
     */
    public void add(Collection<Werewolf> wolves) {
        for (Werewolf wolf : wolves) {
            add(wolf);
        }
    }


    /**
     * Removes a werewolf from the pack.
     * If an alpha leaves, the pack chooses a new couple.
     *
     * @param wolf the werewolf to remove
     */
    public void remove(Werewolf wolf) {
        if (!members.remove(wolf)) {
            return;
        }

        boolean wasAlpha = isInAlphaCouple(wolf);
        wolf.setPack(null);
        wolf.setRank(Rank.LONE);

        if (wasAlpha) {
            createHierarchy();
        }

        if (members.isEmpty() && wolf.getColony() != null) {
            wolf.getColony().removeEmptyPack(this);
        }
    }


    /**
     * Sorts the werewolves by level, picks the alpha couple, and sets the ranks.
     */
    public void createHierarchy() {
        members.sort(Comparator.comparingInt(Werewolf::getLevel).reversed());

        Werewolf male = findBestAdult(Sex.MALE);
        Werewolf female = findBestAdult(Sex.FEMALE);
        setAlphaCouple(male, female);

        declareOmegas();
    }


    /**
     * Gives the first wolves outside the alpha couple the ranks beta to epsilon.
     * Gives the rest the omega rank.
     */
    public void declareOmegas() {
        int position = 0;

        for (Werewolf wolf : members) {
            if (isInAlphaCouple(wolf)) {
                continue;
            }

            if (position < OTHER_RANKS.size()) {
                wolf.setRank(OTHER_RANKS.get(position));
            } else {
                wolf.setRank(Rank.OMEGA);
            }

            position++;
        }
    }

    /**
     * Forms a new alpha couple with the given male and the best available female.
     * If there was a previous alpha couple, their ranks are updated accordingly.
     *
     * @param male the new alpha male
     * @throws IllegalArgumentException if the male is not an adult of the pack
     */
    public void formAlphaCouple(Werewolf male) {
        checkAlphaMale(male);
        Werewolf female = findBestAdult(Sex.FEMALE);

        if (alphaCouple != null) {
            updateFormerAlphas(male, female);
        }

        setAlphaCouple(male, female);
    }

    /**
     * Tries again when the pack is missing one or both alphas.
     */
    public void retryIncompleteAlphaCouple() {
        if (alphaCouple == null) {
            createHierarchy();
            return;
        }

        if (alphaCouple.isComplete()) {
            return;
        }

        Werewolf male = alphaCouple.getMale();

        if (male == null) {
            male = findBestAdult(Sex.MALE);
        }

        formAlphaCouple(male);
    }

    /**
     * Lowers the rank of werewolves below the domination limit.
     */
    public void decreaseRankNaturally() {
        for (Werewolf wolf : members) {
            Rank rank = wolf.getRank();

            if (rank == Rank.OMEGA || rank == Rank.LONE) {
                continue;
            }

            if (wolf.getDominationFactor() < GameConfig.RANK_LOSS_THRESHOLD && hasAnotherMemberWithSameSexAndRank(wolf)) {
                wolf.setRank(Rank.values()[rank.ordinal() + 1]);
            }
        }
    }

    private boolean hasAnotherMemberWithSameSexAndRank(Werewolf wolf) {
        for (Werewolf other : members) {
            if (other != wolf && other.getSex() == wolf.getSex() && other.getRank() == wolf.getRank()) {
                return true;
            }
        }
        return false;
    }

    private void checkAlphaMale(Werewolf male) {
        if (male == null) {
            return;
        }

        if (male.getPack() != this || male.getSex() != Sex.MALE || male.getAgeCategory() != AgeCategory.ADULT) {
            throw new IllegalArgumentException("The alpha male must be an adult of the pack");
        }
    }

    private void updateFormerAlphas(Werewolf male, Werewolf female) {
        Werewolf oldMale = alphaCouple.getMale();
        Werewolf oldFemale = alphaCouple.getFemale();

        if (oldFemale != null && oldFemale != female) {
            Rank previousRank = Rank.BETA;

            if (oldMale != null && oldMale.getRank() != Rank.ALPHA) {
                previousRank = oldMale.getRank();
            }

            oldFemale.setRank(previousRank);
        }

        if (oldMale != null && oldMale != male && oldMale.getRank() == Rank.ALPHA) {
            oldMale.setRank(Rank.BETA);
        }
    }

    private Werewolf findBestAdult(Sex sex) {
        Werewolf best = null;

        for (Werewolf wolf : members) {
            if (wolf.getSex() == sex && wolf.getAgeCategory() == AgeCategory.ADULT && (best == null || wolf.getLevel() > best.getLevel())) {
                best = wolf;
            }
        }

        return best;
    }

    private boolean isInAlphaCouple(Werewolf wolf) {
        return alphaCouple != null && (wolf == alphaCouple.getMale() || wolf == alphaCouple.getFemale());
    }

    private void setAlphaCouple(Werewolf male, Werewolf female) {
        if (male == null && female == null) {
            alphaCouple = null;
            return;
        }

        alphaCouple = new AlphaCouple(male, female);

        if (male != null) {
            male.setRank(Rank.ALPHA);
        }

        if (female != null) {
            female.setRank(Rank.ALPHA);
        }
    }

    @Override
    public String toString() {
        return "Pack [members=" + members + ", alpha couple=" + alphaCouple + "]";
    }
}