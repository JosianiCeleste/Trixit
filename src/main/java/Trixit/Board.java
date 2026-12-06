package Trixit;

/** Classes importadas */
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Representa o tabuleiro e gere as ligações entre as suas casas. */
public class Board {
    private final List<Tile> tiles = new ArrayList<>();
    private final Map<Tile, List<Tile>> connections = new LinkedHashMap<>();
    private final Map<Player, List<Tile>> blockedPassages = new HashMap<>();

    private final StartTile start;
    private final ExitTile exit;

    /** Cria o tabuleiro conforme o nível de dificuldade. */
    public Board(DifficultyLevel level) {
        if (level.getRows() == 5) {
            start = add(new StartTile(8, 5));
            exit = add(new ExitTile(0, 5));
            buildHard();
        } else {
            start = add(new StartTile(4, 0));
            exit = add(new ExitTile(4, 10));

            if (level.getRows() == 4) {
                buildMedium();
            } else {
                buildEasy();
            }
        }
    }

    private void buildEasy() {
        Tile fork = add(new NormalTile(4, 1));
        Tile junction = add(new NormalTile(4, 9));
        connect(start, fork);
        connect(junction, exit);

        List<Tile> upper = addCorridor(fork, new int[][] {
                {3, 1}, {3, 0}, {2, 0}, {1, 0}, {0, 0}, {0, 1}, {0, 2},
                {1, 2}, {2, 2}, {3, 2}, {3, 3}, {3, 4},
                {2, 4}, {1, 4}, {0, 4}, {0, 5}, {0, 6},
                {1, 6}, {2, 6}, {3, 6}, {3, 7}, {3, 8},
                {2, 8}, {1, 8}, {0, 8}, {0, 9}, {0, 10},
                {1, 10}, {2, 10}, {3, 10}, {3, 9}
        });

        List<Tile> lower = addCorridor(fork, new int[][] {
                {5, 1}, {5, 0}, {6, 0}, {7, 0}, {8, 0}, {8, 1}, {8, 2},
                {7, 2}, {6, 2}, {5, 2}, {5, 3}, {5, 4},
                {6, 4}, {7, 4}, {8, 4}, {8, 5}, {8, 6},
                {7, 6}, {6, 6}, {5, 6}, {5, 7}, {5, 8},
                {6, 8}, {7, 8}, {8, 8}, {8, 9}, {8, 10},
                {7, 10}, {6, 10}, {5, 10}, {5, 9}
        });

        connect(upper.getLast(), junction);
        connect(lower.getLast(), junction);

        addCorridor(fork, new int[][] {
                {4, 2}, {4, 3}, {4, 4}, {4, 5}, {4, 6}, {4, 7}, {4, 8}
        });
    }

    private void buildMedium() {
        Tile fork = add(new NormalTile(4, 1));
        Tile junction = add(new NormalTile(4, 9));
        connect(start, fork);
        connect(junction, exit);

        List<Tile> upper = addCorridor(fork, new int[][] {
                {3, 1}, {3, 2}, {3, 3}, {3, 4}, {3, 5}, {3, 6}, {3, 7},
                {2, 7}, {2, 6}, {2, 5}, {2, 4}, {2, 3}, {2, 2},
                {1, 2}, {1, 3}, {1, 4}, {1, 5}, {1, 6}, {1, 7},
                {1, 8}, {1, 9}, {2, 9}, {3, 9}
        });

        List<Tile> lower = addCorridor(fork, new int[][] {
                {5, 1}, {5, 2}, {5, 3}, {5, 4}, {5, 5},
                {6, 5}, {6, 4}, {6, 3}, {6, 2},
                {7, 2}, {7, 3}, {7, 4}, {7, 5}, {7, 6},
                {7, 7}, {7, 8}, {6, 8}, {6, 9}, {5, 9}
        });

        connect(upper.getLast(), junction);
        connect(lower.getLast(), junction);

        addCorridor(upper.get(3), new int[][] {
                {4, 4}, {4, 5}, {4, 6}, {4, 7}
        });

        addCorridor(lower.get(11), new int[][] {
                {8, 4}, {8, 5}, {8, 6}, {8, 7}
        });
    }

