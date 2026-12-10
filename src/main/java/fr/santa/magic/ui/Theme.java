package fr.santa.magic.ui;

import fr.santa.magic.building.Building;
import fr.santa.magic.building.Dormitory;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Sex;
import fr.santa.magic.character.werewolf.Werewolf;
import fr.santa.magic.food.FoodKind;

import java.awt.Color;
import java.awt.Font;

/**
 * Colors, fonts and French names shared by every part of the graphical interface.
 */
public final class Theme {

    /** Background color of the window. */
    public static final Color SNOW = new Color(0xF3F6F9);
    /** Color of borders and separators. */
    public static final Color FROST = new Color(0xD5DEE7);
    /** Background color of cards and tiles. */
    public static final Color PAPER = Color.WHITE;
    /** Main text color. */
    public static final Color INK = new Color(0x1E2A3E);
    /** Secondary text color. */
    public static final Color MUTED = new Color(0x5B6B80);
    /** Green accent color. */
    public static final Color PINE = new Color(0x2E5E4E);
    /** Red accent color. */
    public static final Color HOLLY = new Color(0xA8322D);
    /** Gold accent color, used for pranksters. */
    public static final Color GOLD = new Color(0xC99A1E);
    /** Brown accent color. */
    public static final Color BARK = new Color(0x8A6A4A);

    /** Font of the window title. */
    public static final Font TITLE = new Font("Georgia", Font.BOLD, 22);
    /** Font of the section headings. */
    public static final Font HEADING = new Font("Georgia", Font.BOLD, 16);
    /** Font of the body text. */
    public static final Font BODY = new Font("Segoe UI", Font.PLAIN, 13);
    /** Bold font of the body text. */
    public static final Font BODY_BOLD = new Font("Segoe UI", Font.BOLD, 13);
    /** Font of the small labels. */
    public static final Font SMALL = new Font("Segoe UI", Font.PLAIN, 11);

    /** Prevents instantiation of this utility class. */
    private Theme() {
    }

    /**
     * Returns the French name of a building, as the player sees it.
     *
     * @param b the building
     * @return its display name
     */
    public static String nameOf(Building b) {
        String name = switch (b.getClass().getSimpleName()) {
            case "SantaHouse" -> "Maison du Père Noël";
            case "ClockTower" -> "Tour de l'horloge";
            case "Dormitory" -> "Dortoir";
            case "Enclosure" -> "Enclos";
            case "Confectionery" -> "Confiserie";
            case "Workshop" -> "Atelier";
            case "PostOffice" -> "Bureau de poste";
            case "MagicSchool" -> "École de magie";
            case "ToyShop" -> "Boutique de jouets";
            case "Playground" -> "Aire de jeux";
            case "Storehouse" -> "Réserve";
            default -> b.getClass().getSimpleName();
        };
        if (b instanceof Dormitory d) {
            name += d.getAllowedSex() == Sex.MALE ? " des garçons" : " des filles";
        }
        return name;
    }

    /**
     * Returns the French name of a character's species.
     *
     * @param c the character
     * @return its species name
     */
    public static String speciesOf(Character c) {
        return switch (c.getClass().getSimpleName()) {
            case "Elf" -> "Elfe postier";
            case "Sprite" -> "Lutin";
            case "Fairy" -> "Fée de Noël";
            case "Visitor" -> "Enfant";
            case "Reindeer" -> "Renne";
            case "Snowman" -> "Bonhomme de neige";
            case "Spirit" -> "Esprit";
            case "Werewolf" -> "Loup-garou";
            default -> c.getClass().getSimpleName();
        };
    }

    /**
     * Returns the name shown to the player: "Lutin 4" instead of the internal "SPRITE-4".
     *
     * @param c the character
     * @return its display name
     */
    public static String displayName(Character c) {
        String name = c.getName();
        int dash = name.lastIndexOf('-');
        if (dash > 0 && name.substring(0, dash).equals(name.substring(0, dash).toUpperCase())) {
            return shortSpeciesOf(c) + " " + name.substring(dash + 1);
        }
        return name;
    }

    /**
     * Returns a short French species name, used in the displayed names.
     *
     * @param c the character
     * @return the short species name
     */
    private static String shortSpeciesOf(Character c) {
        return switch (c.getClass().getSimpleName()) {
            case "Elf" -> "Elfe";
            case "Fairy" -> "Fée";
            case "Snowman" -> "Bonhomme";
            default -> speciesOf(c);
        };
    }

    /**
     * Returns the two letters drawn inside a character's disc on the map.
     *
     * @param c the character
     * @return its abbreviation
     */
    public static String abbreviationOf(Character c) {
        return switch (c.getClass().getSimpleName()) {
            case "Elf" -> "El";
            case "Sprite" -> "Lu";
            case "Fairy" -> "Fé";
            case "Visitor" -> "En";
            case "Reindeer" -> "Re";
            case "Snowman" -> "Bo";
            case "Spirit" -> "Es";
            case "Werewolf" -> "Lg";
            default -> c.getClass().getSimpleName().substring(0, 2);
        };
    }

    /**
     * Returns the color used for a character on the map: blue-ink for humanoids,
     * bark for creatures, holly for werewolves.
     *
     * @param c the character
     * @return its color
     */
    public static Color colorOf(Character c) {
        if (c instanceof Werewolf) {
            return HOLLY;
        }
        if (c instanceof Creature) {
            return BARK;
        }
        return INK;
    }

    /**
     * Returns the French name of a kind of food.
     *
     * @param kind the kind of food
     * @return its display name
     */
    public static String foodName(FoodKind kind) {
        return switch (kind) {
            case BISCUIT -> "Biscuits";
            case HOT_CHOCOLATE -> "Chocolat chaud";
            case MARSHMALLOW -> "Guimauves";
            case OATMEAL -> "Porridge";
            case BARLEY_SUGAR -> "Sucre d'orge";
            case CANDY -> "Bonbons";
        };
    }
}
