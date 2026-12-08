package fr.santa.magic.character.humanoid;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.ability.Playful;
import fr.santa.magic.ability.Worker;
import fr.santa.magic.character.Humanoid;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

import java.util.Random;

public class Sprite extends Humanoid implements Playful, Fantastic, Worker {
    private SpriteState state;

    public Sprite(String name, Sex sex, int age) {
        super(name, sex, age);
        this.state = new NormalState();
    }

    /**
     * Set the state of the sprite
     *
     * @param state the state we want to apply at the sprite
     * @throws IllegalArgumentException state must not be null
     */
    public void setState(SpriteState state) {
        if (state == null) {
            throw new IllegalArgumentException("state is null");
        }
        this.state = state;
    }

    /**
     * True if the sprite is currently a prankster, false otherwise.
     * @return true for isPrankster and false for other statement
     */
    public boolean isPrankster() {
        return state.isPrankster();
    }

    /**
     * advances the Sprite’s state by one turn
     * @param random for isPrankster and false for other statement
     */
    public void nextTurn(Random random) {
        state.nextTurn(this, random);
    }

    @Override
    public void makeSound() {

    }

    @Override
    public boolean beFantastic() {
        return this.performActivity(GameConfig.FANTASTIC_MAGIC_GAIN, GameConfig.FANTASTIC_FATIGUE_COST);
    }

    @Override
    public boolean haveFun() {
        return this.performActivity(GameConfig.FUN_MAGIC_GAIN, GameConfig.FUN_FATIGUE_COST);
    }

    @Override
    public boolean work() {
        return this.performActivity(GameConfig.WORK_MAGIC_GAIN, GameConfig.WORK_FATIGUE_COST);
    }
}
