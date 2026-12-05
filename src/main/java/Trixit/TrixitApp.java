package Trixit;

import java.util.ArrayList;
import java.util.List;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class TrixitApp extends Application {
    private static final String[] FACES = {"⚀", "⚁", "⚂", "⚃", "⚄", "⚅"};
    private static final String PURPLE = "#743bd2";
    private static final String PURPLE_HOVER = "#864deb";
    private static final String SECONDARY = "#3b2b52";
    private static final String SECONDARY_HOVER = "#4d386b";

    private static final String PANEL_STYLE =
            "-fx-background-color: #211730;"
                    + "-fx-background-radius: 24;"
                    + "-fx-border-color: #513969;"
                    + "-fx-border-radius: 24;";

    private Stage stage;
    private Game game;
    private Timeline diceAnimation;
    private PauseTransition computerDelay;
    private String dieFace = FACES[0];
    private String message = "";

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("Trixit");
        showMenu();
        stage.show();
    }

    private void showMenu() {
        if (diceAnimation != null) {
            diceAnimation.stop();
            diceAnimation = null;
        }
        if (computerDelay != null) {
            computerDelay.stop();
            computerDelay = null;
        }

        game = null;

        Label icon = text("◆", 28);
        icon.setAlignment(Pos.CENTER);
        icon.setPrefSize(66, 66);
        icon.setStyle(icon.getStyle()
                + "-fx-background-color: linear-gradient(to bottom right, #854cf4, #522998);"
                + "-fx-background-radius: 22;"
                + "-fx-effect: dropshadow(gaussian, rgba(132,76,244,0.42), 22, 0.1, 0, 3);");

        Label title = text("TRIXIT", 48);
        title.setStyle(title.getStyle() + "-fx-font-weight: bold;");

        Button solo = menuChoice("Contra o computador", PURPLE, PURPLE_HOVER,
                () -> showRules(GameMode.AGAINST_COMPUTER));
        Button local = menuChoice("Dois jogadores", SECONDARY, SECONDARY_HOVER,
                () -> showRules(GameMode.TWO_PLAYERS));

        VBox panel = new VBox(16, icon, title, text("Escolhe como queres jogar", 15),
                solo, local);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(36, 44, 36, 44));
        show(centeredPanel(panel, 420));
    }

    private void showRules(GameMode mode) {
        String modeName = mode == GameMode.AGAINST_COMPUTER
                ? "Contra o computador" : "Dois jogadores";

        Label title = text("Como jogar", 30);
        title.setStyle(title.getStyle() + "-fx-font-weight: bold;");

        VBox header = new VBox(4, title, text(modeName, 13));
        header.setPadding(new Insets(0, 0, 12, 0));

        VBox rules = new VBox(8,
                ruleRow("◆", "Objetivo",
                        "Sê o primeiro a chegar à saída do labirinto.", "#dcc5ff"),
                ruleRow("⚄", "No teu turno",
                        "Podes jogar uma carta guardada antes de lançares o dado. "
                                + "Depois escolhe uma das casas assinaladas a violeta.", "#dcc5ff"),
                ruleRow("E", "Saída com número exato",
                        "Se estiveres a 2 casas da saída, precisas de tirar 2 no dado.", "#b2f3dd"),
                ruleRow("★", "Pontuação",
                        "Uma estrela dá 10 pontos, uma armadilha tira 5 "
                                + "e chegar à saída dá 50.", "#ffe29a"),
                ruleRow("*", "Cartas",
                        "A carta com * é de Ajuda e a carta com ? é de Ataque. "
                                + "Podes jogar logo a carta ou guardá-la. "
                                + "Podes ter até 3 cartas na mão.", "#ffd0e1"),
                ruleRow("↑", "Como desbloquear os níveis",
                        "Os pontos de cada partida juntam-se ao teu total individual.\n"
                                + "Nível Médio: " + Game.MEDIUM_UNLOCK_POINTS + " pontos acumulados.\n"
                                + "Nível Difícil: " + Game.HARD_UNLOCK_POINTS
                                + " pontos acumulados no total.\n"
                                + "Usa Repetir nível no fim da partida para continuares a acumular pontos. "
                                + "Depois de desbloqueado, o nível continua disponível.", "#b2f3dd")
        );
        rules.setPadding(new Insets(0, 8, 8, 0));
        rules.setStyle("-fx-background-color: #211730;");

        ScrollPane rulesScroll = new ScrollPane(rules);
        rulesScroll.setFitToWidth(true);
        rulesScroll.setFitToHeight(false);
        rulesScroll.setMinHeight(0);
        rulesScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        rulesScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        rulesScroll.setStyle(
                "-fx-background: #211730; -fx-background-color: transparent; -fx-padding: 0;"
        );

        Button back = menuChoice("Voltar ao menu", SECONDARY, SECONDARY_HOVER, this::showMenu);
        Button play = menuChoice("Começar partida", PURPLE, PURPLE_HOVER, () -> startGame(mode));
        HBox.setHgrow(back, Priority.ALWAYS);
        HBox.setHgrow(play, Priority.ALWAYS);

        HBox buttons = new HBox(10, back, play);
        buttons.setPadding(new Insets(12, 0, 0, 0));

        BorderPane panel = new BorderPane(rulesScroll, header, null, buttons, null);
        panel.setPadding(new Insets(20));
        panel.setMaxWidth(700);
        panel.setStyle(PANEL_STYLE);

        StackPane page = new StackPane(panel);
        page.setPadding(new Insets(18));
        show(page);
    }

    private HBox ruleRow(String symbol, String heading, String description, String accent) {
        Label icon = text(symbol, 17);
        icon.setAlignment(Pos.CENTER);
        icon.setMinSize(32, 32);
        icon.setPrefSize(32, 32);
        icon.setMaxSize(32, 32);
        icon.setStyle(icon.getStyle()
                + "-fx-text-fill: " + accent + ";"
                + "-fx-background-color: #3d2c53;"
                + "-fx-background-radius: 9;"
                + "-fx-font-weight: bold;");

        Label name = text(heading, 14);
        name.setWrapText(true);
        name.setMinHeight(Region.USE_PREF_SIZE);
        name.setStyle(name.getStyle() + "-fx-font-weight: bold;");

        Label detail = wrapped(description);
        detail.setMinHeight(Region.USE_PREF_SIZE);

        VBox copy = new VBox(3, name, detail);
        copy.setMinWidth(0);
        HBox.setHgrow(copy, Priority.ALWAYS);

        HBox row = new HBox(10, icon, copy);
        row.setAlignment(Pos.TOP_LEFT);
        row.setPadding(new Insets(8, 10, 8, 10));
        row.setMinHeight(Region.USE_PREF_SIZE);
        row.setStyle("-fx-background-color: #2d203e; -fx-background-radius: 11;");
        return row;
    }

    private void startGame(GameMode mode) {
        Player first = new Player("Jogador 1");
        Player second = mode == GameMode.AGAINST_COMPUTER
                ? new ComputerPlayer("Computador")
                : new Player("Jogador 2");

        game = new Game(first, second);
        game.startGame();
        showNewMatch();
    }

    private void showNewMatch() {
        dieFace = FACES[0];
        message = "";
        render();
    }

    private void render() {
        if (game.isFinished()) {
            showResult();
            return;
        }

        Player current = game.getCurrentPlayer();
        boolean computerTurn = current instanceof ComputerPlayer;

        Label die = text(dieFace, 38);
        die.setStyle(die.getStyle() + "-fx-font-family: 'Segoe UI Symbol';");

        Button roll = menuChoice("Lançar dado", PURPLE, PURPLE_HOVER, () -> animateRoll(die));
        roll.setDisable(computerTurn || !game.canRoll());

        HBox diceControls = new HBox(10, die, roll);
        diceControls.setAlignment(Pos.CENTER_LEFT);

        VBox dicePanel = new VBox(4, text("Dado", 16), diceControls);
        if (!message.isBlank()) {
            dicePanel.getChildren().add(wrapped(message));
        }

        Label title = text("TRIXIT  ·  Nível " + game.getLevelNumber(), 23);
        title.setStyle(title.getStyle() + "-fx-font-weight: bold;");

        VBox header = new VBox(7, title, scorePanel(),
                text("Vez de " + current.getName(), 14));

        List<Tile> moves = computerTurn ? List.of() : game.getAvailableMoves();
        ScrollPane boardScroll = new ScrollPane(new MazeView(game, moves, this::move));
        boardScroll.setFitToHeight(true);
        boardScroll.setFitToWidth(true);
        boardScroll.setStyle(
                "-fx-background: #1c1329; -fx-background-color: transparent; -fx-padding: 0;"
        );

        VBox rightPanel = sidePanel();
        rightPanel.getChildren().add(0, dicePanel);

        ScrollPane cardsScroll = new ScrollPane(rightPanel);
        cardsScroll.setFitToWidth(true);
        cardsScroll.setPrefWidth(245);
        cardsScroll.setMinWidth(225);
        cardsScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        cardsScroll.setStyle(
                "-fx-background: #241a35; -fx-background-color: transparent; -fx-padding: 0;"
        );

        BorderPane root = new BorderPane(
                boardScroll, header, cardsScroll, handPanel(current, computerTurn), null);
        root.setPadding(new Insets(18));
        BorderPane.setMargin(boardScroll, new Insets(10, 12, 10, 0));
        BorderPane.setMargin(cardsScroll, new Insets(10, 0, 10, 0));
        show(root);

        if (game.getPendingAttack() != null) {
            HelpCard shield = game.findDefensiveCard();

            if (shield == null || game.getOpponent() instanceof ComputerPlayer) {
                schedule(() -> answerAttack(shield));
            }

            return;
        }

        if (computerTurn) {
            runComputerTurn(die);
        }
    }

    private HBox scorePanel() {
        HBox scores = new HBox(8,
                scoreBadge(game.getPlayers().get(0), "#dcc5ff", "#42305e"),
                scoreBadge(game.getPlayers().get(1), "#ffcbdc", "#532d46"));
        scores.setAlignment(Pos.CENTER_LEFT);
        return scores;
    }

    private Label scoreBadge(Player player, String color, String background) {
        Label badge = text(
                player.getName() + "  ·  " + player.getScore().getMatchTotal() + " pts", 13);
        badge.setStyle(badge.getStyle()
                + "-fx-text-fill: " + color + ";"
                + "-fx-background-color: " + background + ";"
                + "-fx-background-radius: 10;"
                + "-fx-padding: 6 10;"
                + "-fx-font-weight: bold;");
        return badge;
    }

    private HBox handPanel(Player current, boolean computerTurn) {
        HBox hand = new HBox(8, text("Mão " + current.getHand().size() + "/3", 14));
        hand.setAlignment(Pos.CENTER_LEFT);
        hand.setPadding(new Insets(6, 9, 6, 9));
        hand.setStyle("-fx-background-color: #211730; -fx-background-radius: 12;");

        if (!computerTurn) {
            for (Card card : current.getHand()) {
                boolean help = card instanceof HelpCard;

                Button play = menuChoice(
                        (help ? "*  " : "?  ") + card.getName(),
                        help ? "#26584d" : "#64314b",
                        help ? "#337465" : "#80415f",
                        () -> playCard(card));

                play.setMaxWidth(Region.USE_PREF_SIZE);
                play.setTooltip(new Tooltip(card.getDescription()));
                play.setDisable(!game.canUseSavedCard());
                hand.getChildren().add(play);
            }

            if (game.canPass()) {
                Button pass = menuChoice("Passar turno", SECONDARY, SECONDARY_HOVER,
                        this::passTurn);
                pass.setMaxWidth(Region.USE_PREF_SIZE);
                hand.getChildren().add(pass);
            }
        }

        Button menu = menuChoice("Menu", SECONDARY, SECONDARY_HOVER, this::showMenu);
        menu.setMaxWidth(Region.USE_PREF_SIZE);
        hand.getChildren().add(menu);
        return hand;
    }

    private VBox sidePanel() {
        VBox side = new VBox(12);
        side.setPadding(new Insets(15));
        side.setStyle(
                "-fx-background-color: #241a35;"
                        + "-fx-background-radius: 18;"
                        + "-fx-border-color: #443355;"
                        + "-fx-border-radius: 18;"
        );

        HBox decks = new HBox(12,
                deck("*", "AJUDA", "#b2f3dd", "#205649"),
                deck("?", "ATAQUE", "#ffd0e1", "#713050"));
        decks.setAlignment(Pos.CENTER);
        side.getChildren().addAll(text("Cartas", 19), decks);

        if (game.getPendingAttack() != null) {
            HelpCard shield = game.findDefensiveCard();
            VBox preview = cardPreview(game.getPendingAttack());
            side.getChildren().add(preview);

            if (shield != null && !(game.getOpponent() instanceof ComputerPlayer)) {
                preview.getChildren().addAll(
                        wrapped(game.getOpponent().getName() + ", queres usar o teu Escudo?"),
                        menuChoice("Usar escudo", "#286653", "#357b65",
                                () -> answerAttack(shield)),
                        menuChoice("Aceitar ataque", "#583046", "#713950",
                                () -> answerAttack(null))
                );
            }
            return side;
        }

        Card card = game.getRevealedCard();

        if (card == null) {
            VBox legend = new VBox(6,
                    text("★  Estrela", 13),
                    text("△  Armadilha", 13),
                    text("*  Casa de ajuda", 13),
                    text("?  Casa de ataque", 13));
            legend.setPadding(new Insets(12));
            legend.setStyle("-fx-background-color: #302241; -fx-background-radius: 12;");
            side.getChildren().add(legend);
            return side;
        }

        VBox preview = cardPreview(card);
        side.getChildren().add(preview);

        if (!(game.getCurrentPlayer() instanceof ComputerPlayer)) {
            Button play = menuChoice("Jogar agora", PURPLE, PURPLE_HOVER,
                    () -> playCard(card));

            Button save = menuChoice("Guardar carta", SECONDARY, SECONDARY_HOVER, () -> {
                if (game.saveRevealedCard()) {
                    message = "Carta guardada.";
                    render();
                }
            });

            boolean handIsFull = game.getCurrentPlayer().getHand().size() >= 3;
            save.setDisable(handIsFull);
            preview.getChildren().addAll(play, save);

            if (handIsFull) {
                preview.getChildren().add(wrapped("Mão cheia · 3/3"));
            }
        }

        return side;
    }

    private StackPane deck(String symbol, String title, String accent, String color) {
        Region back = new Region();
        back.setPrefSize(88, 78);
        back.setTranslateX(-3);
        back.setTranslateY(4);
        back.setStyle("-fx-background-color: #49365e; -fx-background-radius: 13;");

        Label icon = text(symbol, 22);
        icon.setStyle(icon.getStyle() + "-fx-text-fill: " + accent + ";");

        Label name = text(title, 10);
        name.setStyle(name.getStyle()
                + "-fx-text-fill: " + accent + "; -fx-font-weight: bold;");

        VBox front = new VBox(2, icon, name);
        front.setAlignment(Pos.CENTER);
        front.setPrefSize(88, 78);
        front.setStyle(
                "-fx-background-color: " + color + ";"
                        + "-fx-background-radius: 13;"
                        + "-fx-border-color: " + accent + ";"
                        + "-fx-border-radius: 13;"
        );

        StackPane stack = new StackPane(back, front);
        stack.setMouseTransparent(true);
        return stack;
    }

    private VBox cardPreview(Card card) {
        boolean help = card instanceof HelpCard;
        String accent = help ? "#b2f3dd" : "#ffd0e1";
        String background = help ? "#203e3a" : "#442437";

        Label type = text(help ? "*  AJUDA" : "?  ATAQUE", 11);
        type.setStyle(type.getStyle()
                + "-fx-text-fill: " + accent + "; -fx-font-weight: bold;");

        Label name = text(card.getName(), 20);
        name.setWrapText(true);
        name.setStyle(name.getStyle() + "-fx-font-weight: bold;");

        VBox preview = new VBox(10, type, name, wrapped(card.getDescription()));
        preview.setPadding(new Insets(14));
        preview.setStyle(
                "-fx-background-color: " + background + ";"
                        + "-fx-background-radius: 15;"
                        + "-fx-border-color: " + accent + ";"
                        + "-fx-border-radius: 15;"
        );
        return preview;
    }

    private void runComputerTurn(Label die) {
        Card revealed = game.getRevealedCard();

        if (revealed != null) {
            schedule(() -> playCard(revealed));
        } else if (game.canPass()) {
            schedule(this::passTurn);
        } else if (game.canRoll()) {
            schedule(() -> animateRoll(die));
        }
    }

    private void animateRoll(Label die) {
        if (!game.canRoll()) {
            return;
        }

        int result = game.rollDice();
        Game rollingGame = game;
        Player current = game.getCurrentPlayer();

        BorderPane root = (BorderPane) stage.getScene().getRoot();
        root.getRight().setDisable(true);
        root.getBottom().setDisable(true);

        List<KeyFrame> frames = new ArrayList<>();
        for (int index = 0; index < FACES.length; index++) {
            String face = FACES[index];
            frames.add(new KeyFrame(
                    Duration.millis(75 * (index + 1)),
                    event -> die.setText(face)));
        }

        diceAnimation = new Timeline(frames.toArray(KeyFrame[]::new));
        diceAnimation.setOnFinished(event -> {
            diceAnimation = null;

            if (game != rollingGame) {
                return;
            }

            dieFace = FACES[result - 1];
            message = "Saiu " + result + ".";

            if (current instanceof ComputerPlayer computer) {
                Tile destination = computer.chooseMove(game);
                if (destination != null) {
                    message += " Computador: " + destination.getLabel() + ".";
                    game.move(destination);
                }
            }

            render();
        });

        diceAnimation.play();
    }

    private void schedule(Runnable action) {
        if (computerDelay != null) {
            computerDelay.stop();
        }

        Game scheduledGame = game;
        Parent scheduledScreen = stage.getScene().getRoot();

        computerDelay = new PauseTransition(Duration.millis(350));
        computerDelay.setOnFinished(event -> {
            computerDelay = null;

            if (game == scheduledGame && stage.getScene().getRoot() == scheduledScreen) {
                action.run();
            }
        });
        computerDelay.play();
    }

    private void move(Tile destination) {
        if (game.move(destination)) {
            message = destination.getLabel();
            render();
        }
    }

    private void passTurn() {
        if (game.canPass()) {
            message = game.getCurrentPlayer().getName() + " passou o turno.";
            game.endTurn();
            render();
        }
    }

    private void playCard(Card card) {
        if (game.useCard(card)) {
            message = "Carta jogada: " + card.getName();
            render();
        }
    }

    private void answerAttack(HelpCard shield) {
        game.respondToAttack(shield);
        message = shield == null ? "Ataque resolvido." : "Ataque bloqueado pelo escudo.";
        render();
    }

    private void showResult() {
        Player winner = game.getWinner();
        DifficultyLevel next = game.getNextLevel();

        HBox scores = scorePanel();
        scores.setAlignment(Pos.CENTER);

        VBox result = new VBox(12, text(winner.getName() + " ganhou", 32), scores);

        if (next == null) {
            result.getChildren().add(text("Terminaste o nível final.", 17));
        } else {
            String nextName = game.getLevelNumber() == 1 ? "Médio" : "Difícil";
            result.getChildren().add(text(
                    "Nível " + nextName + " · " + next.getUnlockPoints()
                            + " pontos acumulados", 16));
        }

        for (Player player : game.getPlayers()) {
            int total = player.getScoreRecord().getCumulativeScore();
            String progress = player.getName() + " · " + total + " pontos acumulados";

            if (next != null && !(player instanceof ComputerPlayer)) {
                if (game.canAdvanceLevel(player)) {
                    progress += " · nível desbloqueado";
                } else {
                    progress += " · faltam " + (next.getUnlockPoints() - total) + " pontos";
                }
            }

            result.getChildren().add(wrapped(progress));
        }

        if (game.canAdvanceLevel()) {
            result.getChildren().add(menuChoice("Avançar de nível", PURPLE, PURPLE_HOVER, () -> {
                if (game.advanceLevel()) {
                    showNewMatch();
                }
            }));
        }

        result.getChildren().add(menuChoice("Repetir nível", SECONDARY, SECONDARY_HOVER, () -> {
            if (game.replayLevel()) {
                showNewMatch();
            }
        }));

        result.getChildren().add(menuChoice("Voltar ao menu", SECONDARY, SECONDARY_HOVER,
                this::showMenu));

        result.setAlignment(Pos.CENTER);
        result.setPadding(new Insets(30));
        show(centeredPanel(result, 520));
    }

    private StackPane centeredPanel(VBox panel, double width) {
        panel.setMaxWidth(width);
        panel.setMaxHeight(Region.USE_PREF_SIZE);
        panel.setStyle(PANEL_STYLE);

        StackPane screen = new StackPane(panel);
        screen.setPadding(new Insets(24));
        return screen;
    }

    private Label text(String value, int size) {
        Label label = new Label(value);
        label.setStyle("-fx-text-fill: #f5eaff; -fx-font-size: " + size + ";");
        return label;
    }

    private Label wrapped(String value) {
        Label label = text(value, 13);
        label.setWrapText(true);
        return label;
    }

    private Button menuChoice(String title, String color, String hoverColor, Runnable action) {
        Button choice = new Button(title);
        choice.setMaxWidth(Double.MAX_VALUE);
        choice.setMinHeight(38);
        choice.setWrapText(true);
        choice.setOnAction(event -> action.run());

        String style = "-fx-text-fill: #f9f3ff;"
                + "-fx-background-radius: 11;"
                + "-fx-padding: 8 13;"
                + "-fx-font-size: 13;"
                + "-fx-font-weight: bold;"
                + "-fx-cursor: hand;";

        choice.setStyle(style + "-fx-background-color: " + color + ";");
        choice.setOnMouseEntered(event ->
                choice.setStyle(style + "-fx-background-color: " + hoverColor + ";"));
        choice.setOnMouseExited(event ->
                choice.setStyle(style + "-fx-background-color: " + color + ";"));
        return choice;
    }

    private void show(Parent root) {
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #302044, #191126, #120e1c);"
        );

        if (stage.getScene() == null) {
            stage.setScene(new Scene(root, 1020, 660));
        } else {
            stage.getScene().setRoot(root);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}