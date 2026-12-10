package fr.santa.magic.character.werewolf;
import fr.santa.magic.util.Listener;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

public class Werewolf extends Creature implements Fantastic, Listener<Howl> {
    private static final int DEFAULT_STRENGTH = 50;
    private static final double DEFAULT_IMPETUOSITY = 0.5;

    private int strength;
    private double impetuosity;
    private int dominationFactor;
    private Rank rank;

    private Pack pack;
    private Colony colony;

    public Werewolf(String name, Sex sex, int age) {
        this(name, sex, age, DEFAULT_STRENGTH, DEFAULT_IMPETUOSITY);
    }

    public Werewolf(String name, Sex sex, int age, int strength, double impetuosity) {
        super(name, sex, age);

        if (strength < GameConfig.MIN_STRENGTH || strength > GameConfig.MAX_STRENGTH) {
            throw new IllegalArgumentException("La force doit être comprise entre 1 et 100");
        }

        if (Double.isNaN(impetuosity) || impetuosity < GameConfig.MIN_IMPETUOSITY || impetuosity > GameConfig.MAX_IMPETUOSITY) {
            throw new IllegalArgumentException("L'impétuosité doit être compris entre 0.0 et 1.0");
        }

        this.strength = strength;
        this.impetuosity = impetuosity;
        this.dominationFactor = GameConfig.START_DOMINATION_FACTOR;
        this.rank = Rank.LONE;
    }

    /**
     * Creates a newborn werewolf, aged 0 and with {@code NEWBORN_MAGIC} magic.
     *
     * @param name the name of the newborn
     * @param sex the sex of the newborn
     * @param rank the rank given to the newborn
     * @param strength the strength of the newborn
     */
    public Werewolf(String name, Sex sex, Rank rank, int strength) {
        this(name, sex, 0, strength, DEFAULT_IMPETUOSITY);
        this.rank = rank;
        decreaseChristmasMagic(getChristmasMagic() - GameConfig.NEWBORN_MAGIC);
    }


    @Override
    public void makeSound() {

    }

    
    public AgeCategory getAgeCategory() {
        int age = getAge();

        if(age >= GameConfig.OLD_AGE) {
            return AgeCategory.OLD;
        }
        if (age >= GameConfig.ADULT_AGE) {
            return AgeCategory.ADULT;
        }
        return AgeCategory.YOUNG;
    }

    public int getStrength() {
        return strength;
    }

    public boolean isLone() {
        return pack == null;
    }

    public void leavePack() {
        if (pack != null) {
            pack.remove(this);
        }
    }

    Pack getPack() {
        return pack;
    }

    void setPack(Pack pack) {
        this.pack = pack;
    }

    public Rank getRank() {
        return rank;
    }

    void setRank(Rank rank) {
        this.rank = rank;
    }

    /**
     * Checks if this werewolf can challenge the target.
     *
     * @param target the werewolf to challenge
     * @return true if the challenge can start
     */
    public boolean considersWeaker(Werewolf target) {
        if (target == null || target == this || pack == null || target.pack != pack) {
            return false;
        }

        if (rank == Rank.LONE || target.rank == Rank.LONE) {
            return false;
        }

        AlphaCouple couple = pack.getAlphaCouple();

        if (couple != null && target == couple.getFemale()) {
            return false;
        }

        if (couple != null && target == couple.getMale() && (getSex() != Sex.MALE || getAgeCategory() != AgeCategory.ADULT)) {
            return false;
        }
        return target.strength <= strength * (1+impetuosity);
    }

    /**
     * Tries to dominate another werewolf.
     *
     * @param target the werewolf to challenge
     * @return true if this werewolf wins
     */
    public boolean tryToDominate(Werewolf target) {
        if (!considersWeaker(target)) {
            return false;
        }

        howl(new DominationHowl(this, false));

        AlphaCouple couple = pack.getAlphaCouple();
        
        boolean challengesAlphaMale = couple != null && target == couple.getMale();


        if (target.rank != Rank.OMEGA && getLevel() <= target.getLevel()) {
            dominationFactor--;
            target.howl(new AggressivenessHowl(target, true));
            if (challengesAlphaMale) {
                leavePack();
            }
            return false;
        }

        
        if (rank != Rank.ALPHA) {
            Rank previousRank = rank;
            rank = target.rank;
            target.rank = previousRank;
        }

        dominationFactor++;
        
        target.dominationFactor--;

        if (challengesAlphaMale ) {
            pack.formAlphaCouple(this);
        }

        target.howl(new SubmissionHowl(target, true));

        return true;
    }

    /**
     * Returns the domination factor.
     *
     * @return the current domination factor
     */
    public int getDominationFactor() {
        return dominationFactor;
    }

    public int getLevel() {
        int agePoints = switch (getAgeCategory()) {
            case YOUNG -> GameConfig.YOUNG_LEVEL_POINTS;
            case ADULT -> GameConfig.ADULT_LEVEL_POINTS;
            case OLD -> GameConfig.OLD_LEVEL_POINTS;
        };

        int dominationPoints = dominationFactor * GameConfig.DOMINATION_LEVEL_WEIGHT;
        int rankPoints = 0;

        if (rank != Rank.LONE) {
            int rankPosition = Rank.OMEGA.ordinal() - rank.ordinal() + 1;
            rankPoints = rankPosition * GameConfig.RANK_LEVEL_WEIGHT;
        }

        return strength + agePoints + dominationPoints + rankPoints;
    }

    Colony getColony() {
        return colony;
    }

    void setColony(Colony colony) {
        this.colony = colony;
    }

    /**
     * Checks if this werewolf can hear a howl.
     *
     * @return true if the werewolf can hear
     */
    public boolean canHear() {
        if (!isActive()) {
            return false;
        }

        if (getAgeCategory() == AgeCategory.OLD) {
            return colony != null && colony.oldWerewolfCanHear();
        }
        return true;
    }

    /**
     * Sends a howl through the colony.
     *
     * @param howl the howl to send
     */
    public void howl(Howl howl) {
        if (howl.getEmitter() != this) {
            throw new IllegalArgumentException("The emitter of the howl must be this werewolf");
        }

        if (colony != null) {
            colony.getHowls().publish(howl);
        }
    }

    /**
     * Receives a howl from the colony.
     *
     * @param howl the howl that was sent
     */   
    @Override
    public void onEvent(Howl howl) {
        if (howl.getEmitter() != this && canHear()) {
            howl.react(this);
        }
    }

    @Override
    public String toString() {
        return getName() + "(" + rank + ", niveau" + getLevel() + ")";
    }

    @Override
    public boolean beFantastic() {
        return this.performActivity(GameConfig.WEREWOLF_MAGIC_GAIN, GameConfig.FANTASTIC_FATIGUE_COST);
    }
}
