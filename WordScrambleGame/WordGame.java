package WordScrambleGame;


public class WordGame {

    private String[] scrambledWords = {
            "PPLAE", "SUOHE", "DENGRA", "TANLEP", "HOOSCL",
            "RETUCOMP", "WOLFRE", "KETRAM", "GRAONE", "RABYIRL"
    };

    private String[] correctWords = {
            "APPLE", "HOUSE", "GARDEN", "PLANET", "SCHOOL",
            "COMPUTER", "FLOWER", "MARKET", "ORANGE", "LIBRARY"
    };

    private int currentRound = 0;

    // Get the scrambled word
    public String getNextWord() {

        return scrambledWords[currentRound];
    }

    // Check the player's answer
    public boolean checkAnswer(String answer) {

        if (answer.trim().equalsIgnoreCase(
                correctWords[currentRound])) {

            currentRound++;
            return true;
        }

        return false;
    }

    // Get current round number
    public int getRoundNumber() {
        return currentRound + 1;
    }

    // Check whether all rounds are completed
    public boolean isFinished() {
        return currentRound == scrambledWords.length;
    }

    // Reset the game
    public void resetGame() {
        currentRound = 0;
    }

    // Get completed rounds
    public int getRoundsCompleted() {
        return currentRound;
    }
}

