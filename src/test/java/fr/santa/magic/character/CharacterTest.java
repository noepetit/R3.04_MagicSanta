package fr.santa.magic.character;

import fr.santa.magic.character.werewolf.Werewolf;
import fr.santa.magic.character.humanoid.Elf;
import fr.santa.magic.character.humanoid.Fairy;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.character.humanoid.Visitor;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.food.Biscuit;
import fr.santa.magic.food.Oatmeal;
import fr.santa.magic.util.Listener;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * Tests the needs, the magic and the rest of a character.
 */
public class CharacterTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    private Visitor newVisitor() {
        return new Visitor("Tom", Sex.MALE, 9);
    }

    private Fairy newFairy() {
        return new Fairy("Noemi", Sex.FEMALE, 34);
    }

    private Elf newElf() {
        return new Elf("Jacques", Sex.MALE, 57);
    }

    @Test
    public void newCharacterStartsWithConfigValues() {
        Sprite sprite = newSprite();

        assertEquals(GameConfig.START_HUNGER, sprite.getFoodBar());
        assertEquals(GameConfig.START_FATIGUE, sprite.getFatigue());
        assertEquals(GameConfig.START_MAGIC, sprite.getChristmasMagic());
        assertTrue(sprite.isActive());
    }

    @Test
    public void magicIncreases() {
        Sprite sprite = newSprite();

        sprite.increaseChristmasMagic(5);

        assertEquals(GameConfig.START_MAGIC + 5, sprite.getChristmasMagic());
    }

    @Test
    public void magicDecreases() {
        Sprite sprite = newSprite();

        sprite.decreaseChristmasMagic(5);

        assertEquals(GameConfig.START_MAGIC - 5, sprite.getChristmasMagic());
    }

    @Test
    public void magicNeverGoesAboveMax() {
        Sprite sprite = newSprite();

        sprite.increaseChristmasMagic(1000);

        assertEquals(GameConfig.MAX_STAT, sprite.getChristmasMagic());
    }

    @Test
    public void magicNeverGoesBelowMin() {
        Sprite sprite = newSprite();

        sprite.decreaseChristmasMagic(1000);

        assertEquals(GameConfig.MIN_STAT, sprite.getChristmasMagic());
    }

    @Test
    public void restMakesCharacterInactive() {
        Sprite sprite = newSprite();

        sprite.rest();

        assertFalse(sprite.isActive());
    }

    @Test
    public void startActivityMakesCharacterActiveAgain() {
        Sprite sprite = newSprite();
        sprite.rest();

        sprite.startActivity();

        assertTrue(sprite.isActive());
    }

    @Test
    public void activeCharacterEatsWithoutGoingAboveMax() {
        Sprite sprite = newSprite();

        sprite.eat(new Biscuit());

        assertEquals(GameConfig.MAX_STAT, sprite.getFoodBar());
    }

    /**
     * Checks that eating the most nourishing food many times never exceeds the max.
     */
    @Test
    public void eatingManyMealsNeverExceedsMax() {
        Sprite sprite = newSprite();
        for (int i = 0; i < 3; ++i) {
            sprite.eat(new Oatmeal());
        }

        assertEquals(GameConfig.MAX_STAT, sprite.getFoodBar());
    }

    @Test
    public void restingCharacterDoesNotEat() {
        Sprite sprite = newSprite();
        sprite.rest();
        int before = sprite.getFoodBar();

        sprite.eat(new Biscuit());

        assertEquals(before, sprite.getFoodBar());
    }

    @Test
    public void visitorDoublesGains() {
        Visitor visitor = newVisitor();

        visitor.increaseChristmasMagic(5);

        assertEquals(GameConfig.START_MAGIC + 10, visitor.getChristmasMagic());
    }

    @Test
    public void visitorDoesNotDoubleLosses() {
        Visitor visitor = newVisitor();

        visitor.decreaseChristmasMagic(5);

        assertEquals(GameConfig.START_MAGIC - 5, visitor.getChristmasMagic());
    }

    // test GAIN visitor :
    @Test
    public void visitorGainsDoubleWhenHavingFun() {
        Visitor visitor = newVisitor();

        boolean performed = visitor.haveFun();

        assertEquals(GameConfig.START_MAGIC + 2 * GameConfig.FUN_MAGIC_GAIN, visitor.getChristmasMagic());
        assertTrue(performed);
    }

    // test GAIN sprite :
    @Test
    public void spriteGainsWhenHavingFun() {
        Sprite sprite = newSprite();

        boolean performed = sprite.haveFun();

        assertEquals(GameConfig.START_MAGIC + GameConfig.FUN_MAGIC_GAIN, sprite.getChristmasMagic());
        assertTrue(performed);
    }

    @Test
    public void spriteGainsWhenWork() {
        Sprite sprite = newSprite();

        boolean performed = sprite.work();

        assertEquals(GameConfig.START_MAGIC + GameConfig.WORK_MAGIC_GAIN, sprite.getChristmasMagic());
        assertTrue(performed);
    }

    @Test
    public void spriteGainsWhenFantastic() {
        Sprite sprite = newSprite();

        boolean performed = sprite.beFantastic();

        assertEquals(GameConfig.START_MAGIC + GameConfig.FANTASTIC_MAGIC_GAIN, sprite.getChristmasMagic());
        assertTrue(performed);
    }

    // Test Gain Elf :
    @Test
    public void elfGainsWhenWork() {
        Elf elf = newElf();

        boolean performed = elf.work();

        assertEquals(GameConfig.START_MAGIC + GameConfig.WORK_MAGIC_GAIN, elf.getChristmasMagic());
        assertTrue(performed);
    }

    // Test Gain Fairy :
    @Test
    public void fairyGainsWhenWork() {
        Fairy fairy = newFairy();

        boolean performed = fairy.work();

        assertEquals(GameConfig.START_MAGIC + GameConfig.WORK_MAGIC_GAIN, fairy.getChristmasMagic());
        assertTrue(performed);

    }

    @Test
    public void fairyGainsWhenFantastic() {
        Fairy fairy = newFairy();

        boolean performed = fairy.beFantastic();

        assertEquals(GameConfig.START_MAGIC + GameConfig.FANTASTIC_MAGIC_GAIN, fairy.getChristmasMagic());
        assertTrue(performed);
    }

    // Test Repos :
    @Test
    public void spriteGainsWhenRepos() {
        Sprite sprite = newSprite();

        sprite.rest();
        boolean performed = sprite.work();

        assertEquals(GameConfig.START_MAGIC, sprite.getChristmasMagic());
        assertFalse(performed);
    }

    // Test magic change :
    @Test
    public void increaseMagicPublishesPositiveChange() {
        Sprite sprite = newSprite();
        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
            }
        };
        sprite.getMagicEvents().subscribe(listener);
        sprite.increaseChristmasMagic(3);

        assertEquals(1, receivedEvents.size());
        assertEquals(3, receivedEvents.getFirst().delta());
        assertSame(sprite, receivedEvents.getFirst().source());
    }

    @Test
    public void decreaseMagicPublishesNegativeChange() {
        Sprite sprite = newSprite();
        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
            }
        };
        sprite.getMagicEvents().subscribe(listener);
        sprite.decreaseChristmasMagic(3);

        assertEquals(1, receivedEvents.size());
        assertEquals(-3, receivedEvents.getFirst().delta());
        assertSame(sprite, receivedEvents.getFirst().source());
    }

    @Test
    public void increaseMagicCapsDeltaAtMax() {
        Sprite sprite = newSprite();
        sprite.increaseChristmasMagic(GameConfig.MAX_STAT - (GameConfig.START_MAGIC + 2));
        int difference = GameConfig.MAX_STAT - sprite.getChristmasMagic();

        assertTrue(difference >= 1);

        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
            }
        };

        sprite.getMagicEvents().subscribe(listener);
        sprite.increaseChristmasMagic(difference + 10);

        assertEquals(1, receivedEvents.size());
        assertEquals(GameConfig.MAX_STAT, sprite.getChristmasMagic());
        assertEquals(difference, receivedEvents.getFirst().delta());
    }

    @Test
    public void increaseMagicAtMaxPublishesNothing() {
        Sprite sprite = newSprite();
        sprite.increaseChristmasMagic(GameConfig.MAX_STAT - GameConfig.START_MAGIC);

        assertEquals(GameConfig.MAX_STAT, sprite.getChristmasMagic());

        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
            }
        };
        sprite.getMagicEvents().subscribe(listener);
        sprite.increaseChristmasMagic(10);

        assertTrue(receivedEvents.isEmpty());
    }

    // Test endOfTurn :

    /**
     * Set fatigue to a Character with a target value.
     *
     * @param character   Character who changes the level of fatigue.
     * @param targetValue the target we want.
     */
    private void setFatigueTo(Character character, int targetValue) {
        character.increaseOrDecreaseFatigue(targetValue - character.getFatigue());
    }

    /**
     * Check if the Character is not active when we increase his fatigue to REST_THRESHOLD + 5
     */
    @Test
    public void characterAboveRestThresholdGoesToRest() {
        Sprite sprite = newSprite();
        setFatigueTo(sprite, GameConfig.REST_THRESHOLD + 5);
        sprite.endOfTurn(true);

        assertFalse(sprite.isActive());
    }

    /**
     * Check if the Character is not active when we increase his fatigue to REST_THRESHOLD - 5 and if his fatigue after "endOfTurn()" has decrease of REST_RECOVERY
     */
    @Test
    public void restingCharacterBetweenThresholdsStaysAtRest() {
        Sprite sprite = newSprite();
        sprite.rest();
        setFatigueTo(sprite, GameConfig.REST_THRESHOLD - 5);
        int fatigueBefore = sprite.getFatigue();
        sprite.endOfTurn(true);

        assertFalse(sprite.isActive());
        assertEquals(fatigueBefore - GameConfig.REST_RECOVERY, sprite.getFatigue());
    }

    /**
     * Check if the Character is active when its fatigue is set to WAKE_THRESHOLD - 5 after call "endOfTurn()"
     */
    @Test
    public void restingCharacterBelowWakeThresholdWakesUp() {
        Sprite sprite = newSprite();
        sprite.rest();
        setFatigueTo(sprite, GameConfig.WAKE_THRESHOLD - 5);
        sprite.endOfTurn(true);

        assertTrue(sprite.isActive());
    }

    /**
     * Check if the Character is active when we increase his fatigue to REST_THRESHOLD
     */
    @Test
    public void activeCharacterAtRestThresholdStaysActive() {
        Sprite sprite = newSprite();
        setFatigueTo(sprite, GameConfig.REST_THRESHOLD);
        sprite.endOfTurn(true);

        assertEquals(GameConfig.REST_THRESHOLD, sprite.getFatigue());
        assertTrue(sprite.isActive());
    }

    /**
     * Check if the Character is not active when its fatigue is set to WAKE_THRESHOLD + REST_RECOVERY
     */
    @Test
    public void restingCharacterLandingOnWakeThresholdStaysAtRest() {
        Sprite sprite = newSprite();
        sprite.rest();
        setFatigueTo(sprite, GameConfig.WAKE_THRESHOLD + GameConfig.REST_RECOVERY);
        sprite.endOfTurn(true);

        assertEquals(GameConfig.WAKE_THRESHOLD, sprite.getFatigue());
        assertFalse(sprite.isActive());
    }

    /**
     * Checks that a resting character outside a rest building does not recover.
     */
    @Test
    public void restingCharacterOutsideRestBuildingKeepsFatigue() {
        Sprite sprite = newSprite();
        sprite.rest();
        setFatigueTo(sprite, GameConfig.WAKE_THRESHOLD - 5);
        int fatigueBefore = sprite.getFatigue();
        sprite.endOfTurn(false);

        assertEquals(fatigueBefore, sprite.getFatigue());
        assertFalse(sprite.isActive());
    }

    // Test performActivity

    /**
     * Checks that {@code work()} raises fatigue for sprite.
     */
    @Test
    public void spriteWorkRaisesFatigue() {
        Sprite sprite = newSprite();
        int fatigueBefore = sprite.getFatigue();

        sprite.work();

        assertEquals(fatigueBefore + GameConfig.WORK_FATIGUE_COST, sprite.getFatigue());
    }

    /**
     * Checks that {@code haveFun()} raises fatigue for sprite.
     */
    @Test
    public void spriteHaveFunRaisesFatigue() {
        Sprite sprite = newSprite();
        int fatigueBefore = sprite.getFatigue();

        sprite.haveFun();

        assertEquals(fatigueBefore + GameConfig.FUN_FATIGUE_COST, sprite.getFatigue());
    }

    /**
     * Checks that {@code beFantastic()} raises fatigue for sprite.
     */
    @Test
    public void spriteBeFantasticRaisesFatigue() {
        Sprite sprite = newSprite();
        int fatigueBefore = sprite.getFatigue();

        sprite.beFantastic();

        assertEquals(fatigueBefore + GameConfig.FANTASTIC_FATIGUE_COST, sprite.getFatigue());
    }

    /**
     * Checks that a visitor's fatigue cost is not doubled; only its magic gain is.
     */
    @Test
    public void visitorFatigueCostIsNotDoubled() {
        Visitor visitor = newVisitor();
        int fatigueBefore = visitor.getFatigue();

        visitor.haveFun();

        assertEquals(fatigueBefore + GameConfig.FUN_FATIGUE_COST, visitor.getFatigue());
    }

    /**
     * Checks that a werewolf's fantastic activity costs the same fatigue as for other characters; only its magic gain is reduced.
     */
    @Test
    public void werewolfFantasticCostsSameFatigue() {
        Werewolf werewolf = new Werewolf("gertrude", Sex.MALE, 34);
        int fatigueBefore = werewolf.getFatigue();

        werewolf.beFantastic();

        assertEquals(fatigueBefore + GameConfig.FANTASTIC_FATIGUE_COST, werewolf.getFatigue());
    }

    /**
     * Checks that a resting character pays no fatigue and gains no magic.
     */
    @Test
    public void restingCharacterPaysNoFatigue() {
        Sprite sprite = newSprite();
        sprite.rest();
        int fatigueBefore = sprite.getFatigue();
        int magicBefore = sprite.getChristmasMagic();

        boolean performed = sprite.work();

        assertFalse(performed);
        assertEquals(fatigueBefore, sprite.getFatigue());
        assertEquals(magicBefore, sprite.getChristmasMagic());
    }

    /**
     * Checks that fatigue never exceeds {@code MAX_STAT}
     */
    @Test
    public void fatigueIsCappedAtMax() {
        Sprite sprite = newSprite();
        setFatigueTo(sprite, GameConfig.MAX_STAT - 1);

        sprite.work();

        assertEquals(GameConfig.MAX_STAT, sprite.getFatigue());
    }

    /**
     * Checks that working costs more fatigue than being fantastic or having fun.
     */
    @Test
    public void workCostsMoreFatigueThanOtherActivities() {
        assertTrue(GameConfig.WORK_FATIGUE_COST > GameConfig.FANTASTIC_FATIGUE_COST);
        assertTrue(GameConfig.WORK_FATIGUE_COST > GameConfig.FUN_FATIGUE_COST);
    }
}