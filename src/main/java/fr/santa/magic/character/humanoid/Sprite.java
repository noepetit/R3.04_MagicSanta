package fr.santa.magic.character.humanoid;

import fr.santa.magic.ability.Fantastic;
import fr.santa.magic.ability.Playful;
import fr.santa.magic.ability.Worker;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Humanoid;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;

import java.util.List;
import java.util.Random;

/**
 * Sprite that can temporarily become a prankster, using the State design pattern.
 */
public class Sprite extends Humanoid implements Playful, Fantastic, Worker {
    private SpriteState state;

    /**
     * Creates a sprite in the normal state.
     *
     * @param name the name of the sprite
     * @param sex  the sex of the sprite
     * @param age  the age of the sprite
     */
    public Sprite(String name, Sex sex, int age) {
        super(name, sex, age);
        this.state = new NormalState();
    }

    /**
     * Sets the state of this sprite.
     *
     * @param state the new state
     * @throws IllegalArgumentException if {@code state} is null
     */
    public void setState(SpriteState state) {
        if (state == null) {
            throw new IllegalArgumentException("state must not be null");
        }
        this.state = state;
    }

    /**
     * Returns whether this sprite is currently a prankster.
     *
     * @return true if this sprite is a prankster, false otherwise
     */
    public boolean isPrankster() {
        return state.isPrankster();
    }

    /**
     * Advances the state of this sprite by one turn.
     *
     * @param random the shared random generator
     */
    public void nextTurn(Random random) {
        state.nextTurn(this, random);
    }

    /**
     * Plays a prank on the witnesses if this sprite is a prankster.
     * Creatures lose magic, humanoids gain it unless they are at work.
     *
     * @param prank     the prank played, which does not change the effect
     * @param witnesses the characters in the same building
     * @param workplace true if the building is a workplace, false otherwise
     * @throws IllegalArgumentException if {@code prank} or {@code witnesses} is null, or a witness is null
     */
    public void playPrank(Prank prank, List<Character> witnesses, boolean workplace) {
        if (prank == null) {
            throw new IllegalArgumentException("prank must not be null");
        }
        if (witnesses == null) {
            throw new IllegalArgumentException("witnesses must not be null");
        }
        for (Character witness : witnesses) {
            if (witness == null) {
                throw new IllegalArgumentException("witnesses must not contain null");
            }
        }

        if (!this.isPrankster()) {
            return;
        }

        for (Character witness : witnesses) {
            if (witness == this) {
                continue;
            }
            affectWitness(witness, workplace);
        }
    }

    /**
     * Applies the effect of a prank to one witness.
     *
     * @param witness   the character who sees the prank
     * @param workplace true if the building is a workplace, false otherwise
     */
    private void affectWitness(Character witness, boolean workplace) {
        switch (witness) {
            case Creature creature -> creature.decreaseChristmasMagic(GameConfig.PRANK_MAGIC_EFFECT);
            case Humanoid humanoid -> {
                if (!(workplace && humanoid instanceof Worker)) {
                    humanoid.increaseChristmasMagic(GameConfig.PRANK_MAGIC_EFFECT);
                }
            }
        }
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

    // java doc généré à l'aide de l'intelligence artificiel.
}
