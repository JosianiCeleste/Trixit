package Trixit;

import java.util.List;

public class Player {
    private String name;
    private int position;
    private List<Card>hand;
    private Score score;

    public Player(String name, int position, List<Card> hand, Score score) {
        this.name = name;
        this.position = position;
        this.hand = hand;
        this.score = score;
    }

    //region Getters e Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name==null)
        {
            throw new IllegalArgumentException("Please add a valid name");
        }
        else{
            this.name = name;
        }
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