    private void buildHard() {
        Tile fork = add(new NormalTile(7, 5));
        Tile junction = add(new NormalTile(1, 5));
        connect(start, fork);
        connect(junction, exit);

        List<Tile> left = addCorridor(fork, new int[][] {
                {7, 4}, {7, 3}, {7, 2}, {7, 1}, {7, 0},
                {6, 0}, {5, 0}, {5, 1}, {5, 2}, {5, 3}, {5, 4},
                {4, 4}, {3, 4}, {3, 3}, {3, 2}, {3, 1}, {3, 0},
                {2, 0}, {1, 0}, {1, 1}, {1, 2}, {1, 3}, {1, 4}
        });

        List<Tile> right = addCorridor(fork, new int[][] {
                {7, 6}, {7, 7}, {7, 8}, {7, 9}, {7, 10},
                {6, 10}, {5, 10}, {5, 9}, {5, 8}, {5, 7}, {5, 6},
                {4, 6}, {3, 6}, {3, 7}, {3, 8}, {3, 9}, {3, 10},
                {2, 10}, {1, 10}, {1, 9}, {1, 8}, {1, 7}, {1, 6}
        });

        connect(left.getLast(), junction);
        connect(right.getLast(), junction);

        addCorridor(fork, new int[][] {
                {6, 5}, {5, 5}, {4, 5}, {3, 5}, {2, 5}
        });

        addCorridor(left.get(8), new int[][] {
                {6, 2}, {6, 3}, {6, 4}
        });

        addCorridor(right.get(14), new int[][] {
                {2, 8}, {2, 7}, {2, 6}
        });
    }


    /** Adiciona um novo corredor ao tabuleiro. */
    private List<Tile> addCorridor(Tile origin, int[][] positions) {
        List<Tile> corridor = new ArrayList<>();
        Tile previous = origin;

        for (int[] position : positions) {
            int row = position[0];
            int column = position[1];

            Tile tile = switch ((row * 3 + column) % 8) {
                case 0 -> new StarTile(row, column);
                case 1 -> new HelpTile(row, column);
                case 2 -> new AttackTile(row, column);
                case 3 -> new TrapTile(row, column);
                default -> new NormalTile(row, column);
            };

            add(tile);
            connect(previous, tile);
            corridor.add(tile);
            previous = tile;
        }

        return corridor;
    }

    /** Adiciona uma casa ao tabuleiro. */
    private <T extends Tile> T add(T tile) {
        tiles.add(tile);
        connections.put(tile, new ArrayList<>());
        return tile;
    }
    /** Liga duas casas do tabuleiro. */
    private void connect(Tile first, Tile second) {
        connections.get(first).add(second);
        connections.get(second).add(first);
    }

    /** Devolve a casa inicial. */
    public StartTile getStartTile() {
        return start;
    }

    /** Devolve a casa de saída. */
    public ExitTile getExitTile() {
        return exit;
    }

    /** Devolve a lista de casas do tabuleiro. */
    public List<Tile> getTiles() {
        return List.copyOf(tiles);
    }

    /** Devolve as casas vizinhas de uma determinada casa. */
    public List<Tile> getNeighbours(Tile tile) {
        return List.copyOf(connections.getOrDefault(tile, List.of()));
    }
    /** Verifica se é possível mover-se entre duas casas. */
    public boolean canMove(Tile origin, Tile destination, Player player) {
        if (!connections.getOrDefault(origin, List.of()).contains(destination)) {
            return false;
        }

        List<Tile> blocked = blockedPassages.get(player);
        return blocked == null
                || !(blocked.contains(origin) && blocked.contains(destination));
    }
    /** Bloqueia a passagem entre duas casas para um jogador. */
    public void blockPassage(Tile origin, Tile destination, Player player) {
        if (canMove(origin, destination, player)) {
            blockedPassages.put(player, List.of(origin, destination));
        }
    }
    /** Remove o bloqueio de passagem de um jogador. */
    void clearBlock(Player player) {
        blockedPassages.remove(player);
    }

    /** Calcula os caminhos disponíveis a partir de uma casa, até ao limite indicado. */
    Map<Tile, List<Tile>> pathsFrom(Tile origin, Player player, int limit) {
        Map<Tile, List<Tile>> paths = new LinkedHashMap<>();
        ArrayDeque<Tile> queue = new ArrayDeque<>();

        paths.put(origin, List.of());
        queue.add(origin);

        while (!queue.isEmpty()) {
            Tile tile = queue.removeFirst();
            List<Tile> path = paths.get(tile);

            if (tile == exit || path.size() >= limit) {
                continue;
            }

            for (Tile neighbour : getNeighbours(tile)) {
                if (!paths.containsKey(neighbour) && canMove(tile, neighbour, player)) {
                    List<Tile> nextPath = new ArrayList<>(path);
                    nextPath.add(neighbour);
                    paths.put(neighbour, nextPath);
                    queue.addLast(neighbour);
                }
            }
        }

        paths.remove(origin);
        return paths;
    }
}