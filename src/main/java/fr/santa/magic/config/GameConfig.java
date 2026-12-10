package fr.santa.magic.config;

/**
 * Holds every constant of the game.
 */
public final class GameConfig {

    /** Prevents instantiation of this utility class. */
    private GameConfig() {
    }

    /** Lowest value of a character's stat (hunger, fatigue, magic). */
    public static final int MIN_STAT = 0;
    /** Highest value of a character's stat (hunger, fatigue, magic). */
    public static final int MAX_STAT = 100;

    /** Food bar of a new character. */
    public static final int START_HUNGER = 80;
    /** Fatigue of a new character. */
    public static final int START_FATIGUE = 20;
    /** Christmas magic of a new character. */
    public static final int START_MAGIC = 20;
    /** Number of random characters placed in the starting village. */
    public static final int START_CHARACTERS = 16;
    /** Christmas magic of a newborn werewolf. */
    public static final int NEWBORN_MAGIC = 5;

    /** Fatigue above which a character goes to rest. */
    public static final int REST_THRESHOLD = 90;
    /** Fatigue under which a resting character wakes up. */
    public static final int WAKE_THRESHOLD = 20;

    /** Number of hours that pass in one turn. */
    public static final int HOURS_PER_TURN = 6;
    /** Number of hours in one day. */
    public static final int HOURS_PER_DAY = 24;
    /** Number of hours at the start of the year during which werewolves can mate. */
    public static final int MATING_HOURS = 6;

    /** Age from which a werewolf is adult. */
    public static final int ADULT_AGE = 18;
    /** Age from which a character is old and may die of old age. */
    public static final int OLD_AGE = 65;
    /** Extra chance, in percent, to die of old age for each year past {@code OLD_AGE}. */
    public static final int OLD_AGE_DEATH_STEP = 2;
    /** Highest age of a character created at random. */
    public static final int MAX_START_AGE = 75;

    /** Level points of a young werewolf. */
    public static final int YOUNG_LEVEL_POINTS = 10;
    /** Level points of an adult werewolf. */
    public static final int ADULT_LEVEL_POINTS = 20;
    /** Level points of an old werewolf. */
    public static final int OLD_LEVEL_POINTS = 5;
    /** Level points given by each point of domination factor. */
    public static final int DOMINATION_LEVEL_WEIGHT = 2;
    /** Level points given by each rank above {@code OMEGA}. */
    public static final int RANK_LEVEL_WEIGHT = 2;

    /** Domination factor of a new werewolf. */
    public static final int START_DOMINATION_FACTOR = 0;
    /** Domination factor under which a werewolf may lose a rank. */
    public static final int RANK_LOSS_THRESHOLD = -3;
    /** Lowest strength of a werewolf. */
    public static final int MIN_STRENGTH = 1;
    /** Highest strength of a werewolf. */
    public static final int MAX_STRENGTH = 100;
    /** Lowest impetuosity of a werewolf. */
    public static final double MIN_IMPETUOSITY = 0.0;
    /** Highest impetuosity of a werewolf. */
    public static final double MAX_IMPETUOSITY = 1.0;
    /** Smallest size of a litter. */
    public static final int MIN_LITTER = 1;
    /** Largest size of a litter. */
    public static final int MAX_LITTER = 7;
    /** Number of turns between two pack updates. */
    public static final int PACK_CHECK_INTERVAL = 2;

    /** Number of consecutive turns indoors after which a snowman melts. */
    public static final int SNOWMAN_MAX_TURNS_INDOORS = 3;

    /** Nutritional value of oatmeal. */
    public static final int OATMEAL_NUTRITION = 85;
    /** Nutritional value of hot chocolate. */
    public static final int HOT_CHOCOLATE_NUTRITION = 35;
    /** Nutritional value of a biscuit. */
    public static final int BISCUIT_NUTRITION = 25;
    /** Nutritional value of a marshmallow. */
    public static final int MARSHMALLOW_NUTRITION = 5;
    /** Nutritional value of a barley sugar. */
    public static final int BARLEY_SUGAR_NUTRITION = 3;
    /** Nutritional value of a candy. */
    public static final int CANDY_NUTRITION = 3;
    /** Default maximum quantity of each kind of food in a storehouse. */
    public static final int STOREHOUSE_MAX_PER_FOOD = 20;

