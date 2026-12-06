package Trixit.View;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import Trixit.Model.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

/**
 * Representa a componente gráfica do labirinto do jogo Trixit.
 * <p>
 * É responsável por construir a representação visual do tabuleiro,
 * desenhar as casas, paredes e passagens bloqueadas, bem como apresentar
 * os jogadores e identificar as casas para as quais é possível mover.
 */

public class MazeView extends GridPane {
    /** Dimensão de cada casa do labirinto, em píxeis. */
    private static final int STEP = 34;

    /** Espaçamento entre o limite do tabuleiro e a primeira casa. */
    private static final int MARGIN = 9;

    /** Cor principal utilizada na representação das paredes. */
    private static final Color WALL = Color.web("#523b6c");

    /** Cor utilizada no contorno das paredes. */
    private static final Color WALL_EDGE = Color.web("#9478b3");

    /** Cor utilizada nos elementos gráficos de destaque. */
    private static final Color INK = Color.web("#332246");


    /**
     * Constrói a representação gráfica do labirinto, com base no estado
     * atual do jogo.
     *
     * @param game instância do jogo, utilizada para obter o tabuleiro e as posições dos jogadores
     * @param availableMoves lista das casas para as quais o jogador atual pode mover-se
     * @param onMove ação executada quando o utilizador seleciona uma casa
     */

    public MazeView(Game game, List<Tile> availableMoves, Consumer<Tile> onMove) {
        this(game, availableMoves, onMove, Map.of());
    }
    /** shownPositions desenha um peão noutra casa que serve de animação. */
    public MazeView(Game game, List<Tile> availableMoves, Consumer<Tile> onMove,
                    Map<Player, Tile> shownPositions) {
        Board board = game.getBoard();
        List<Tile> tiles = board.getTiles();

        int rows = tiles.stream().mapToInt(Tile::getRow).max().orElse(0) + 1;
        int columns = tiles.stream().mapToInt(Tile::getColumn).max().orElse(0) + 1;

        Tile[][] positions = new Tile[rows][columns];
        for (Tile tile : tiles) {
            positions[tile.getRow()][tile.getColumn()] = tile;
        }

        double width = MARGIN * 2 + columns * STEP;
        double height = MARGIN * 2 + rows * STEP;

        Canvas canvas = new Canvas(width, height);
        canvas.setMouseTransparent(true);

        GraphicsContext graphics = canvas.getGraphicsContext2D();
        drawFloor(graphics, tiles, width, height);
        drawWalls(graphics, board, positions);
        drawBlockedPassages(graphics, game, tiles);

        Pane boardPane = new Pane(canvas);
        boardPane.setMinSize(width, height);
        boardPane.setPrefSize(width, height);
        boardPane.setMaxSize(width, height);

        for (Tile tile : tiles) {
            Button button = createTileButton(
                    game, tile, availableMoves.contains(tile), onMove, shownPositions);
            button.relocate(left(tile) + 3, top(tile) + 3);
            boardPane.getChildren().add(button);
        }


        StackPane frame = new StackPane(boardPane);
        frame.setPadding(new Insets(7));
        frame.setMaxSize(USE_PREF_SIZE, USE_PREF_SIZE);
        frame.setStyle(
                "-fx-background-color: #3a2951;"
                        + "-fx-background-radius: 17;"
                        + "-fx-border-color: #735a94;"
                        + "-fx-border-radius: 17;"
        );

        setAlignment(Pos.CENTER);
        setPadding(new Insets(10));
        setStyle("-fx-background-color: #181127; -fx-background-radius: 14;");
        add(frame, 0, 0);
    }

    /**
     * Desenha o chão do labirinto e as respetivas casas, aplicando
     * cores diferentes consoante o tipo de casa.
     *
     * @param graphics contexto gráfico utilizado para desenhar
     * @param tiles lista de casas do tabuleiro
     * @param width largura da área de desenho
     * @param height altura da área de desenho
     */
    private void drawFloor(GraphicsContext graphics, List<Tile> tiles,
                           double width, double height) {
        graphics.setFill(Color.web("#21162e"));
        graphics.fillRoundRect(0, 0, width, height, 16, 16);

        graphics.setFill(Color.web("#9275ab", 0.18));
        for (int y = 8; y < height - 7; y += 14) {
            for (int x = 8; x < width - 7; x += 14) {
                graphics.fillOval(x, y, 2, 2);
            }
        }

        for (Tile tile : tiles) {
            graphics.setFill(floorColor(tile));
            graphics.fillRect(left(tile), top(tile), STEP, STEP);

            graphics.setStroke(Color.web("#ffffff", 0.35));
            graphics.setLineWidth(1);
            graphics.strokeRoundRect(
                    left(tile) + 4, top(tile) + 4, STEP - 8, STEP - 8, 6, 6);
        }
    }

