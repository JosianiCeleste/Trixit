package Trixit;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Player first = new Player();
        first.setName("Jogador 1");

        Player second = new Player(

        );
        second.setName("Jogador 2");

        Game game = new Game();
        game.start(first, second);

        System.out.println("TRIXIT");
        System.out.println("Entrada: 0 | Saída: 6 | Beco sem saída: 7");


        try (Scanner scanner = new Scanner(System.in)) {
            while (!game.isFinished()) {
                Player current = game.getCurrentPlayer();

                System.out.println();
                System.out.println(current.getName() + " está na casa "
                        + current.getPosition() + ".");
                System.out.print("Carrega em Enter para lançar o dado. ");

                if (!scanner.hasNextLine()) {
                    return;
                }
                scanner.nextLine();

                System.out.println("Saiu " + game.rollDice() + ".");
                System.out.println("Destinos disponíveis: " + game.getAvailableMoves());

                boolean moved = false;
                while (!moved) {
                    System.out.print("Escolhe o número da casa: ");

                    if (!scanner.hasNextLine()) {
                        return;
                    }

                    String input = scanner.nextLine().trim();
                    try {
                        int destination = Integer.parseInt(input);
                        moved = game.moveTo(destination);

                        if (moved) {
                            Tile landedTile = game.getBoard().getTileAt(destination);
                            System.out.println(current.getName() + " chegou a: " + landedTile.getLabel());
                            System.out.println("Pontuação: " + current.getScore().getCurrentPoints());
                            System.out.println("Cartas: ");
                            for (Card card : current.getHand()) {
                                System.out.println(" - " + card.getName() + ": " + card.getDescription());
                            }
                        } else {
                            System.out.println("Escolhe uma casa da lista de destinos.");
                        }

                    } catch (NumberFormatException exception) {
                        System.out.println("Escreve o número de uma casa.");
                    }
                }
            }
        }

        Player winner = game.getWinner();
        System.out.println(winner.getName() + " ganhou com "
                + winner.getScore().getCurrentPoints() + " pontos!");
    }
}