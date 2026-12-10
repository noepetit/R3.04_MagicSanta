package fr.santa.magic.config;

public final class GameConfig {

    private GameConfig() {
    }

    public static final int MIN_STAT = 0;
    public static final int MAX_STAT = 100;

    public static final int START_HUNGER = 80;
    public static final int START_FATIGUE = 20;
    public static final int START_MAGIC = 20;
    public static final int START_CHARACTERS = 16;
    public static final int NEWBORN_MAGIC = 5;

    public static final int REST_THRESHOLD = 90;
    public static final int WAKE_THRESHOLD = 20;

    public static final int HOURS_PER_TURN = 6;
    public static final int HOURS_PER_DAY = 24;
    public static final int MATING_HOURS = 6;

    public static final int ADULT_AGE = 18;
    public static final int OLD_AGE = 65;
    public static final int OLD_AGE_DEATH_STEP = 2;
    public static final int MAX_START_AGE = 75;

    public static final int YOUNG_LEVEL_POINTS = 10;
    public static final int ADULT_LEVEL_POINTS = 20;
    public static final int OLD_LEVEL_POINTS = 5;
    public static final int DOMINATION_LEVEL_WEIGHT = 2;
    public static final int RANK_LEVEL_WEIGHT = 2;

    public static final int START_DOMINATION_FACTOR = 0;
    public static final int RANK_LOSS_THRESHOLD = -3;
    public static final int MIN_STRENGTH = 1;
    public static final int MAX_STRENGTH = 100;
    public static final double MIN_IMPETUOSITY = 0.0;
    public static final double MAX_IMPETUOSITY = 1.0;
    public static final int MIN_LITTER = 1;
    public static final int MAX_LITTER = 7;
    public static final int PACK_CHECK_INTERVAL = 2;

    public static final int SNOWMAN_MAX_TURNS_INDOORS = 3;

    public static final int OATMEAL_NUTRITION = 85;
    public static final int HOT_CHOCOLATE_NUTRITION = 35;
    public static final int BISCUIT_NUTRITION = 25;
    public static final int MARSHMALLOW_NUTRITION = 5;
    public static final int BARLEY_SUGAR_NUTRITION = 3;
    public static final int CANDY_NUTRITION = 3;
    public static final int STOREHOUSE_MAX_PER_FOOD = 20;

    public static final int SANTA_ACTIONS = 3;
    public static final int SANTA_TURN_SECONDS = 60;

    public static final int NIGHT_START_HOUR = 18;
    public static final int NIGHT_END_HOUR = 6;

    public static final int WORK_MAGIC_GAIN = 3;
    public static final int FANTASTIC_MAGIC_GAIN = 3;
    public static final int FUN_MAGIC_GAIN = 2;
    public static final int WEREWOLF_MAGIC_GAIN = 1;

    public static final int WORK_FATIGUE_COST = 8;
    public static final int FANTASTIC_FATIGUE_COST = 5;
    public static final int FUN_FATIGUE_COST = 4;
    public static final int REST_RECOVERY = 10;

    public static final int PRANKSTER_CHANCE = 10;
    public static final int PRANK_DURATION_TURNS = 3;
    public static final int PRANK_MAGIC_EFFECT = 2;

    public static final int DEVOUR_CHANCE_RESTING = 30;
    public static final int DEVOUR_CHANCE_NOISY = 10;
    public static final int DEVOUR_CHANCE_OTHER = 2;
    public static final int WEREWOLF_DEVOUR_BONUS = 10;
    public static final int WITNESS_MAGIC_LOSS = 15;
    public static final int NIGHT_PASS_MIN_LEVEL = 60;

    public static final int DIRT_CHANCE = 10;
    public static final int PLAYGROUND_DIRT_CHANCE = 30;

    public static final int MAX_TRANSFORMATION_CHANCE = 5;
    public static final int MIN_TRANSFORMATION_CHANCE = 1;
    public static final int LEVELS_PER_TRANSFORMATION_POINT = 5;
    public static final int OLD_DEAFNESS_CHANCE = 50;

    public static final int WIN_PERCENT = 120;
    public static final int LOSE_PERCENT = 40;
    public static final int CHRISTMAS_TURN = 48;

    public static final int RANDOM_EVENT_CHANCE = 20;
    public static final int STATE_CHANGE_AMPLITUDE = 10;
    public static final int RESTOCK_QUANTITY = 5;
}