    /** Number of actions Santa has each turn. */
    public static final int SANTA_ACTIONS = 3;
    /** Duration of Santa's turn, in seconds. */
    public static final int SANTA_TURN_SECONDS = 60;

    /** Hour at which the night starts. */
    public static final int NIGHT_START_HOUR = 18;
    /** Hour at which the night ends. */
    public static final int NIGHT_END_HOUR = 6;

    /** Magic gained by working. */
    public static final int WORK_MAGIC_GAIN = 3;
    /** Magic gained by a fantastic activity. */
    public static final int FANTASTIC_MAGIC_GAIN = 3;
    /** Magic gained by having fun. */
    public static final int FUN_MAGIC_GAIN = 2;
    /** Magic gained by a werewolf's fantastic activity. */
    public static final int WEREWOLF_MAGIC_GAIN = 1;

    /** Fatigue added by working. */
    public static final int WORK_FATIGUE_COST = 8;
    /** Fatigue added by a fantastic activity. */
    public static final int FANTASTIC_FATIGUE_COST = 5;
    /** Fatigue added by having fun. */
    public static final int FUN_FATIGUE_COST = 4;
    /** Fatigue removed by each turn of rest in a rest building. */
    public static final int REST_RECOVERY = 10;

    /** Chance, out of 100, that a sprite becomes a prankster each turn. */
    public static final int PRANKSTER_CHANCE = 10;
    /** Number of turns a sprite stays a prankster. */
    public static final int PRANK_DURATION_TURNS = 3;
    /** Magic gained or lost by a witness of a prank. */
    public static final int PRANK_MAGIC_EFFECT = 2;

    /** Chance, out of 100, that a resting humanoid is devoured. */
    public static final int DEVOUR_CHANCE_RESTING = 30;
    /** Chance, out of 100, that a humanoid who made a sound is devoured. */
    public static final int DEVOUR_CHANCE_NOISY = 10;
    /** Chance, out of 100, that any other humanoid is devoured. */
    public static final int DEVOUR_CHANCE_OTHER = 2;
    /** Extra devour chance when a werewolf is in the building. */
    public static final int WEREWOLF_DEVOUR_BONUS = 10;
    /** Magic lost by each humanoid who witnesses a death. */
    public static final int WITNESS_MAGIC_LOSS = 15;
    /** Lowest level of a lone werewolf to enter any building at night. */
    public static final int NIGHT_PASS_MIN_LEVEL = 60;

    /** Chance, out of 100, that a building gets dirtier each turn. */
    public static final int DIRT_CHANCE = 10;
    /** Chance, out of 100, that the playground gets dirtier each turn. */
    public static final int PLAYGROUND_DIRT_CHANCE = 30;

    /** Highest chance, out of 100, that a werewolf turns into a human each turn. */
    public static final int MAX_TRANSFORMATION_CHANCE = 5;
    /** Lowest chance, out of 100, that a werewolf turns into a human each turn. */
    public static final int MIN_TRANSFORMATION_CHANCE = 1;
    /** Number of levels that lower the transformation chance by one point. */
    public static final int LEVELS_PER_TRANSFORMATION_POINT = 5;
    /** Chance, out of 100, that an old werewolf does not hear a howl. */
    public static final int OLD_DEAFNESS_CHANCE = 50;

    /** Percentage of the starting magic to reach to win. */
    public static final int WIN_PERCENT = 120;
    /** Percentage of the starting magic under which the game is lost. */
    public static final int LOSE_PERCENT = 40;
    /** Turn at which Christmas arrives and the game ends. */
    public static final int CHRISTMAS_TURN = 48;

    /** Chance, out of 100, of each random event of a turn. */
    public static final int RANDOM_EVENT_CHANCE = 20;
    /** Largest random change of hunger or fatigue. */
    public static final int STATE_CHANGE_AMPLITUDE = 10;
    /** Quantity of food added when a storehouse is restocked. */
    public static final int RESTOCK_QUANTITY = 5;
}
