package Trixit;

import java.util.List;
import java.util.Map;

public class Board {
    private int size;
    private List<Tile> tile;

    //region Getters e Setters
    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<Tile> getTile() {
        return tile;
    }

    public void setTile(List<Tile> tile) {
        this.tile = tile;
    }
    //endregion

    private final Map<Integer, List<Integer>> connections = Map.of(
            0, List.of(1, 2, 3),
            1, List.of(0, 4),
            2, List.of(0, 5),
            3, List.of(0, 7),
            4, List.of(1, 6),
            5, List.of(2, 6),
            6, List.of(4, 5),
            7, List.of(3)
    );

    public Board() {
        tile = List.of(
                new StartTile(0, false, 0, "S", "Entrada"),
                new StarTile(1, false, 1, "★", "Estrela"),
                new TrapTile(2, false, 2, "!", "Armadilha"),
                new NormalTile(3, false, 3, ".", "Casa 3"),
                new NormalTile(4, false, 4, ".", "Casa 4"),
                new NormalTile(5, false, 5, ".", "Casa 5"),
                new ExitTile(6, false, 6, "E", "Saída"),
                new NormalTile(7, false, 7, ".", "Beco sem saída")
        );
        size = tile.size();
    }

    public Tile getTileAt(int position) {
        return tile.get(position);
    }

    public List<Integer> getNeighbours(int position) {
        return connections.getOrDefault(position, List.of());
    }
}
