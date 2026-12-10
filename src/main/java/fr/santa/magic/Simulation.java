package fr.santa.magic;

import fr.santa.magic.building.Building;
import fr.santa.magic.building.Enclosure;
import fr.santa.magic.building.Maintainable;
import fr.santa.magic.building.Storehouse;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.werewolf.Colony;
import fr.santa.magic.character.werewolf.Pack;
import fr.santa.magic.character.werewolf.Werewolf;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.exception.VillageException;
import fr.santa.magic.food.FoodKind;
import fr.santa.magic.ui.Menu;
import fr.santa.magic.village.GameClock;
import fr.santa.magic.village.Santa;
import fr.santa.magic.village.Village;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Plays the village turn by turn: every step of a turn is its own short method.
 */
public class Simulation {
    private final Village village;
    private final Colony colony;
    private final GameClock clock;
    private final Santa santa;
    private final Menu menu;
    private final Random random;

    public Simulation(Village village, Colony colony, GameClock clock, Santa santa, Menu menu, Random random) {
        this.village = village;
        this.colony = colony;
        this.clock = clock;
        this.santa = santa;
        this.menu = menu;
        this.random = random;
    }

    /**
     * Plays one full turn.
     * @return true if the game should continue, false if it is won or lost
     */
    public boolean playTurn() {
        randomizeStates();
        dirtyAndRestock();
        makeSounds();
        moveSomeCharacters();
        runActivities();
        endTurnForCharacters();
        handleFuneralEncounters();
        updateColony();
        removeDead();
        santaTurn();
        boolean gameOver = checkEndOfGame();
        clock.nextTurn();
        return !gameOver;
    }

    private void randomizeStates() {
        for (Character c : village.getAllCharacters()) {
            if (random.nextInt(100) < GameConfig.RANDOM_EVENT_CHANCE) {
                c.increaseOrDecreaseFoodBar(randomSwing());
            }
            if (random.nextInt(100) < GameConfig.RANDOM_EVENT_CHANCE) {
                c.increaseOrDecreaseFatigue(randomSwing());
            }
        }
    }

    private int randomSwing() {
        return random.nextInt(2 * GameConfig.STATE_CHANGE_AMPLITUDE + 1) - GameConfig.STATE_CHANGE_AMPLITUDE;
    }

    private void dirtyAndRestock() {
        for (Building b : village.getBuildings()) {
            if (b instanceof Maintainable m && random.nextInt(100) < m.getDirtChance()) {
                m.getDirtier();
            }
            if (b instanceof Storehouse storehouse && random.nextInt(100) < GameConfig.RANDOM_EVENT_CHANCE) {
                FoodKind kind = FoodKind.values()[random.nextInt(FoodKind.values().length)];
                storehouse.store(kind, GameConfig.RESTOCK_QUANTITY);
            }
        }
    }

    private void makeSounds() {
        for (Character c : village.getAllCharacters()) {
            if (random.nextInt(100) < GameConfig.RANDOM_EVENT_CHANCE) {
                c.makeSound();
            }
        }
    }

    private void moveSomeCharacters() {
        List<Building> buildings = village.getBuildings();
        if (buildings.size() < 2) {
            return;
        }
        for (Character c : village.getAllCharacters()) {
            if (random.nextInt(100) >= GameConfig.RANDOM_EVENT_CHANCE) {
                continue;
            }
            Building from = village.findBuildingOf(c);
            Building to = buildings.get(random.nextInt(buildings.size()));
            if (from == null || from == to) {
                continue;
            }
            try {
                village.move(c, from, to);
            } catch (VillageException e) {

            }
        }
    }

    private void runActivities() {
        for (Building b : village.getBuildings()) {
            b.performActivities();
        }
    }

    private void endTurnForCharacters() {
        for (Character c : village.getAllCharacters()) {
            village.endOfTurn(c);
        }
    }

    private void handleFuneralEncounters(){
        village.checkDeadlyEncounters(random);
    }

    private void attemptDominations(Pack pack) {
        List<Werewolf> members = pack.getMembers();
        for (Werewolf attacker : members) {
            if (random.nextInt(100) < GameConfig.RANDOM_EVENT_CHANCE) {
                Werewolf target = members.get(random.nextInt(members.size()));
                attacker.tryToDominate(target);
            }
        }
    }

    private void updateColony() {
        List<Enclosure> enclosures = new ArrayList<>();
        for (Building b : village.getBuildings()) {
            if (b instanceof Enclosure enclosure) {
                enclosures.add(enclosure);
            }
        }

        colony.updatePacks(enclosures, clock.getTurn());

        for (Pack pack : colony.getPacks()) {
            pack.decreaseRankNaturally();
            attemptDominations(pack);
        }

        for (Werewolf transformed : colony.updateWerewolves()) {
            village.markDead(transformed);
        }
    }

    private void removeDead() {
        village.removeDeadCharacters();
    }

    private void santaTurn() {
        santa.resetActions();
        menu.playTurn();
    }

    private boolean checkEndOfGame() {
        // a faire plus tard pour l'issue 50
        return false;
    }
}
