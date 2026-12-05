package fr.santa.magic.character.werewolf;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

public class Werewolf extends Creature implements Fantastic {
    private static final int DEFAULT_STRENGTH = 50;
    private static final double DEFAULT_IMPETUOSITY = 0.5;

    private int strength;
    private double impetuosity;
    private int dominationFactor;
    private Rank rank;

    private Pack pack;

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

    public Werewolf(Sex sex, Rank rank, int strength) {
        this("Nouveau-ne", sex, 0, strength, DEFAULT_IMPETUOSITY);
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

    @Override
    public String toString() {
        return getName() + "(" + rank + ", niveau" + getLevel() + ")";
    }

    @Override
    public boolean beFantastic() {
        if (!isActive()) {
            return false;
        }else {
            increaseChristmasMagic(GameConfig.WEREWOLF_MAGIC_GAIN);
            return true;
        }
    }
}
