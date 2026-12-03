package Trixit;
import java.util.List;

public class Computer extends Player {
    public Computer(String name, int position, List<Card> hand, Score score) {
        super(name, position, hand, score);
    }

    boolean automaticMove()
   {
       return true;
   }
}


