package fr.santa.magic.ui;

import fr.santa.magic.Simulation;
import fr.santa.magic.building.Building;
import fr.santa.magic.building.Maintainable;
import fr.santa.magic.building.Storehouse;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.Humanoid;
import fr.santa.magic.character.creature.Snowman;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.character.werewolf.Rank;
import fr.santa.magic.character.werewolf.Werewolf;
import fr.santa.magic.command.MaintenanceCommand;
import fr.santa.magic.command.SantaCommand;
import fr.santa.magic.command.TransferCommand;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.exception.VillageException;
import fr.santa.magic.food.FoodKind;
import fr.santa.magic.village.GameClock;
import fr.santa.magic.village.GameOutcome;
import fr.santa.magic.village.GameStatus;
import fr.santa.magic.village.Santa;
import fr.santa.magic.village.Village;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.Timer;
import javax.swing.WindowConstants;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Main window of the game: the village map, the selected building, the journal and Santa's turn.
 * Santa acts with buttons instead of the console menu; "End turn" plays the next turn of the simulation.
 */
public class VillageWindow extends JFrame {

    private final Village village;
    private final Santa santa;
    private final GameClock clock;
    private final Simulation simulation;
    private final GameOutcome outcome;
    private final Runnable onRestart;
    private final int startMagic;

    private final MagicGauge gauge = new MagicGauge();
    private final VillageMap map;
    private final JLabel clockLabel = new JLabel();
    private final JLabel buildingTitle = new JLabel();
    private final JLabel buildingInfo = new JLabel();
    private final JLabel hint = new JLabel();
    private final OccupantModel occupantModel = new OccupantModel();
    private final JTable occupantTable = new JTable(occupantModel);
    private final StockModel stockModel = new StockModel();
    private final JTable stockTable = new JTable(stockModel);
    private final JScrollPane tableScroll = new JScrollPane();
    private final JButton maintainButton = new FlatButton("Entretenir ce bâtiment", false);
    private final JButton transferButton = new FlatButton("Déplacer le personnage choisi", false);
    private final JButton endTurnButton = new FlatButton("Terminer le tour", true);
    private final ActionDots actionDots = new ActionDots();
    private final JLabel timerLabel = new JLabel();
    private final JTextArea journal = new JTextArea();
    private final Timer countdown;

    private Building selected;
    private Character moving;
    private int secondsLeft;
    private int turnNumber = 1;
    private boolean gameOver;

