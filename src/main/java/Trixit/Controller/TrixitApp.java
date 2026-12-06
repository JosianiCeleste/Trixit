package Trixit.Controller;

import java.util.ArrayList;
import java.util.List;

import Trixit.Model.*;
import Trixit.View.MazeView;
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
import javafx.scene.control.TextField;


/**
 * Classe principal da aplicação Trixit, responsável por iniciar
 * e gerir a ‘interface’ gráfica desenvolvida com JavaFX.
 * <p>
 * Controla a apresentação dos menus, das regras, do tabuleiro,
 * das cartas e dos resultados, bem como a interação entre o utilizador
 * e a lógica do jogo. Gere também as animações do dado e as ações
 * automáticas do computador.
 */
public class TrixitApp extends Application {
    /** Símbolos utilizados para representar as seis faces do dado. */
    private static final String[] FACES = {"⚀", "⚁", "⚂", "⚃", "⚄", "⚅"};

    /** Cor principal dos botões da ‘interface’. */
    private static final String PURPLE = "#743bd2";

    /** Cor dos botões principais quando o cursor passa sobre eles. */
    private static final String PURPLE_HOVER = "#864deb";

    /** Cor secundária dos botões da ‘interface’. */
    private static final String SECONDARY = "#3b2b52";

    /** Cor dos botões secundários quando o cursor passa sobre eles. */
    private static final String SECONDARY_HOVER = "#4d386b";

    /** Estilo visual aplicado aos painéis principais da aplicação. */
    private static final String PANEL_STYLE =
            "-fx-background-color: #211730;"
                    + "-fx-background-radius: 24;"
                    + "-fx-border-color: #513969;"
                    + "-fx-border-radius: 24;";

    /** Janela principal da aplicação. */
    private Stage stage;

    /** Instância do jogo atualmente em execução. */
    private Game game;

    /** Animação utilizada durante o lançamento do dado. */
    private Timeline diceAnimation;

    /** Animação utilizada durante o movimento do peão. */
    private Timeline moveAnimation;

    /** Temporizador utilizado para atrasar as ações do computador. */
    private PauseTransition computerDelay;

    /** Símbolo atualmente apresentado na face do dado. */
    private String dieFace = FACES[0];

    /** Mensagem informativa apresentada durante a partida. */
    private String message = "";

    /** Nome do primeiro jogador. */
    private String firstPlayerName;

    /** Nome do segundo jogador ou do computador. */
    private String secondPlayerName;



