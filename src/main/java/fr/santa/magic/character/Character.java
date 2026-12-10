package fr.santa.magic.character;

import fr.santa.magic.config.GameConfig;
import fr.santa.magic.food.Food;
import fr.santa.magic.util.EventSource;

/**
 * Represents a character of the village, with its needs and its Christmas magic.
 */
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

    /**
     * Creates an active character with the starting hunger, fatigue and magic.
     *
     * @param name the name of the character
     * @param sex the sex of the character
     * @param age the age of the character
     */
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

    /**
     * Records that the character made a sound this turn.
     */
    public void makeSound() {
        madeSoundThisTurn = true;
    }

    /**
     * Checks whether the character made a sound this turn.
     *
     * @return true if it made a sound, false otherwise
     */
    public boolean hasMadeSoundThisTurn() {
        return madeSoundThisTurn;
    }

    /**
     * Forgets the sound made this turn.
     */
    public void resetSound() {
        madeSoundThisTurn = false;
    }

    /**
     * Returns the name of the character.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the sex of the character.
     *
     * @return the sex
     */
    public Sex getSex() {
        return sex;
    }

    /**
     * Returns the age of the character.
     *
     * @return the age, in years
     */
    public int getAge() {
        return age;
    }

    /**
     * Makes the character one year older.
     */
    public void growOld() {
        age++;
    }

    /**
     * Returns the food bar, from 0 (starving) to 100 (full).
     *
     * @return the food bar
     */
    public int getFoodBar() {
        return foodBar;
    }

    /**
     * Returns the fatigue, from 0 (rested) to 100 (exhausted).
     *
     * @return the fatigue
     */
    public int getFatigue() {
        return fatigue;
    }

    /**
     * Returns the Christmas magic of the character.
     *
     * @return the Christmas magic
     */
    public int getChristmasMagic() {
        return christmasMagic;
    }

    /**
     * Checks whether the character is active, that is, not at rest.
     *
     * @return true if active, false if at rest
     */
    public boolean isActive() {
        return this.active;
    }

    /**
     * Fills the food bar with the food, only if the character is active.
     *
     * @param food the food eaten
     */
    public void eat(Food food) {
        if (this.active) {
            increaseOrDecreaseFoodBar(food.getNutritionalValue());
        }
    }

    /**
     * Puts the character at rest.
     */
    public void rest() {
        this.active = false;
    }

    /**
     * Wakes the character up.
     */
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

    /**
     * Increases the Christmas magic, capped at {@code MAX_STAT}.
     *
     * @param amount the amount to add
     */
    public void increaseChristmasMagic(int amount) {
        applyMagicVariation(amount);
    }

    /**
     * Decreases the Christmas magic, down to {@code MIN_STAT}.
     *
     * @param amount the amount to remove
     */
    public void decreaseChristmasMagic(int amount) {
        applyMagicVariation(-amount);
    }

    /**
     * Applies a magic variation, caps it and publishes a {@code MagicChange} if the magic changed.
     *
     * @param signedAmount the signed amount to add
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

    /**
     * Changes the food bar, kept between {@code MIN_STAT} and {@code MAX_STAT}.
     *
     * @param amount the signed amount to add
     */
    public void increaseOrDecreaseFoodBar(int amount) {
        this.foodBar += amount;
        this.foodBar = Math.clamp(this.foodBar, GameConfig.MIN_STAT, GameConfig.MAX_STAT);
    }

    /**
     * Changes the fatigue, kept between {@code MIN_STAT} and {@code MAX_STAT}.
     *
     * @param amount the signed amount to add
     */
    public void increaseOrDecreaseFatigue(int amount) {
        this.fatigue += amount;
        this.fatigue = Math.clamp(this.fatigue, GameConfig.MIN_STAT, GameConfig.MAX_STAT);
    }

    /**
     * Returns the event source used to subscribe to magic changes.
     *
     * @return the magic event source
     */
    public EventSource<MagicChange> getMagicEvents() {
        return magicEvents;
    }

    /**
     * Performs an activity: if the character is active, its Christmas magic and its fatigue both increase.
     * @param magicGain the magic gained by the activity
     * @param fatigueCost the fatigue added by the activity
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