    /**
     * Creates the game window and starts Santa's first turn.
     *
     * @param village the village played
     * @param santa Santa, who spends actions
     * @param clock the game clock
     * @param simulation the simulation that plays the turns
     * @param onRestart the action run when the player plays again
     */
    public VillageWindow(Village village, Santa santa, GameClock clock, Simulation simulation, Runnable onRestart) {
        super("Village du Père Noël");
        this.village = village;
        this.santa = santa;
        this.clock = clock;
        this.simulation = simulation;
        this.onRestart = onRestart;
        this.startMagic = village.getTotalMagic();
        this.outcome = new GameOutcome(startMagic);
        this.map = new VillageMap(village);
        this.countdown = new Timer(1000, e -> tick());

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1180, 760));
        getContentPane().setBackground(Theme.SNOW);
        setLayout(new BorderLayout());
        add(buildHeader(), BorderLayout.NORTH);
        add(buildMapArea(), BorderLayout.CENTER);
        add(buildDetail(), BorderLayout.EAST);
        add(buildBottom(), BorderLayout.SOUTH);

        map.setOnClick(this::onBuildingClicked);
        maintainButton.addActionListener(e -> maintainSelected());
        transferButton.addActionListener(e -> startMoving());
        endTurnButton.addActionListener(e -> endTurn());
        occupantTable.getSelectionModel().addListSelectionListener(e -> refreshButtons());
        getRootPane().registerKeyboardAction(e -> cancelMoving(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);

        log("Bienvenue au village. Cliquez sur un bâtiment pour voir qui s'y trouve.");
        log("Gagnez en faisant monter la magie jusqu'à " + outcome.getWinThreshold()
                + " ; la partie est perdue si elle descend à " + outcome.getLoseThreshold() + ".");
        startSantaTurn();
        pack();
        setLocationRelativeTo(null);
    }

    // ---------- layout ----------

    /**
     * Builds the header with the title, the clock and the magic gauge.
     *
     * @return the header
     */
    private JComponent buildHeader() {
        JPanel header = new JPanel(new BorderLayout(24, 0));
        header.setBackground(Theme.PAPER);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.FROST),
                BorderFactory.createEmptyBorder(14, 20, 12, 20)));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Village du Père Noël");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.INK);
        clockLabel.setFont(Theme.BODY);
        clockLabel.setForeground(Theme.MUTED);
        left.add(title);
        left.add(Box.createVerticalStrut(4));
        left.add(clockLabel);

        header.add(left, BorderLayout.WEST);
        header.add(gauge, BorderLayout.CENTER);
        return header;
    }

    /**
     * Builds the scrollable map with its legend.
     *
     * @return the map area
     */
    private JComponent buildMapArea() {
        JPanel area = new JPanel(new BorderLayout());
        area.setBackground(Theme.SNOW);
        JScrollPane scroll = new JScrollPane(map);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Theme.SNOW);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        area.add(scroll, BorderLayout.CENTER);
        area.add(new Legend(), BorderLayout.SOUTH);
        return area;
    }

    /**
     * Builds the panel that shows the selected building and Santa's buttons.
     *
     * @return the detail panel
     */
    private JComponent buildDetail() {
        JPanel detail = new JPanel(new BorderLayout(0, 10));
        detail.setBackground(Theme.PAPER);
        detail.setPreferredSize(new Dimension(470, 400));
        detail.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 1, 0, 0, Theme.FROST),
                BorderFactory.createEmptyBorder(16, 18, 16, 18)));

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        buildingTitle.setFont(Theme.HEADING.deriveFont(18f));
        buildingTitle.setForeground(Theme.INK);
        buildingInfo.setFont(Theme.BODY);
        buildingInfo.setForeground(Theme.MUTED);
        top.add(buildingTitle);
        top.add(Box.createVerticalStrut(4));
        top.add(buildingInfo);

        styleTable(occupantTable);
        occupantTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        occupantTable.getColumnModel().getColumn(0).setMaxWidth(34);
        occupantTable.getColumnModel().getColumn(0).setCellRenderer(new PipRenderer());
        for (int col = 3; col <= 5; col++) {
            occupantTable.getColumnModel().getColumn(col).setCellRenderer(new BarRenderer(col));
        }
        int[] widths = {34, 118, 40, 74, 74, 74, 96};
        for (int col = 0; col < widths.length; col++) {
            occupantTable.getColumnModel().getColumn(col).setPreferredWidth(widths[col]);
        }
        occupantTable.getColumnModel().getColumn(2).setMaxWidth(44);
        styleTable(stockTable);
        stockTable.getColumnModel().getColumn(1).setCellRenderer(new StockBarRenderer());

        tableScroll.setBorder(BorderFactory.createLineBorder(Theme.FROST));
        tableScroll.getViewport().setBackground(Theme.PAPER);

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));
        hint.setFont(Theme.SMALL);
        hint.setForeground(Theme.MUTED);
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        row.setOpaque(false);
        row.add(maintainButton);
        row.add(Box.createHorizontalStrut(10));
        row.add(transferButton);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttons.add(row);
        buttons.add(Box.createVerticalStrut(8));
        buttons.add(hint);

        detail.add(top, BorderLayout.NORTH);
        detail.add(tableScroll, BorderLayout.CENTER);
        detail.add(buttons, BorderLayout.SOUTH);
        return detail;
    }

    /**
     * Builds the bottom bar with the journal and the turn controls.
     *
     * @return the bottom bar
     */
    private JComponent buildBottom() {
        JPanel bottom = new JPanel(new BorderLayout(18, 0));
        bottom.setBackground(Theme.PAPER);
        bottom.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.FROST),
                BorderFactory.createEmptyBorder(12, 20, 12, 20)));

        journal.setEditable(false);
        journal.setLineWrap(true);
        journal.setWrapStyleWord(true);
        journal.setFont(Theme.BODY);
        journal.setForeground(Theme.INK);
        journal.setBackground(Theme.SNOW);
        journal.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        JScrollPane journalScroll = new JScrollPane(journal);
        journalScroll.setBorder(BorderFactory.createLineBorder(Theme.FROST));
        journalScroll.setPreferredSize(new Dimension(600, 128));

        JPanel journalBox = new JPanel(new BorderLayout(0, 6));
        journalBox.setOpaque(false);
        JLabel journalTitle = new JLabel("Journal du village");
        journalTitle.setFont(Theme.HEADING.deriveFont(14f));
        journalTitle.setForeground(Theme.INK);
        journalBox.add(journalTitle, BorderLayout.NORTH);
        journalBox.add(journalScroll, BorderLayout.CENTER);

        JPanel turn = new JPanel();
        turn.setOpaque(false);
        turn.setLayout(new BoxLayout(turn, BoxLayout.Y_AXIS));
        turn.setPreferredSize(new Dimension(300, 128));
        JLabel turnTitle = new JLabel("Tour du Père Noël");
        turnTitle.setFont(Theme.HEADING.deriveFont(14f));
        turnTitle.setForeground(Theme.INK);
        timerLabel.setFont(Theme.BODY);
        timerLabel.setForeground(Theme.MUTED);
        for (JComponent c : new JComponent[]{turnTitle, actionDots, timerLabel, endTurnButton}) {
            c.setAlignmentX(Component.LEFT_ALIGNMENT);
        }
        turn.add(turnTitle);
        turn.add(Box.createVerticalStrut(8));
        turn.add(actionDots);
        turn.add(Box.createVerticalStrut(6));
        turn.add(timerLabel);
        turn.add(Box.createVerticalStrut(10));
        turn.add(endTurnButton);

        bottom.add(journalBox, BorderLayout.CENTER);
        bottom.add(turn, BorderLayout.EAST);
        return bottom;
    }

    /**
     * Applies the village style to a table.
     *
     * @param table the table to style
     */
    private static void styleTable(JTable table) {
        table.setFont(Theme.BODY);
        table.setRowHeight(30);
        table.setShowVerticalLines(false);
        table.setGridColor(Theme.FROST);
        table.setSelectionBackground(new Color(0xE3ECF4));
        table.setSelectionForeground(Theme.INK);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setFont(Theme.SMALL);
        table.getTableHeader().setForeground(Theme.MUTED);
        table.getTableHeader().setBackground(Theme.PAPER);
        table.getTableHeader().setReorderingAllowed(false);
    }

    // ---------- Santa's actions ----------

    /**
     * Selects the clicked building, or ends a move toward it.
     *
     * @param b the clicked building
     */
    private void onBuildingClicked(Building b) {
        if (gameOver) {
            return;
        }
        if (moving != null) {
            finishMoving(b);
            return;
        }
        selected = b;
        map.setSelected(b);
        refreshDetail();
    }

    /**
     * Cleans the selected building with a maintenance command.
     */
    private void maintainSelected() {
        if (selected instanceof Maintainable m) {
            if (run(new MaintenanceCommand(m))) {
                log(Theme.nameOf(selected) + " a été entretenu et redevient propre.");
            }
        }
    }

    /**
     * Starts moving the character selected in the table; the player then clicks the destination.
     */
    private void startMoving() {
        int row = occupantTable.getSelectedRow();
        if (row < 0) {
            return;
        }
        moving = occupantModel.get(row);
        map.setChoosingTarget(true);
        hint.setForeground(Theme.PINE);
        refreshButtons();
        hint.setText("Cliquez sur le bâtiment où envoyer " + Theme.displayName(moving) + ". Échap pour annuler.");
    }

    /**
     * Moves the chosen character to the clicked building with a transfer command.
     *
     * @param to the destination
     */
    private void finishMoving(Building to) {
        Character c = moving;
        Building from = village.findBuildingOf(c);
        cancelMoving();
        if (from == null || from == to) {
            return;
        }
        if (run(new TransferCommand(village, c, from, to))) {
            log(Theme.displayName(c) + " va de " + Theme.nameOf(from)
                    + " à " + Theme.nameOf(to) + ".");
            selected = to;
            map.setSelected(to);
            refreshDetail();
        }
    }

    /**
     * Cancels the move in progress.
     */
    private void cancelMoving() {
        moving = null;
        map.setChoosingTarget(false);
        refreshButtons();
    }

    /**
     * Runs a Santa command and reports a refusal in the journal.
     *
     * @param command the command to run
     * @return true if the command was carried out
     */
    private boolean run(SantaCommand command) {
        try {
            santa.execute(command);
            refreshAll();
            return true;
        } catch (VillageException e) {
            log("Refusé : " + readable(e.getMessage()));
            return false;
        }
    }

    /**
     * Replaces the internal names found in an error message by the names the player sees.
     *
     * @param message the error message, or null
     * @return the readable message
     */
    private String readable(String message) {
        String text = message == null ? "action impossible" : message;
        for (Character c : village.getAllCharacters()) {
            text = text.replace(c.getName(), Theme.displayName(c));
        }
        for (Building b : village.getBuildings()) {
            text = text.replace(b.getClass().getSimpleName(), Theme.nameOf(b));
        }
        return text;
    }

    // ---------- turns ----------

    /**
     * Starts Santa's turn and its countdown.
     */
    private void startSantaTurn() {
        secondsLeft = GameConfig.SANTA_TURN_SECONDS;
        countdown.restart();
        refreshAll();
    }

    /**
     * Counts down one second and ends the turn when the time is up.
     */
    private void tick() {
        secondsLeft--;
        refreshTimer();
        if (secondsLeft <= 0) {
            log("Le temps du Père Noël est écoulé.");
            endTurn();
        }
    }

    /**
     * Plays the next turn of the simulation and reports what happened.
     */
    private void endTurn() {
        if (gameOver) {
            return;
        }
        countdown.stop();
        cancelMoving();

        List<Character> before = new ArrayList<>(village.getAllCharacters());
        Set<Character> pranksters = new HashSet<>();
        for (Character c : before) {
            if (c instanceof Sprite s && s.isPrankster()) {
                pranksters.add(c);
            }
        }
        int magicBefore = village.getTotalMagic();

        boolean goOn = simulation.playTurn();
        turnNumber++;
        reportTurn(before, pranksters, magicBefore);

        if (selected != null && !village.getBuildings().contains(selected)) {
            selected = null;
        }
        if (goOn) {
            startSantaTurn();
        } else {
            refreshAll();
            finishGame();
        }
    }

    /**
     * Writes the deaths, births, new pranksters and magic change of the turn in the journal.
     *
     * @param before the characters before the turn
     * @param pranksters the pranksters before the turn
     * @param magicBefore the total magic before the turn
     */
    private void reportTurn(List<Character> before, Set<Character> pranksters, int magicBefore) {
        List<Character> after = village.getAllCharacters();
        int magic = village.getTotalMagic();
        int delta = magic - magicBefore;
        log("");
        log("Tour " + (turnNumber - 1) + " terminé. Magie : " + magicBefore + " → " + magic
                + " (" + (delta >= 0 ? "+" : "") + delta + ").");
        List<Character> oldAge = simulation.getDiedOfOldAge();
        for (Character c : before) {
            if (!after.contains(c)) {
                String fate = oldAge.contains(c) ? "est mort de vieillesse, à " + c.getAge() + " ans" : fateOf(c);
                log("   " + Theme.displayName(c) + " " + fate + ".");
            }
        }
        for (Character c : after) {
            if (!before.contains(c)) {
                log("   Naissance : " + Theme.displayName(c) + ".");
            }
            if (c instanceof Sprite s && s.isPrankster() && !pranksters.contains(c)) {
                log("   " + Theme.displayName(c) + " devient farceur et joue des tours.");
            }
        }
    }

    /**
     * Describes how a character left the village, guessed from its type.
     *
     * @param c the character who left
     * @return the description, in French
     */
    private static String fateOf(Character c) {
        if (c instanceof Werewolf) {
            return "s'est transformé en humain et a quitté le village";
        }
        if (c instanceof Snowman) {
            return "a fondu";
        }
        if (c instanceof Humanoid) {
            return "a été dévoré lors d'une rencontre funèbre";
        }
        return "a disparu";
    }

    /**
     * Ends the game, shows the result and offers to play again.
     */
    private void finishGame() {
        gameOver = true;
        countdown.stop();
        GameStatus status = outcome.evaluate(village.getTotalMagic(), clock.getTurn());
        log("");
        log(outcome.message(status));
        endTurnButton.setEnabled(false);
        refreshButtons();
        Object[] choices = {"Rejouer", "Fermer"};
        int answer = JOptionPane.showOptionDialog(this, outcome.message(status),
                status == GameStatus.WON ? "Victoire" : "Défaite",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, choices, choices[0]);
        if (answer == 0) {
            dispose();
            onRestart.run();
        }
    }

    // ---------- refresh ----------

    /**
     * Refreshes every part of the window.
     */
    private void refreshAll() {
        clockLabel.setText("Année " + clock.getYear() + ", " + clock.getHours() + " h    Tour " + turnNumber
                + " sur " + GameConfig.CHRISTMAS_TURN
                + (clock.isNight() ? "    Nuit" : "") + (clock.isMatingSeason() ? "    Saison des amours" : ""));
        gauge.update(village.getTotalMagic(), startMagic,
                outcome.getLoseThreshold(), outcome.getWinThreshold());
        actionDots.setActions(santa.getActionsLeft());
        refreshTimer();
        map.revalidate();
        map.repaint();
        refreshDetail();
    }

    /**
     * Refreshes the countdown label.
     */
    private void refreshTimer() {
        timerLabel.setText(gameOver ? "Partie terminée" : "Temps restant : " + secondsLeft + " s");
        timerLabel.setForeground(secondsLeft <= 10 && !gameOver ? Theme.HOLLY : Theme.MUTED);
    }

    /**
     * Refreshes the panel of the selected building.
     */
    private void refreshDetail() {
        if (selected == null) {
            buildingTitle.setText("Aucun bâtiment choisi");
            buildingInfo.setText("Cliquez sur un bâtiment du village pour l'examiner.");
            occupantModel.show(List.of());
            tableScroll.setViewportView(occupantTable);
        } else if (selected instanceof Storehouse store) {
            buildingTitle.setText(Theme.nameOf(selected));
            buildingInfo.setText("Stock de nourriture, " + store.getMaxPerFood() + " au maximum par sorte");
            stockModel.show(store);
            tableScroll.setViewportView(stockTable);
        } else {
            buildingTitle.setText(Theme.nameOf(selected));
            String clean = selected instanceof Maintainable ? ", " + cleanlinessText(selected) : "";
            buildingInfo.setText(selected.getOccupantCount() + " sur " + selected.getCapacity() + " places, "
                    + (selected.isClosed() ? "fermé" : "ouvert") + clean);
            occupantModel.show(selected.getOccupants());
            tableScroll.setViewportView(occupantTable);
        }
        refreshButtons();
    }

    /**
     * Returns the cleanliness of a building in French.
     *
     * @param b the building
     * @return the cleanliness text
     */
    private static String cleanlinessText(Building b) {
        return switch (b.getCleanliness()) {
            case GOOD -> "propre";
            case CORRECT -> "un peu sale";
            case BAD -> "sale";
        };
    }

    /**
     * Enables Santa's buttons and updates the hint.
     */
    private void refreshButtons() {
        boolean canAct = !gameOver && santa.getActionsLeft() > 0;
        maintainButton.setEnabled(canAct && selected instanceof Maintainable m0 && m0.needsMaintenance());
        transferButton.setEnabled(canAct && occupantTable.getSelectedRow() >= 0 && moving == null
                && tableScroll.getViewport().getView() == occupantTable);
        if (moving != null) {
            return;
        }
        hint.setForeground(Theme.MUTED);
        if (gameOver) {
            hint.setText("La partie est terminée.");
        } else if (santa.getActionsLeft() == 0) {
            hint.setText("Plus d'action ce tour : terminez le tour.");
        } else if (selected instanceof Maintainable m && m.needsMaintenance() && selected.getOccupantCount() > 0) {
            hint.setText("Ce bâtiment est sale, mais il faut le vider avant de l'entretenir.");
        } else if (selected instanceof Maintainable && !((Maintainable) selected).needsMaintenance()) {
            hint.setText("Pas besoin d'entretien : on ne nettoie un bâtiment que lorsqu'il est sale.");
        } else {
            hint.setText("Chaque entretien ou déplacement coûte une action.");
        }
    }

    /**
     * Adds a line to the journal.
     *
     * @param line the line to add
     */
    private void log(String line) {
        if (!journal.getText().isEmpty()) {
            journal.append("\n");
        }
        journal.append(line);
        journal.setCaretPosition(journal.getDocument().getLength());
    }

    // ---------- small components ----------

    /**
     * Shows Santa's remaining actions as filled or empty bells-like discs.
     */
    private static final class ActionDots extends JComponent {
        private int actions;

        /**
         * Creates the action indicator.
         */
        ActionDots() {
            setPreferredSize(new Dimension(260, 22));
            setMaximumSize(new Dimension(260, 22));
        }

        /**
         * Sets the number of actions left and redraws.
         *
         * @param actions the actions left
         */
        void setActions(int actions) {
            this.actions = actions;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            for (int i = 0; i < GameConfig.SANTA_ACTIONS; i++) {
                int x = i * 22;
                if (i < actions) {
                    g.setColor(Theme.PINE);
                    g.fillOval(x, 3, 16, 16);
                } else {
                    g.setColor(Theme.FROST);
                    g.setStroke(new BasicStroke(1.6f));
                    g.drawOval(x, 3, 16, 16);
                }
            }
            g.setFont(Theme.BODY);
            g.setColor(Theme.INK);
            g.drawString(actions + (actions > 1 ? " actions restantes" : " action restante"),
                    GameConfig.SANTA_ACTIONS * 22 + 8, 16);
            g.dispose();
        }
    }

    /**
     * Explains the symbols used on the map.
     */
    private static final class Legend extends JComponent {
        /**
         * Creates the legend.
         */
        Legend() {
            setPreferredSize(new Dimension(600, 40));
        }

        @Override
        protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g.setFont(Theme.SMALL);
            int x = 16;
            int y = 12;
            x = item(g, x, y, Theme.INK, true, false, "Humanoïde");
            x = item(g, x, y, Theme.BARK, true, false, "Créature");
            x = item(g, x, y, Theme.HOLLY, true, false, "Loup-garou");
            x = item(g, x, y, Theme.INK, false, false, "Au repos");
            x = item(g, x, y, Theme.INK, true, true, "Lutin farceur");
            g.setColor(Theme.MUTED);
            g.setStroke(new BasicStroke(1.2f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND, 1f, new float[]{5f, 4f}, 0f));
            g.drawRoundRect(x, y + 1, 26, 14, 6, 6);
            g.drawString("Bâtiment ouvert", x + 34, y + 13);
            g.dispose();
        }

        /**
         * Draws one symbol of the legend with its label.
         *
         * @param g the graphics to draw on
         * @param x the left of the symbol
         * @param y the top of the symbol
         * @param color the color of the symbol
         * @param filled true for a filled disc, false for a hollow one
         * @param ring true to add the prankster's gold ring
         * @param label the text next to the symbol
         * @return the left of the next symbol
         */
        private int item(Graphics2D g, int x, int y, Color color, boolean filled, boolean ring, String label) {
            if (ring) {
                g.setColor(Theme.GOLD);
                g.setStroke(new BasicStroke(2f));
                g.drawOval(x - 2, y - 1, 18, 18);
            }
            g.setColor(color);
            if (filled) {
                g.fillOval(x + 1, y + 2, 12, 12);
            } else {
                g.setStroke(new BasicStroke(1.5f));
                g.drawOval(x + 1, y + 2, 12, 12);
            }
            g.setColor(Theme.MUTED);
            g.drawString(label, x + 22, y + 13);
            return x + 30 + g.getFontMetrics().stringWidth(label) + 18;
        }
    }

    /**
     * A plain button drawn in the village colors, so it looks the same on every system.
     */
    private static final class FlatButton extends JButton {
        private final boolean primary;

        /**
         * Creates a flat button.
         *
         * @param text the text of the button
         * @param primary true for the main button, drawn in color
         */
        FlatButton(String text, boolean primary) {
            super(text);
            this.primary = primary;
            setFont(Theme.BODY_BOLD);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(9, 16, 9, 16));
        }

        @Override
        protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            boolean pressed = getModel().isPressed();
            if (primary) {
                g.setColor(!isEnabled() ? Theme.FROST : pressed ? Theme.INK : Theme.PINE);
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g.setColor(Color.WHITE);
            } else {
                g.setColor(pressed ? new Color(0xE3ECF4) : Theme.PAPER);
                g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
                g.setColor(isEnabled() ? Theme.PINE : Theme.FROST);
                g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
                g.setColor(isEnabled() ? Theme.PINE : Theme.MUTED);
            }
            if (isFocusOwner()) {
                g.setColor(primary ? Color.WHITE : Theme.INK);
                g.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND, 1f, new float[]{2f, 2f}, 0f));
                g.drawRoundRect(3, 3, getWidth() - 7, getHeight() - 7, 6, 6);
                g.setColor(primary ? Color.WHITE : Theme.PINE);
            }
            g.setFont(getFont());
            FontMetrics fm = g.getFontMetrics();
            g.drawString(getText(), (getWidth() - fm.stringWidth(getText())) / 2,
                    (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
            g.dispose();
        }
    }

    // ---------- tables ----------

    /**
     * Table model that lists the occupants of a building.
     */
    private static final class OccupantModel extends AbstractTableModel {
        private final String[] columns = {"", "Nom", "Âge", "Nourriture", "Fatigue", "Magie", "État"};
        private List<Character> rows = new ArrayList<>();

        /**
         * Shows the given characters in the table.
         *
         * @param characters the characters to show
         */
        void show(List<Character> characters) {
            rows = new ArrayList<>(characters);
            fireTableDataChanged();
        }

        /**
         * Returns the character of a row.
         *
         * @param row the row index
         * @return the character
         */
        Character get(int row) {
            return rows.get(row);
        }

        @Override
        public int getRowCount() {
            return rows.size();
        }

        @Override
        public int getColumnCount() {
            return columns.length;
        }

        @Override
        public String getColumnName(int column) {
            return columns[column];
        }

        @Override
        public Object getValueAt(int row, int column) {
            Character c = rows.get(row);
            return switch (column) {
                case 0 -> c;
                case 1 -> Theme.displayName(c);
                case 2 -> c.getAge();
                case 3 -> c.getFoodBar();
                case 4 -> c.getFatigue();
                case 5 -> c.getChristmasMagic();
                default -> stateOf(c);
            };
        }

        /**
         * Describes the state of a character in French.
         *
         * @param c the character
         * @return the state text
         */
        private static String stateOf(Character c) {
            String state = c.isActive() ? "Actif" : "Au repos";
            if (c instanceof Sprite s && s.isPrankster()) {
                state = "Farceur";
            }
            if (c instanceof Werewolf w) {
                state = rankName(w.getRank()) + (c.isActive() ? "" : ", au repos");
            }
            return state;
        }

        /**
         * Returns the French label of a werewolf's rank.
         *
         * @param rank the rank, or null
         * @return the rank label
         */
        private static String rankName(Rank rank) {
            if (rank == null || rank == Rank.LONE) {
                return "Solitaire";
            }
            return "Meute, " + switch (rank) {
                case ALPHA -> "α";
                case BETA -> "β";
                case GAMMA -> "γ";
                case DELTA -> "δ";
                case EPSILON -> "ε";
                default -> "ω";
            };
        }
    }

    /**
     * Table model that lists the stock of a storehouse.
     */
    private static final class StockModel extends AbstractTableModel {
        private Storehouse store;

        /**
         * Shows the stock of the given storehouse in the table.
         *
         * @param store the storehouse to show
         */
        void show(Storehouse store) {
            this.store = store;
            fireTableDataChanged();
        }

        @Override
        public int getRowCount() {
            return store == null ? 0 : FoodKind.values().length;
        }

        @Override
        public int getColumnCount() {
            return 2;
        }

        @Override
        public String getColumnName(int column) {
            return column == 0 ? "Nourriture" : "Quantité";
        }

        @Override
        public Object getValueAt(int row, int column) {
            FoodKind kind = FoodKind.values()[row];
            return column == 0 ? Theme.foodName(kind) : new int[]{store.getQuantity(kind), store.getMaxPerFood()};
        }
    }

    /**
     * Draws a character's disc in a table cell.
     */
    private static final class PipRenderer extends JComponent implements TableCellRenderer {
        private Character character;

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                       boolean hasFocus, int row, int column) {
            character = (Character) value;
            return this;
        }

        @Override
        protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            VillageMap.paintPip(g, character, 6, (getHeight() - 22) / 2);
            g.dispose();
        }
    }

    /**
     * Draws a 0-100 value as a thin bar with its number; the color warns when the value is worrying.
     */
    private static final class BarRenderer extends DefaultTableCellRenderer {
        private final int column;
        private int value;

        /**
         * Creates a bar renderer for one column of the occupant table.
         *
         * @param column the column index, which sets the warning colors
         */
        BarRenderer(int column) {
            this.column = column;
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object v, boolean isSelected,
                                                       boolean hasFocus, int row, int col) {
            super.getTableCellRendererComponent(table, "", isSelected, false, row, col);
            value = (Integer) v;
            return this;
        }

        @Override
        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            Color color = switch (column) {
                case 3 -> value < 25 ? Theme.HOLLY : Theme.PINE;
                case 4 -> value > 75 ? Theme.HOLLY : Theme.MUTED;
                default -> Theme.GOLD;
            };
            int barW = getWidth() - 32;
            int y = getHeight() / 2 - 2;
            g.setColor(Theme.FROST);
            g.fillRect(4, y, barW, 5);
            g.setColor(color);
            g.fillRect(4, y, barW * Math.max(0, Math.min(100, value)) / 100, 5);
            g.setFont(Theme.SMALL);
            g.setColor(Theme.INK);
            g.drawString(String.valueOf(value), barW + 8, y + 7);
            g.dispose();
        }
    }

    /**
     * Draws a stock quantity as a bar against its maximum.
     */
    private static final class StockBarRenderer extends DefaultTableCellRenderer {
        private int quantity;
        private int max;

        @Override
        public Component getTableCellRendererComponent(JTable table, Object v, boolean isSelected,
                                                       boolean hasFocus, int row, int col) {
            super.getTableCellRendererComponent(table, "", isSelected, false, row, col);
            int[] pair = (int[]) v;
            quantity = pair[0];
            max = Math.max(1, pair[1]);
            return this;
        }

        @Override
        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            int barW = getWidth() - 60;
            int y = getHeight() / 2 - 2;
            g.setColor(Theme.FROST);
            g.fillRect(4, y, barW, 5);
            g.setColor(quantity == 0 ? Theme.HOLLY : Theme.PINE);
            g.fillRect(4, y, barW * Math.min(quantity, max) / max, 5);
            g.setFont(Theme.SMALL);
            g.setColor(Theme.INK);
            g.drawString(quantity + " / " + max, barW + 10, y + 7);
            g.dispose();
        }
    }
}
