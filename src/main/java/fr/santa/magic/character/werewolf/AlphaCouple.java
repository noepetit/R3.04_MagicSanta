package fr.santa.magic.character.werewolf;

public class AlphaCouple {
    private final Werewolf male;
    private final Werewolf female;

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

    public boolean isComplete() {
        return male != null && female != null;
    }

    @Override
    public String toString() {
        return "Couple alpha [mâle=" + male + ", femelle=" + female + "]";
    }
}