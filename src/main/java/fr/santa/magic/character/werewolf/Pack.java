package fr.santa.magic.character.werewolf;

import fr.santa.magic.character.Sex;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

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

    public void add(Werewolf wolf) {
        if (wolf.getPack() == this) {
            return;
        }

        if (wolf.getPack() != null) {
            throw new IllegalArgumentException("Ce loup appartient déjà à une meute");
        }

        members.add(wolf);
        wolf.setPack(this);
    }

    public void add(Collection<Werewolf> wolves) {
        for (Werewolf wolf : wolves) {
            add(wolf);
        }
    }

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
    }

    public void createHierarchy() {
        members.sort(Comparator.comparingInt(Werewolf::getLevel).reversed());

        Werewolf male = findBestAdult(Sex.MALE);
        Werewolf female = findBestAdult(Sex.FEMALE);
        setAlphaCouple(male, female);

        declareOmegas();
    }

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

    public void formAlphaCouple(Werewolf male) {
        checkAlphaMale(male);
        Werewolf female = findBestAdult(Sex.FEMALE);

        if (alphaCouple != null) {
            updateFormerAlphas(male, female);
        }

        setAlphaCouple(male, female);
    }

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

    private void checkAlphaMale(Werewolf male) {
        if (male == null) {
            return;
        }

        if (male.getPack() != this || male.getSex() != Sex.MALE || male.getAgeCategory() != AgeCategory.ADULT) {
            throw new IllegalArgumentException("Le mâle alpha doit être un adulte de la meute");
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
        return "Meute [membres=" + members + ", couple alpha=" + alphaCouple + "]";
    }
}