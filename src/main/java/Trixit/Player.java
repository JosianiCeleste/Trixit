package Trixit;

import java.util.List;
import java.util.ArrayList;

public class Player {
    private String name;
    private int position;
    private List<Card> hand = new ArrayList<>();
    private Score score = new Score();

    //region Getters e Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public List<Card> getHand() {
        return hand;
    }

    public void setHand(List<Card> hand) {
        this.hand = hand;
    }

    public Score getScore() {
        return score;
    }

    public void setScore(Score score) {
        this.score = score;
    }
    //endregion
}
