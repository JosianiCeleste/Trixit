package Trixit;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Player {
    private  String name;
    private Tile position;
    private final List<Card> hand = new ArrayList<>();
    private Score score = new Score();
    public static final int MAX_CARDS = 3;
    private final ScoreRecord scoreRecord = new ScoreRecord();
    private boolean skipNextTurn;
    private final List<Tile> path = new ArrayList<>();
    private final Set<Tile> activatedTiles = new HashSet<>();

    public Player(String name) {
        this.name = name;
    }

    public Player() {

    }

      public boolean addCard(Card card) {
        if (hand.size() >= MAX_CARDS) {
            return false;
        }
        hand.add(card);
        return true;
    }

    //region Getters e Setters
    public String getName() {
        return name;
    }
    public Tile getPosition() {
        return position;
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





    public Score getScore() {
        return score;
    }

    public ScoreRecord getScoreRecord() {
        return scoreRecord;
    }

    public List<Card> getHand() {
        return List.copyOf(hand);
    }

    public boolean receiveCard(Card card) {
        if (card == null || hand.size() >= 3) {
            return false;
        }
        hand.add(card);
        return true;
    }

    boolean removeCard(Card card) {
        return hand.remove(card);
    }

    boolean isSkipping() {
        return skipNextTurn;
    }

    void setSkipNextTurn(boolean skip) {
        skipNextTurn = skip;
    }

    boolean activate(Tile tile) {
        return activatedTiles.add(tile);
    }

    void startLevel(Tile start) {
        score = new Score();
        hand.clear();
        path.clear();
        activatedTiles.clear();
        skipNextTurn = false;
        walk(List.of(start));
    }

    void walk(List<Tile> steps) {
        path.addAll(steps);
        position = path.get(path.size() - 1);
    }

    void retreat() {
        int destination = Math.max(0, path.size() - 3);
        path.subList(destination + 1, path.size()).clear();
        position = path.get(destination);
    }
}