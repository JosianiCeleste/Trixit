package Trixit.Model;

/**
        * Representa uma casa de ataque no tabuleiro do jogo Trixit.
        * Quando um jogador cai nesta casa, é revelada uma carta de ataque,
        * cujo efeito poderá prejudicar um dos jogadores.
 */
public class AttackTile extends Tile {
    /**
     * Cria uma casa de ataque nas coordenadas indicadas.
     *
     * @param row linha onde a casa se encontra no tabuleiro
     * @param column coluna onde a casa se encontra no tabuleiro
     */
    public AttackTile(int row, int column) {
        super(row, column);
    }
    /**
     * Devolve o símbolo que representa visualmente a casa de ataque.
     *
     * @return símbolo de uma espada
     */

    @Override
    public String getSymbol() {
        return "⚔";
    }

    /**
     * Devolve o nome da casa de ataque.
     *
     * @return designação "Ataque"
     */
    @Override
    public String getLabel() {
        return "Ataque";
    }

    /**
     * Aplica o efeito da casa de ataque, revelando uma carta de ataque
     * escolhida aleatoriamente.
     *
     * @param player jogador que ativou a casa
     * @param game   instância do jogo onde o efeito é aplicado
     */
    @Override
    protected void applyEffect(Player player, Game game) {
        game.reveal(AttackCard.random());
    }
}
