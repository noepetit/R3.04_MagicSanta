package fr.santa.magic.character;

import fr.santa.magic.config.GameConfig;
import fr.santa.magic.food.Food;
import fr.santa.magic.util.EventSource;

public abstract sealed class Character permits Humanoid, Creature {

    private String name;
    private Sex sex;
    private int age;
    private int foodBar; // 0 = affamé, 100 = rassasié
    private int fatigue; // 0 = en pleine forme, 100 = épuisé
    private boolean active;
    private boolean madeSoundThisTurn;
    private int christmasMagic;
    private final EventSource<MagicChange> magicEvents;

    public Character(String name, Sex sex, int age) {
        this.name = name;
        this.sex = sex;
        this.age = age;
        this.foodBar = GameConfig.START_HUNGER;
        this.fatigue = GameConfig.START_FATIGUE;
        this.active = true;
        this.christmasMagic = GameConfig.START_MAGIC;
        this.magicEvents = new EventSource<>();
    }

    public void makeSound() {
        madeSoundThisTurn = true;
    }

    public boolean hasMadeSoundThisTurn() {
        return madeSoundThisTurn;
    }

    public void resetSound() {
        madeSoundThisTurn = false;
    }

    public String getName() {
        return name;
    }

    public Sex getSex() {
        return sex;
    }

    public int getAge() {
        return age;
    }

    public void growOld() {
        age++;
    }

    public int getFoodBar() {
        return foodBar;
    }

    public int getFatigue() {
        return fatigue;
    }

    public int getChristmasMagic() {
        return christmasMagic;
    }

    public boolean isActive() {
        return this.active;
    }

    public void eat(Food food) {
        if (this.active) {
            increaseOrDecreaseFoodBar(food.getNutritionalValue());
        }
    }

    public void rest() {
        this.active = false;
    }

    public void startActivity() {
        this.active = true;
    }

    /**
     * Puts the character at rest above {@code REST_THRESHOLD} and, if it is in a rest building, lets it recover and wakes it up under {@code WAKE_THRESHOLD}.
     * @param inRestBuilding true if the character is in a rest building
     */
    public void endOfTurn(boolean inRestBuilding) {
        if (this.active) {
            if (this.getFatigue() > GameConfig.REST_THRESHOLD) {
                this.rest();
            }
        } else if (inRestBuilding) {
            increaseOrDecreaseFatigue(-GameConfig.REST_RECOVERY);
            if (this.getFatigue() < GameConfig.WAKE_THRESHOLD) {
                this.startActivity();
            }
        }
    }

    public void increaseChristmasMagic(int amount) {
        applyMagicVariation(amount);
    }

    public void decreaseChristmasMagic(int amount) {
        applyMagicVariation(-amount);
    }

    /**
     * Applies variation of magic (+ or -), caps it, publishes a MagicChange if delta not 0
     * @param signedAmount amount signed
     */
    private void applyMagicVariation(int signedAmount) {
        int christmasMagicBefore = this.christmasMagic;
        this.christmasMagic += signedAmount;
        this.christmasMagic = Math.clamp(this.christmasMagic, GameConfig.MIN_STAT, GameConfig.MAX_STAT);
        int delta = this.christmasMagic - christmasMagicBefore;
        if (delta != 0 ) {
            MagicChange magicChange = new MagicChange(this, delta);
            this.magicEvents.publish(magicChange);
        }
    }

    public void increaseOrDecreaseFoodBar(int amount) {
        this.foodBar += amount;
        this.foodBar = Math.clamp(this.foodBar, GameConfig.MIN_STAT, GameConfig.MAX_STAT);
    }

    public void increaseOrDecreaseFatigue(int amount) {
        this.fatigue += amount;
        this.fatigue = Math.clamp(this.fatigue, GameConfig.MIN_STAT, GameConfig.MAX_STAT);
    }

    /**
     * Give access to the event source to subscribe to magic changes
     * @return magicEvents The magic events
     */
    public EventSource<MagicChange> getMagicEvents() {
        return magicEvents;
    }

    /**
     * Performs an activity: if the character is active, its Christmas magic and its fatigue both increase.
     * @param magicGain Magic gain win by activity
     * @param fatigueCost Fatigue cost by activity
     * @return true if the activity took place, false if the character is at rest
     */
    protected boolean performActivity(int magicGain, int fatigueCost) {
        if (!isActive()) {
            return false;
        } else {
            increaseChristmasMagic(magicGain);
            increaseOrDecreaseFatigue(fatigueCost);
            return true;
        }
    }
}
