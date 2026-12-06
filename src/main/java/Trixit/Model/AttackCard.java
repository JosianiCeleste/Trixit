package Trixit.Model;

import java.util.concurrent.ThreadLocalRandom;
/**
 * Representa uma carta de ataque do jogo Trixit.
 * Esta classe herda de Card e permite aplicar efeitos negativos
 * ao adversário, como recuar, perder um turno, bloquear uma passagem
 * ou perder pontos.
 */
public class AttackCard extends Card {
    /** Tipo de ataque associado à carta. */
    private final AttackType type;
    /**
     * Cria uma carta de ataque do tipo indicado.

     * Inicializa também o nome e a descrição da carta através
     * dos dados definidos no respetivo tipo de ataque.
     *
     * @param type representa o tipo de ataque associado à carta
     */
    public AttackCard(AttackType type) {
        super(type.getName(), type.getDescription());
        this.type = type;
    }
    /**
     * Atribui aleatoriamente uma carta de ataque com base no enum
     * Seleciona um dos tipos de ataque disponíveis e devolve
     * uma nova carta correspondente.
     *
     * @return uma nova carta de ataque aleatória
     */
    public static AttackCard random() {
        AttackType[] types = AttackType.values();
        return new AttackCard(types[ThreadLocalRandom.current().nextInt(types.length)]);
    }

    /**
     * Obtém o tipo de ataque associado à carta.
     *
     * @return tipo de ataque da carta
     */
    public AttackType getType() {
        return type;
    }

    /**
     * Executa o efeito da carta de ataque sobre o adversário.

     * O efeito aplicado depende do tipo de ataque:
     * recuar duas casas, perder o próximo turno, bloquear uma passagem
     * ou retirar cinco pontos da pontuação do adversário.
     *
     * @param user jogador que utiliza a carta
     * @param opponent jogador afetado pelo ataque
     * @param game partida atual, utilizada para aplicar os efeitos do jogo
     */
    @Override
    public void executeEffect(Player user, Player opponent, Game game) {
        switch (type) {
            case RETREAT -> opponent.retreat();
            case SKIP -> opponent.setSkipNextTurn(true);
            case BLOCK -> game.blockPassageFor(opponent);
            case STEAL -> opponent.getScore().subtract(5);
        }
    }
}