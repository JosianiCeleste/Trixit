package Trixit;

import java.util.HashSet;
import java.util.Set;

public abstract class Tile {
    private int id;
    private boolean activated;
    private int position;
    private String symbol;
    private String label;

    public Tile(int id, boolean activated, int position, String symbol, String label) {
        this.id = id;
        this.activated = activated;
        this.position = position;
        this.symbol = symbol;
        this.label = label;
    }
    private final boolean [] open= new boolean[6];
    public boolean isOpen(int direction)
    {
        return open[direction];
    }

    public void setOpen(int direction, boolean value)
    {
        open[direction]=value;

    }
    private final Set<Player> activatedBy = new HashSet<>();

    //Efeito das casas
    public void activateEffect(Player player) {
        if (activatedBy.add(player))
        {
            applyEffect(player);
        }
    }
    protected void applyEffect(Player player) { }

    //region Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isActivated() {
        return activated;
    }

    public void setActivated(boolean activated) {
        this.activated = activated;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
    //endregion
}
