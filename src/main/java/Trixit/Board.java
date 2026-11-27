package Trixit;

import java.util.List;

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
}
