package fr.santa.magic.character.werewolf;

import fr.santa.magic.building.Enclosure;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.util.EventSource;
import fr.santa.magic.exception.AccessDeniedException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Shares howls between registered werewolves.
 */
public class Colony {

    private final EventSource<Howl> howls = new EventSource<>();
    private final List<Werewolf> werewolves = new ArrayList<>();

    private final Map<Pack, Enclosure> packEnclosures = new LinkedHashMap<>();
    private final Random random;

    /**
     * Creates a colony with the shared random generator.
     *
     * @param random the random generator used by the game
     */
    public Colony(Random random) {
        this.random = random;
    }

    /**
     * Connects a werewolf to this colony's howl channel.
     *
     * @param wolf the werewolf to register
     */
    public void register(Werewolf wolf) {
        if (wolf.getColony() == this) {
            return;
        }

        if (wolf.getColony() != null) {
            throw new IllegalArgumentException("The werewolf already belongs to another colony");
        }

        werewolves.add(wolf);
        wolf.setColony(this);
        howls.subscribe(wolf);
    }

    /**
     * Removes a werewolf from this colony's howl channel.
     *
     * @param wolf the werewolf to unregister
     */
    public void unregister(Werewolf wolf) {
        if (wolf.getColony() != this) {
            return;
        }

        wolf.leavePack();
        howls.unsubscribe(wolf);
        werewolves.remove(wolf);
        wolf.setColony(null);
    }

    public List<Pack> getPacks() {
        return List.copyOf(packEnclosures.keySet());
    }

    /**
     * Returns the registered werewolves without a pack.
     *
     * @return the lone werewolves
     */
    public List<Werewolf> getLoneWerewolves() {
        List<Werewolf> loneWerewolves = new ArrayList<>();

        for (Werewolf wolf : werewolves) {
            if (wolf.isLone()) {
                loneWerewolves.add(wolf);
            }
        }

        return loneWerewolves;
    }

    /**
     * Ages werewolves and finds which ones turn into humans this turn.
     *
     * @return the werewolves to remove from the village
     */
    public List<Werewolf> updateWerewolves() {
        List<Werewolf> transformed = new ArrayList<>();

        for (Werewolf wolf : werewolves) {
            if (random.nextInt(100) < GameConfig.AGING_CHANCE) {
                wolf.growOld();
            }

            if (random.nextInt(100) < getTransformationChance(wolf)) {
                transformed.add(wolf);
            }
        }

        return transformed;
    }

    private int getTransformationChance(Werewolf wolf) {
        int level = Math.max(0, wolf.getLevel());
        int chance = GameConfig.MAX_TRANSFORMATION_CHANCE - level / GameConfig.LEVELS_PER_TRANSFORMATION_POINT;

        return Math.max(GameConfig.MIN_TRANSFORMATION_CHANCE, chance);
    }

    /**
     * Checks for new packs and releases omegas every two turns.
     *
     * @param enclosures the enclosures in the village
     * @param turn the current game turn
     */
    public void updatePacks(List<Enclosure> enclosures, int turn) {
        if (turn <= 0 || turn % GameConfig.PACK_CHECK_INTERVAL != 0) {
            return;
        }

        createPacksIfPossible(enclosures);
        releaseOmegas();
    }

    /**
     * Forms a pack when a free enclosure has a lone male and female.
     *
     * @param enclosures the enclosures to check
     */
    public void createPacksIfPossible(List<Enclosure> enclosures) {
        for (Enclosure enclosure : enclosures) {
            if (enclosure.getPack() != null) {
                continue;
            }

            Werewolf male = findLoneWerewolf(enclosure, Sex.MALE);
            Werewolf female = findLoneWerewolf(enclosure, Sex.FEMALE);

            if (male != null && female != null) {
                Pack pack = new Pack();
                pack.add(male);
                pack.add(female);
                pack.createHierarchy();

                enclosure.setPack(pack);
                packEnclosures.put(pack, enclosure);
            }
        }
    }

    private Werewolf findLoneWerewolf(Enclosure enclosure, Sex sex) {
        for (Character occupant : enclosure.getOccupants()) {
            if (occupant instanceof Werewolf wolf
                    && wolf.getColony() == this
                    && wolf.isLone()
                    && wolf.getSex() == sex) {
                return wolf;
            }
        }

        return null;
    }

    /**
     * Makes omega werewolves leave their packs.
     */
    public void releaseOmegas() {
        for (Pack pack : getPacks()) {
            for (Werewolf wolf : pack.getMembers()) {
                if (wolf.getRank() == Rank.OMEGA) {
                    wolf.leavePack();
                }
            }
        }
    }

    /**
     * Checks if a werewolf can move to another building.
     *
     * @param wolf the werewolf to move
     * @throws AccessDeniedException if the werewolf is in a pack
     */
    public void checkTransfer(Werewolf wolf) throws AccessDeniedException {
        if (!wolf.isLone()) {
            throw new AccessDeniedException("Only lone werewolves can move between buildings");
        }
    }

    /**
     * Lists all registered werewolves using their descriptions.
     *
     * @return the werewolf descriptions
     */
    public String displayAllWerewolves() {
        StringBuilder result = new StringBuilder();

        for (Werewolf wolf : werewolves) {
            result.append(wolf).append(System.lineSeparator());
        }

        return result.toString();
    }

    public EventSource<Howl> getHowls() {
        return howls;
    }

    boolean oldWerewolfCanHear() {
        return random.nextInt(100) >= GameConfig.OLD_DEAFNESS_CHANCE;
    }

    void removeEmptyPack(Pack pack) {
        Enclosure enclosure = packEnclosures.remove(pack);

        if (enclosure != null && enclosure.getPack() == pack) {
            enclosure.setPack(null);
        }
    }
}