    /**
     * Determina a cor de representação de uma casa, conforme o seu tipo.
     *
     * @param tile casa cujo tipo será analisado
     * @return cor correspondente ao tipo de casa
     */
    private Color floorColor(Tile tile) {
        if (tile instanceof StartTile || tile instanceof ExitTile) {
            return Color.web("#bce6ce");
        }
        if (tile instanceof HelpTile) {
            return Color.web("#ceeee0");
        }
        if (tile instanceof AttackTile) {
            return Color.web("#f4c6df");
        }
        if (tile instanceof StarTile) {
            return Color.web("#ffe39b");
        }
        if (tile instanceof TrapTile) {
            return Color.web("#ffd1b6");
        }
        return Color.web("#e7d9f7");
    }

    /**
     * Desenha as paredes do labirinto, tendo em conta a posição
     * das casas e as ligações existentes entre casas vizinhas.
     *
     * @param graphics contexto gráfico utilizado para desenhar
     * @param board tabuleiro do jogo
     * @param positions matriz que associa as posições às respetivas casas
     */
    private void drawWalls(GraphicsContext graphics, Board board, Tile[][] positions) {
        for (int row = 0; row < positions.length; row++) {
            for (int column = 0; column < positions[row].length; column++) {
                Tile tile = positions[row][column];

                if (tile == null) {
                    continue;
                }

                List<Tile> neighbours = board.getNeighbours(tile);
                Tile above = tileAt(positions, row - 1, column);
                Tile below = tileAt(positions, row + 1, column);
                Tile onLeft = tileAt(positions, row, column - 1);
                Tile onRight = tileAt(positions, row, column + 1);

                double x = left(tile);
                double y = top(tile);

                if (above == null) {
                    wall(graphics, x, y, x + STEP, y);
                }
                if (onLeft == null) {
                    wall(graphics, x, y, x, y + STEP);
                }
                if (below == null || !neighbours.contains(below)) {
                    wall(graphics, x, y + STEP, x + STEP, y + STEP);
                }
                if (onRight == null || !neighbours.contains(onRight)) {
                    wall(graphics, x + STEP, y, x + STEP, y + STEP);
                }
            }
        }
    }

    /**
     * Desenha uma parede entre dois pontos, utilizando as cores
     * e a espessura definidas para o labirinto.
     *
     * @param graphics contexto gráfico utilizado para desenhar
     * @param x1 coordenada horizontal do primeiro ponto
     * @param y1 coordenada vertical do primeiro ponto
     * @param x2 coordenada horizontal do segundo ponto
     * @param y2 coordenada vertical do segundo ponto
     */
    private void wall(GraphicsContext graphics, double x1, double y1, double x2, double y2) {
        graphics.setLineCap(StrokeLineCap.ROUND);
        graphics.setStroke(WALL);
        graphics.setLineWidth(6);
        graphics.strokeLine(x1, y1, x2, y2);

        graphics.setStroke(WALL_EDGE);
        graphics.setLineWidth(1.4);
        graphics.strokeLine(x1, y1, x2, y2);
    }

    /**
     * Identifica e representa visualmente as passagens que se encontram
     * bloqueadas para o jogador atual.
     *
     * @param graphics contexto gráfico utilizado para desenhar
     * @param game estado atual do jogo
     * @param tiles lista de casas do tabuleiro
     */
    private void drawBlockedPassages(GraphicsContext graphics, Game game, List<Tile> tiles) {
        Board board = game.getBoard();
        Player current = game.getCurrentPlayer();
        graphics.setStroke(Color.web("#bd385d"));
        graphics.setLineWidth(5);
        graphics.setLineCap(StrokeLineCap.ROUND);

        for (Tile tile : tiles) {
            for (Tile neighbour : board.getNeighbours(tile)) {
                if (board.canMove(tile, neighbour, current)) {
                    continue;
                }

                double x = left(tile);
                double y = top(tile);

                if (neighbour.getColumn() == tile.getColumn() + 1) {
                    graphics.strokeLine(x + STEP, y + 6, x + STEP, y + STEP - 6);
                } else if (neighbour.getRow() == tile.getRow() + 1) {
                    graphics.strokeLine(x + 6, y + STEP, x + STEP - 6, y + STEP);
                }
            }
        }
    }

