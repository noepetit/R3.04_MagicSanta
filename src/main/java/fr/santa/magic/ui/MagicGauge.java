package fr.santa.magic.ui;

import javax.swing.JComponent;
import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * Draws the village's total magic between the losing and the winning thresholds.
 */
public class MagicGauge extends JComponent {

    private int magic;
    private int start;
    private int lose;
    private int win;

    /**
     * Creates an empty gauge.
     */
    public MagicGauge() {
        setPreferredSize(new Dimension(560, 64));
        setToolTipText("Magie de Noël totale du village");
    }

    /**
     * Updates the values shown by the gauge.
     *
     * @param magic the current total magic
     * @param start the magic at the start of the game
     * @param lose  the magic under which the game is lost
     * @param win   the magic above which the game is won
     */
    public void update(int magic, int start, int lose, int win) {
        this.magic = magic;
        this.start = start;
        this.lose = lose;
        this.win = win;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int max = Math.max(1, win + win / 8);
        int numberWidth = 92;
        int x0 = numberWidth;
        int w = getWidth() - x0 - 8;
        int barY = 22;
        int barH = 14;

        g.setFont(Theme.TITLE.deriveFont(30f));
        g.setColor(magic <= lose ? Theme.HOLLY : Theme.INK);
        g.drawString(String.valueOf(magic), 0, barY + barH);
        g.setFont(Theme.SMALL);
        g.setColor(Theme.MUTED);
        g.drawString("magie", 2, barY + barH + 16);

        g.setColor(Theme.FROST);
        g.fillRoundRect(x0, barY, w, barH, barH, barH);

        int fill = (int) ((long) w * Math.min(magic, max) / max);
        g.setColor(magic <= lose ? Theme.HOLLY : Theme.GOLD);
        g.fillRoundRect(x0, barY, Math.max(fill, barH), barH, barH, barH);

        drawMark(g, x0 + (int) ((long) w * lose / max), barY, barH, "Défaite " + lose, Theme.HOLLY);
        drawMark(g, x0 + (int) ((long) w * start / max), barY, barH, "Départ " + start, Theme.MUTED);
        drawMark(g, x0 + (int) ((long) w * win / max), barY, barH, "Tournée " + win, Theme.PINE);
        g.dispose();
    }

    /**
     * Draws a vertical mark with its label on the gauge.
     *
     * @param g the graphics to draw on
     * @param x the horizontal position of the mark
     * @param barY the top of the bar
     * @param barH the height of the bar
     * @param label the text under the mark
     * @param color the color of the mark
     */
    private void drawMark(Graphics2D g, int x, int barY, int barH, String label, java.awt.Color color) {
        g.setColor(color);
        g.setStroke(new BasicStroke(2f));
        g.drawLine(x, barY - 4, x, barY + barH + 4);
        g.setFont(Theme.SMALL);
        FontMetrics fm = g.getFontMetrics();
        int textX = Math.min(x - fm.stringWidth(label) / 2, getWidth() - fm.stringWidth(label) - 2);
        g.drawString(label, textX, barY - 8);
    }
}
