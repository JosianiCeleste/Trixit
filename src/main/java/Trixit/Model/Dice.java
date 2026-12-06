package Trixit.Model;

import java.util.Random;

/** Representa o dado utilizado no jogo. */
public class Dice {
    private static final int SIDES = 6;
    private final Random random = new Random();

    /** Gera um valor aleatório entre 1 e 6. */
    public int roll() {
        return random.nextInt(SIDES) + 1;
    }
}