    /**
     * Cria o botão gráfico correspondente a uma casa do labirinto,
     * incluindo a sua identificação, elementos visuais e jogadores presentes.
     *
     * @param game           estado atual do jogo
     * @param tile           casa representada pelo botão
     * @param available      indica se a casa está disponível para movimento
     * @param onMove         ação executada quando a casa é selecionada
     * @param shownPositions
     * @return botão configurado para representar a casa
     */
    private Button createTileButton(Game game, Tile tile, boolean available,
                                    Consumer<Tile> onMove, Map<Player, Tile> shownPositions) {
        int size = STEP - 6;
        Button button = new Button();
        button.setMinSize(size, size);
        button.setPrefSize(size, size);
        button.setMaxSize(size, size);
        button.setDisable(!available);
        button.setFocusTraversable(available);
        button.setAccessibleText(tile.getLabel());
        button.setTooltip(new Tooltip(tile.getLabel()));
        button.setOnAction(event -> onMove.accept(tile));

        String transparent = "-fx-background-color: transparent; -fx-padding: 0; -fx-opacity: 1;";

        if (available) {
            String highlight = transparent
                    + "-fx-border-color: #7130cf;"
                    + "-fx-border-width: 2.5;"
                    + "-fx-border-radius: 7;"
                    + "-fx-background-radius: 7;"
                    + "-fx-cursor: hand;";

            button.setStyle(highlight);
            button.setOnMouseEntered(event -> button.setStyle(
                    highlight + "-fx-background-color: rgba(113,48,207,0.22);"));
            button.setOnMouseExited(event -> button.setStyle(highlight));
        } else {
            button.setStyle(transparent);
        }

        StackPane content = new StackPane();
        content.setMouseTransparent(true);

        if (tile instanceof HelpTile || tile instanceof AttackTile) {
            content.getChildren().add(cardDrawing(tile instanceof HelpTile));
        } else if (tile instanceof StarTile || tile instanceof TrapTile) {
            content.getChildren().add(specialDrawing(tile instanceof StarTile));
        } else if (tile instanceof StartTile || tile instanceof ExitTile) {
            Label label = new Label(tile instanceof StartTile ? "INÍCIO" : "SAÍDA");
            label.setStyle("-fx-text-fill: #245743; -fx-font-size: 8; -fx-font-weight: bold;");
            StackPane.setAlignment(label, Pos.TOP_CENTER);
            content.getChildren().add(label);
        }

        HBox pieces = new HBox(2);
        pieces.setAlignment(Pos.CENTER);
        List<Player> players = game.getPlayers();

        for (int index = 0; index < players.size(); index++) {
            Player player = players.get(index);
            if (shownPositions.getOrDefault(player, player.getPosition()) == tile) {
                pieces.getChildren().add(piece(index));
            }
        }

        if (!pieces.getChildren().isEmpty()) {
            pieces.setMaxHeight(USE_PREF_SIZE);
            StackPane.setAlignment(pieces, Pos.BOTTOM_CENTER);
            content.getChildren().add(pieces);
        }

        button.setGraphic(content);
        return button;
    }

