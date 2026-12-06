package Trixit.Model;

/** Classe base das cartas do jogo. */
public abstract class Card {
    private final String name;
    private final String description;

    /** Inicializa uma carta com o respetivo nome e descrição. */
    protected Card(String name, String description) {
        this.name = name;
        this.description = description;
    }
    /** Devolve o nome da carta. */
    public String getName() {
        return name;
    }

    /** Devolve a descrição da carta. */
    public String getDescription() {
        return description;
    }

    /** Executa o efeito específico da carta. */
    public abstract void executeEffect(Player user, Player opponent, Game game);
}