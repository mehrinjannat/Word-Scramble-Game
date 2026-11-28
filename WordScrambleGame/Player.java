package WordScrambleGame;


public class Player {

    private String name;
    private int score;

    // Constructor
    public Player(String name) {
        this.name = name;
        score = 0;
    }

    // Get player name
    public String getName() {
        return name;
    }

    // Get player score
    public int getScore() {
        return score;
    }

    // Increase score
    public void addPoints(int points) {
        score = score + points;
    }
}

