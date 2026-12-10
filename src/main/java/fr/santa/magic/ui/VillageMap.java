package fr.santa.magic.ui;

import fr.santa.magic.building.Building;
import fr.santa.magic.building.ClockTower;
import fr.santa.magic.building.Maintainable;
import fr.santa.magic.building.Storehouse;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.food.FoodKind;
import fr.santa.magic.village.Village;

import javax.swing.JComponent;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Draws every building of the village as a tile, with its occupants, and reports clicks.
 * A tile is wider when the building has a larger area.
 */
public class VillageMap extends JComponent {

    private static final int GAP = 12;
    private static final int TILE_HEIGHT = 112;
    private static final int PIP = 24;

    private final Village village;
    private final List<Building> order = new ArrayList<>();
    private final List<Rectangle> tiles = new ArrayList<>();
    private Building selected;
    private boolean choosingTarget;
    private Consumer<Building> onClick = b -> { };

    /**
     * Creates a map of the village that reacts to clicks on buildings.
     *
     * @param village the village to draw
     */
    public VillageMap(Village village) {
        this.village = village;
        setBackground(Theme.SNOW);
        setOpaque(true);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Building b = buildingAt(e.getX(), e.getY());
                if (b != null) {
                    onClick.accept(b);
                }
            }
        });
        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                setCursor(buildingAt(e.getX(), e.getY()) != null
                        ? Cursor.getPredefinedCursor(Cursor.HAND_CURSOR) : Cursor.getDefaultCursor());
            }
        });
    }

    /**
     * Sets the action run when a building is clicked.
     *
     * @param onClick the action, which receives the clicked building
     */
    public void setOnClick(Consumer<Building> onClick) {
        this.onClick = onClick;
    }

    /**
     * Highlights a building and redraws the map.
     *
     * @param selected the selected building, or null
     */
    public void setSelected(Building selected) {
        this.selected = selected;
        repaint();
    }

    /**
     * Turns on or off the mode where the player picks the building a character moves to.
     *
     * @param choosingTarget true while the player picks a destination
     */
    public void setChoosingTarget(boolean choosingTarget) {
        this.choosingTarget = choosingTarget;
        repaint();
    }

    /**
     * Finds the building drawn at a point.
     *
     * @param x the horizontal position
     * @param y the vertical position
     * @return the building, or null if there is none
     */
    private Building buildingAt(int x, int y) {
        for (int i = 0; i < tiles.size(); i++) {
            if (tiles.get(i).contains(x, y)) {
                return order.get(i);
            }
        }
        return null;
    }

    /**
     * Returns the width of a building's tile, larger for larger buildings.
     *
     * @param b the building
     * @return the width, in pixels
     */
    private int tileWidth(Building b) {
        return 150 + b.getArea() * 2;
    }

    /**
     * Places the tiles in rows that fit the given width.
     *
     * @param width the available width
     * @return the total height needed
     */
    private int layoutTiles(int width) {
        order.clear();
        tiles.clear();
        int x = GAP;
        int y = GAP;
        for (Building b : village.getBuildings()) {
            int w = tileWidth(b);
            if (x + w > width - GAP && x > GAP) {
                x = GAP;
                y += TILE_HEIGHT + GAP;
            }
            order.add(b);
            tiles.add(new Rectangle(x, y, w, TILE_HEIGHT));
            x += w + GAP;
        }
        return y + TILE_HEIGHT + GAP;
    }

    @Override
    public Dimension getPreferredSize() {
        int width = getParent() != null ? getParent().getWidth() : 900;
        return new Dimension(Math.max(width, 400), layoutTiles(Math.max(width, 400)));
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setColor(getBackground());
        g.fillRect(0, 0, getWidth(), getHeight());

        layoutTiles(getWidth());
        for (int i = 0; i < order.size(); i++) {
            paintTile(g, order.get(i), tiles.get(i));
        }
        g.dispose();
    }

    /**
     * Draws the tile of a building.
     *
     * @param g the graphics to draw on
     * @param b the building
     * @param r the area of the tile
     */
    private void paintTile(Graphics2D g, Building b, Rectangle r) {
        g.setColor(Theme.PAPER);
        g.fillRoundRect(r.x, r.y, r.width, r.height, 10, 10);

        if (b == selected) {
            g.setColor(Theme.INK);
            g.setStroke(new BasicStroke(2.5f));
        } else if (choosingTarget) {
            g.setColor(Theme.PINE);
            g.setStroke(new BasicStroke(2f));
        } else if (!b.isClosed()) {
            g.setColor(Theme.MUTED);
            g.setStroke(new BasicStroke(1.2f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND, 1f, new float[]{5f, 4f}, 0f));
        } else {
            g.setColor(Theme.FROST);
            g.setStroke(new BasicStroke(1.2f));
        }
        g.drawRoundRect(r.x, r.y, r.width, r.height, 10, 10);

        int pad = 12;
        g.setFont(Theme.HEADING.deriveFont(14f));
        g.setColor(Theme.INK);
        g.drawString(Theme.nameOf(b), r.x + pad, r.y + 22);

        g.setFont(Theme.SMALL);
        g.setColor(Theme.MUTED);
        boolean house = b.getClass().getSimpleName().equals("SantaHouse");
        if (b.getCapacity() > 0 && !(b instanceof Storehouse) && !(b instanceof ClockTower) && !house) {
            String count = b.getOccupantCount() + "/" + b.getCapacity();
            FontMetrics fm = g.getFontMetrics();
            g.drawString(count, r.x + r.width - pad - fm.stringWidth(count), r.y + 22);
        }

        if (b instanceof Storehouse store) {
            paintStock(g, store, r, pad);
        } else if (b instanceof ClockTower tower) {
            g.setFont(Theme.BODY);
            g.setColor(Theme.MUTED);
            g.drawString("Magie du village", r.x + pad, r.y + 46);
            g.setFont(Theme.TITLE);
            g.setColor(Theme.GOLD);
            g.drawString(String.valueOf(tower.getTotalMagic()), r.x + pad, r.y + 78);
        } else if (b.getCapacity() == 0 || house) {
            g.setFont(Theme.BODY);
            g.setColor(Theme.MUTED);
            g.drawString("Chez le Père Noël", r.x + pad, r.y + 46);
        } else {
            paintOccupants(g, b, r, pad);
        }

        if (b instanceof Maintainable) {
            String label;
            Color color;
            switch (b.getCleanliness()) {
                case GOOD -> { label = "Propre"; color = Theme.PINE; }
                case CORRECT -> { label = "Un peu sale"; color = Theme.MUTED; }
                default -> { label = "Sale : à entretenir"; color = Theme.HOLLY; }
            }
            g.setFont(Theme.SMALL);
            g.setColor(color);
            g.drawString(label, r.x + pad, r.y + r.height - 10);
        }
        if (!b.isClosed()) {
            g.setFont(Theme.SMALL);
            g.setColor(Theme.MUTED);
            FontMetrics fm = g.getFontMetrics();
            g.drawString("ouvert", r.x + r.width - pad - fm.stringWidth("ouvert"), r.y + r.height - 10);
        }
    }

    /**
     * Draws the occupants of a building inside its tile.
     *
     * @param g the graphics to draw on
     * @param b the building
     * @param r the area of the tile
     * @param pad the inner margin
     */
    private void paintOccupants(Graphics2D g, Building b, Rectangle r, int pad) {
        List<Character> occupants = b.getOccupants();
        if (occupants.isEmpty()) {
            g.setFont(Theme.SMALL);
            g.setColor(Theme.MUTED);
            g.drawString("Personne", r.x + pad, r.y + 46);
            return;
        }
        int x = r.x + pad;
        int y = r.y + 36;
        for (Character c : occupants) {
            if (x + PIP > r.x + r.width - pad) {
                x = r.x + pad;
                y += PIP + 6;
            }
            if (y + PIP > r.y + r.height - 22) {
                break;
            }
            paintPip(g, c, x, y);
            x += PIP + 6;
        }
    }

    /**
     * Draws a character as a disc with its initial: filled when active, hollow when resting,
     * with a gold ring when it is a prankster sprite.
     *
     * @param g the graphics to draw on
     * @param c the character
     * @param x the left of the disc
     * @param y the top of the disc
     */
    static void paintPip(Graphics2D g, Character c, int x, int y) {
        Color color = Theme.colorOf(c);
        if (c.isActive()) {
            g.setColor(color);
            g.fillOval(x, y, PIP, PIP);
            g.setColor(Color.WHITE);
        } else {
            g.setColor(Theme.PAPER);
            g.fillOval(x, y, PIP, PIP);
            g.setColor(color);
            g.setStroke(new BasicStroke(1.6f));
            g.drawOval(x, y, PIP, PIP);
        }
        if (c instanceof Sprite s && s.isPrankster()) {
            g.setColor(Theme.GOLD);
            g.setStroke(new BasicStroke(2.5f));
            g.drawOval(x - 3, y - 3, PIP + 6, PIP + 6);
            g.setColor(c.isActive() ? Color.WHITE : color);
        }
        g.setFont(Theme.BODY_BOLD.deriveFont(10f));
        FontMetrics fm = g.getFontMetrics();
        String initial = Theme.abbreviationOf(c);
        g.drawString(initial, x + (PIP - fm.stringWidth(initial)) / 2, y + (PIP + fm.getAscent() - fm.getDescent()) / 2);
    }

    /**
     * Draws the stock of a storehouse inside its tile.
     *
     * @param g the graphics to draw on
     * @param store the storehouse
     * @param r the area of the tile
     * @param pad the inner margin
     */
    private void paintStock(Graphics2D g, Storehouse store, Rectangle r, int pad) {
        g.setFont(Theme.SMALL);
        FoodKind[] kinds = FoodKind.values();
        int colWidth = (r.width - 2 * pad) / 2;
        for (int i = 0; i < kinds.length; i++) {
            int col = i % 2;
            int row = i / 2;
            int x = r.x + pad + col * colWidth;
            int y = r.y + 42 + row * 20;
            int qty = store.getQuantity(kinds[i]);
            g.setColor(Theme.MUTED);
            g.drawString(Theme.foodName(kinds[i]), x, y);
            int barW = colWidth - 16;
            g.setColor(Theme.FROST);
            g.fillRect(x, y + 4, barW, 5);
            g.setColor(qty == 0 ? Theme.HOLLY : Theme.PINE);
            g.fillRect(x, y + 4, barW * Math.min(qty, store.getMaxPerFood()) / Math.max(1, store.getMaxPerFood()), 5);
        }
    }
}