    /**
     * Desenha graficamente uma carta de ajuda ou de ataque.
     *
     * @param help indica se a carta representada é de ajuda;
     *             caso contrário, representa uma carta de ataque
     * @return elemento gráfico com a representação da carta
     */
    private Canvas cardDrawing(boolean help) {
        Canvas canvas = new Canvas(25, 26);
        GraphicsContext graphics = canvas.getGraphicsContext2D();

        Color front = help ? Color.web("#bce6ce") : Color.web("#f4c6df");
        Color back = help ? Color.web("#6cab91") : Color.web("#ba648f");
        Color ink = help ? Color.web("#245743") : Color.web("#723151");

        graphics.setFill(back);
        graphics.fillRoundRect(2, 5, 16, 20, 5, 5);
        graphics.setFill(front);
        graphics.fillRoundRect(6, 2, 16, 20, 5, 5);

        graphics.setStroke(ink);
        graphics.setLineWidth(1.2);
        graphics.strokeRoundRect(6, 2, 16, 20, 5, 5);

        graphics.setFill(ink);
        graphics.setFont(Font.font("System", FontWeight.BOLD, 18));
        graphics.setTextAlign(TextAlignment.CENTER);
        graphics.setTextBaseline(VPos.CENTER);
        graphics.setFont(Font.font("System", FontWeight.BOLD, 18));
        graphics.fillText(help ? "*" : "⚔", 14, 12.5);

        return canvas;
    }

    /**
     * Desenha um elemento especial do tabuleiro, sob a forma
     * de uma estrela ou de uma armadilha.
     *
     * @param star indica se deve ser desenhada uma estrela;
     *             caso contrário, é desenhada uma armadilha
     * @return elemento gráfico com a representação do elemento especial
     */
    private Canvas specialDrawing(boolean star) {
        Canvas canvas = new Canvas(25, 25);
        GraphicsContext graphics = canvas.getGraphicsContext2D();
        graphics.setStroke(INK);
        graphics.setLineWidth(1.3);

        if (star) {
            double[] x = {12.5, 15, 23, 17, 19, 12.5, 6, 8, 2, 10};
            double[] y = {2, 9, 9, 14, 22, 18, 22, 14, 9, 9};

            graphics.setFill(Color.web("#f8bd46"));
            graphics.fillPolygon(x, y, x.length);
            graphics.strokePolygon(x, y, x.length);
        } else {
            double[] x = {12.5, 23, 2};
            double[] y = {3, 22, 22};

            graphics.setFill(Color.web("#e48d62"));
            graphics.fillPolygon(x, y, x.length);
            graphics.strokePolygon(x, y, x.length);
            graphics.setLineWidth(2);
            graphics.strokeLine(12.5, 9, 12.5, 15);
            graphics.setFill(INK);
            graphics.fillOval(11.5, 17, 2, 2);
        }

        return canvas;
    }

    /**
     * Cria a representação gráfica de um jogador, identificando-o por um número e de uma cor.

     * @param index índice do jogador na lista de jogadores
     * @return etiqueta gráfica que representa o jogador
     */
    private Label piece(int index) {
        Label piece = new Label(Integer.toString(index + 1));
        piece.setMinSize(12, 12);
        piece.setPrefSize(12, 12);
        piece.setAlignment(Pos.CENTER);
        piece.setStyle(
                "-fx-background-color: " + (index == 0 ? "#7140d2" : "#c3326a") + ";"
                        + "-fx-background-radius: 14;"
                        + "-fx-border-color: #fff1ff;"
                        + "-fx-border-radius: 14;"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 8;"
                        + "-fx-font-weight: bold;"
        );
        return piece;
    }

    /**
     * Obtém a casa localizada numa determinada posição da matriz,
     * verificando se as coordenadas são válidas.
     *
     * @param positions matriz de posições do tabuleiro
     * @param row índice da linha
     * @param column índice da coluna
     * @return casa existente nessa posição ou null, caso esteja fora
     *         dos limites ou não exista uma casa nessa posição
     */
    private Tile tileAt(Tile[][] positions, int row, int column) {
        if (row < 0 || column < 0
                || row >= positions.length || column >= positions[row].length) {
            return null;
        }
        return positions[row][column];
    }

    /**
     * Calcula a coordenada horizontal de uma casa no desenho do labirinto.
     *
     * @param tile casa cuja posição horizontal será calculada
     * @return coordenada horizontal da casa
     */
    private double left(Tile tile) {
        return MARGIN + tile.getColumn() * STEP;
    }

    /**
     * Calcula a coordenada vertical de uma casa no desenho do labirinto.
     *
     * @param tile casa cuja posição vertical será calculada
     * @return coordenada vertical da casa
     */
    private double top(Tile tile) {
        return MARGIN + tile.getRow() * STEP;
    }
}