    /**
     * Inicializa a aplicação JavaFX, configura a janela principal
     * e apresenta o menu inicial.
     *
     * @param primaryStage janela principal disponibilizada pelo JavaFX
     */
    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("Trixit");
        showMenu();
        stage.show();
    }

    /**
     * Apresenta o menu inicial e permite escolher a modalidade de jogo.
     * Interrompe eventuais animações ou temporizadores ativos e reinicia
     * a referência à partida atual.
     */
    private void showMenu() {
        if (diceAnimation != null) {
            diceAnimation.stop();
            diceAnimation = null;
        }
        if (moveAnimation != null) {
            moveAnimation.stop();
            moveAnimation = null;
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
                () -> showPlayerNames(GameMode.AGAINST_COMPUTER));

        Button local = menuChoice("Dois jogadores", SECONDARY, SECONDARY_HOVER,
                () -> showPlayerNames(GameMode.TWO_PLAYERS));

        VBox panel = new VBox(16, icon, title,
                text("Escolhe como queres jogar", 15), solo, local);

        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(36, 44, 36, 44));

        show(centeredPanel(panel, 420));
    }

    /**
     * Apresenta uma caixa para introduzir os nomes dos jogadores
     * antes de iniciar uma nova partida.

     * No modo contra o computador, solicita apenas o nome do jogador.
     * No modo de dois jogadores, solicita os nomes de ambos.
     *
     * @param mode modalidade de jogo selecionada
     */
    private void showPlayerNames(GameMode mode) {

        Label title = text("Jogadores", 24);

        TextField firstName = new TextField();
        firstName.setPromptText("Nome do primeiro jogador");
        firstName.setPrefWidth(220);
        firstName.setMaxWidth(220);

        TextField secondName = new TextField();
        secondName.setPromptText("Nome do segundo jogador");
        secondName.setPrefWidth(220);
        secondName.setMaxWidth(220);

        Label errorMessage = text("", 13);
        errorMessage.setStyle("-fx-text-fill: #ff6b6b;");

        Button play = menuChoice("Continuar", PURPLE, PURPLE_HOVER, () -> {

            String name1 = firstName.getText().trim();

            String name2 = mode == GameMode.TWO_PLAYERS
                    ? secondName.getText().trim()
                    : "Computador";

            if (name1.isBlank()) {
                errorMessage.setText("Introduz o nome do primeiro jogador.");
                return;
            }

            if (mode == GameMode.TWO_PLAYERS && name2.isBlank()) {
                errorMessage.setText("Introduz o nome do segundo jogador.");
                return;
            }

            firstPlayerName = name1;
            secondPlayerName = name2;

            showRules(mode);
        });

        Button back = menuChoice("Voltar", PURPLE, PURPLE_HOVER,
                this::showMenu);

        VBox panel = new VBox(15);

        panel.getChildren().add(title);
        panel.getChildren().add(firstName);

        if (mode == GameMode.TWO_PLAYERS) {
            panel.getChildren().add(secondName);
        }

        HBox buttons = new HBox(12, back, play);
        buttons.setAlignment(Pos.CENTER);

        back.setPrefWidth(100);
        back.setMaxWidth(100);
        back.setMinHeight(32);

        play.setPrefWidth(120);
        play.setMaxWidth(120);
        play.setMinHeight(32);

        panel.getChildren().add(buttons);

        panel.setAlignment(Pos.CENTER);

        show(centeredPanel(panel, 420));
    }

    /**
     * Apresenta as regras do jogo e a modalidade selecionada,
     * permitindo regressar ao menu ou iniciar uma nova partida.
     *
     * @param mode modalidade de jogo escolhida
     */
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
                        "Se estiveres a 2 casas da saída, precisas de tirar 2 no dado. \n" +
                                " A carta de Avanço extra também conta como número exato para sáida.", "#b2f3dd"),
                ruleRow("★", "Pontuação",
                        "Uma estrela dá 10 pontos, uma armadilha tira 5 "
                                + "e chegar à saída dá 50.", "#ffe29a"),
                ruleRow("*", "Cartas",
                        "A carta com * é de Ajuda e a carta com ⚔ é de Ataque. "
                                + "Podes jogar logo a carta ou guardá-la. "
                                + "Podes ter até 3 cartas na mão. Com a mão cheia troca uma carta ou recusa a nova.\n"
                                ,"#ffd0e1"),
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

        Button back = menuChoice("Voltar aos nomes", SECONDARY, SECONDARY_HOVER,
                () -> showPlayerNames(mode));

        Button play = menuChoice("Começar partida", PURPLE, PURPLE_HOVER,
                () -> startGame(mode, firstPlayerName, secondPlayerName));     HBox.setHgrow(back, Priority.ALWAYS);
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

    /**
     * Cria uma linha gráfica para apresentar uma regra do jogo,
     * incluindo um símbolo, um título e uma descrição.
     *
     * @param symbol símbolo identificativo da regra
     * @param heading título da regra
     * @param description descrição da regra
     * @param accent cor de destaque dos elementos gráficos
     * @return componente gráfico que representa a regra
     */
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
    /**
 * Cria os jogadores com os nomes introduzidos, inicializa
 * uma nova partida e apresenta o respetivo ecrã.
            *
            * @param mode modalidade de jogo selecionada
 * @param firstName nome do primeiro jogador
 * @param secondName nome do segundo jogador ou do computador
 */
    private void startGame(GameMode mode, String firstName, String secondName) {
        Player first = new Player(firstName);

        Player second = mode == GameMode.AGAINST_COMPUTER
                ? new ComputerPlayer(secondName)
                : new Player(secondName);

        game = new Game(first, second);
        game.startGame();
        showNewMatch();
    }

    /**
     * Prepara a apresentação de uma nova partida, reiniciando
     * a face do dado e as mensagens informativas.
     */
    private void showNewMatch() {
        dieFace = FACES[0];
        message = "";
        render();
    }

    /**
     * Atualiza a ‘interface’ gráfica conforme o estado atual do jogo.
     * Apresenta o tabuleiro, a pontuação, as cartas e os controlos
     * disponíveis, tendo em conta o jogador que está a jogar.
     */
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

    /**
     * Cria o painel que apresenta a pontuação atual dos dois jogadores.
     *
     * @return painel com as pontuações dos jogadores
     */
    private HBox scorePanel() {
        HBox scores = new HBox(8,
                scoreBadge(game.getPlayers().get(0), "#dcc5ff", "#42305e"),
                scoreBadge(game.getPlayers().get(1), "#ffcbdc", "#532d46"));
        scores.setAlignment(Pos.CENTER_LEFT);
        return scores;
    }

    /**
     * Cria uma etiqueta gráfica com o nome e a pontuação de um jogador.
     *
     * @param player jogador cuja pontuação será apresentada
     * @param color cor do texto
     * @param background cor de fundo da etiqueta
     * @return etiqueta com a informação do jogador
     */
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

    /**
     * Cria o painel que apresenta as cartas guardadas pelo jogador
     * e os controlos disponíveis para a sua utilização.
     *
     * @param current jogador cuja mão será apresentada
     * @param computerTurn indica se é a vez do computador
     * @return painel com as cartas e as opções do turno
     */
    private HBox handPanel(Player current, boolean computerTurn) {
        HBox hand = new HBox(8, text("Mão " + current.getHand().size() + "/3", 14));
        hand.setAlignment(Pos.CENTER_LEFT);
        hand.setPadding(new Insets(6, 9, 6, 9));
        hand.setStyle("-fx-background-color: #211730; -fx-background-radius: 12;");

        if (!computerTurn) {
            for (Card card : current.getHand()) {
                boolean help = card instanceof HelpCard;

                Button play = menuChoice(
                        (help ? "*  " : "⚔  ") + card.getName(),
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

    /**
     * Constrói o painel lateral da interface, apresentando os tipos
     * de cartas, a legenda das casas e, quando aplicável, os detalhes
     * da carta revelada ou do ataque pendente.
     *
     * @return painel lateral da partida
     */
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
                deck("⚔", "ATAQUE", "#ffd0e1", "#713050"));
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
                    text("⚔  Casa de ataque", 13));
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
                preview.getChildren().add(wrapped(
                        "Mão cheia · " + Player.MAX_CARDS + "/" + Player.MAX_CARDS
                                + ". Troca uma das tuas cartas por esta ou recusa-a."));

                for (Card owned : game.getCurrentPlayer().getHand()) {
                    Button swap = menuChoice("Trocar por: " + owned.getName(),
                            SECONDARY, SECONDARY_HOVER, () -> swapRevealed(owned));
                    swap.setTooltip(new Tooltip(owned.getDescription()));
                    preview.getChildren().add(swap);
                }


                preview.getChildren().add(menuChoice("Recusar carta",
                        "#583046", "#713950", this::discardRevealed));
            }
        }

        return side;
    }

    /** Métodos que permitem trocar ou descartar cartas*/
    private void swapRevealed(Card owned) {
        if (game.swapRevealedCard(owned)) {
            message = "Trocaste " + owned.getName() + " pela carta nova.";
            render();
        }
    }

    private void discardRevealed() {
        if (game.discardRevealedCard()) {
            message = "Carta recusada.";
            render();
        }
    }

    /**
     * Cria uma representação gráfica de um baralho de cartas,
     * identificando o seu tipo por um símbolo e de um título.
     *
     * @param symbol símbolo identificativo do baralho
     * @param title título apresentado
     * @param accent cor de destaque
     * @param color cor de fundo
     * @return componente gráfico que representa o baralho
     */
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

    /**
     * Cria uma pré-visualização de uma carta, apresentando
     * o seu tipo, nome e descrição.
     *
     * @param card carta a apresentar
     * @return painel com os detalhes da carta
     */
    private VBox cardPreview(Card card) {
        boolean help = card instanceof HelpCard;
        String accent = help ? "#b2f3dd" : "#ffd0e1";
        String background = help ? "#203e3a" : "#442437";

        Label type = text(help ? "*  AJUDA" : "⚔  ATAQUE", 11);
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

    /**
     * Executa automaticamente a ação adequada ao turno do computador,
     * consoante existam cartas reveladas, possibilidade de passar
     * o turno ou possibilidade de lançar o dado.
     *
     * @param die etiqueta gráfica utilizada para apresentar o dado
     */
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

    /**
     * Executa a animação do lançamento do dado e, no final,
     * aplica o resultado ao jogo. Caso seja a vez do computador,
     * determina também o movimento a realizar.
     *
     * @param die etiqueta gráfica onde são apresentadas as faces do dado
     */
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

    /**
     * Agenda a execução de uma ação após um pequeno intervalo de tempo.
     * Antes de executar a ação, verifica se a partida e o ecrã continuam
     * a corresponder aos que estavam ativos quando foi criado o agendamento.
     *
     * @param action ação a executar após o intervalo
     */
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

    /**
     * Tenta movimentar o jogador atual para a casa selecionada.
     * Se o movimento for válido, atualiza a mensagem e a ‘interface’.
     *
     * @param destination casa de destino selecionada
     */
    private void move(Tile destination) {
        if (game.move(destination)) {
            message = destination.getLabel();
            render();
        }
    }

    /**
     * Permite ao jogador passar o turno, caso essa ação esteja disponível,
     * atualizando o estado da partida e a ‘interface’.
     */
    private void passTurn() {
        if (game.canPass()) {
            message = game.getCurrentPlayer().getName() + " passou o turno.";
            game.endTurn();
            render();
        }
    }

    /**
     * Tenta utilizar uma carta durante a partida.
     * Se a utilização for bem-sucedida, apresenta uma mensagem
     * e atualiza a ‘interface’.
     *
     * @param card carta que o jogador pretende utilizar
     */
    private void playCard(Card card) {
        if (game.useCard(card)) {
            message = "Carta jogada: " + card.getName();
            render();
        }
    }

    /**
     * Processa a resposta a um ataque, permitindo utilizar uma carta
     * de defesa ou aceitar o efeito do ataque.
     *
     * @param shield carta de defesa utilizada; null caso o ataque
     *               seja aceite sem utilizar uma defesa
     */
    private void answerAttack(HelpCard shield) {
        game.respondToAttack(shield);
        message = shield == null ? "Ataque resolvido." : "Ataque bloqueado pelo escudo.";
        render();
    }

    /**
     * Apresenta o ecrã final da partida, identificando o vencedor,
     * mostrando as pontuações acumuladas e disponibilizando as opções
     * de avançar de nível, repetir o nível ou regressar ao menu.
     */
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

    /**
     * Cria um painel centralizado com uma largura máxima definida,
     * aplicando o estilo visual comum aos painéis da aplicação.
     *
     * @param panel painel que será apresentado
     * @param width largura máxima do painel
     * @return componente que contém o painel centralizado
     */
    private StackPane centeredPanel(VBox panel, double width) {
        panel.setMaxWidth(width);
        panel.setMaxHeight(Region.USE_PREF_SIZE);
        panel.setStyle(PANEL_STYLE);

        StackPane screen = new StackPane(panel);
        screen.setPadding(new Insets(24));
        return screen;
    }

    /**
     * Cria uma etiqueta de texto com o conteúdo e o tamanho indicados,
     * aplicando o estilo visual padrão da aplicação.
     *
     * @param value texto a apresentar
     * @param size tamanho da letra
     * @return etiqueta gráfica configurada
     */
    private Label text(String value, int size) {
        Label label = new Label(value);
        label.setStyle("-fx-text-fill: #f5eaff; -fx-font-size: " + size + ";");
        return label;
    }

    /**
     * Cria uma etiqueta de texto com quebra automática de linha.
     *
     * @param value texto a apresentar
     * @return etiqueta configurada para ajustar o texto à largura disponível
     */
    private Label wrapped(String value) {
        Label label = text(value, 13);
        label.setWrapText(true);
        return label;
    }

    /**
     * Cria um botão com o título, as cores e a ação especificados,
     * incluindo os efeitos visuais de passagem do cursor.
     *
     * @param title texto apresentado no botão
     * @param color cor de fundo do botão
     * @param hoverColor cor de fundo quando o cursor passa sobre o botão
     * @param action ação executada quando o botão é selecionado
     * @return botão configurado
     */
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

    /**
     * Apresenta o conteúdo indicado na janela principal da aplicação,
     * criando uma cena caso ainda não exista ou substituindo
     * o conteúdo da cena atual.
     *
     * @param root componente principal do ecrã a apresentar
     */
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

    /**
     * Método principal da aplicação, responsável por iniciar
     * a execução do JavaFX.
     *
     * @param args argumentos recebidos na linha de comandos
     */
    public static void main(String[] args) {
        launch(args);
    }
}