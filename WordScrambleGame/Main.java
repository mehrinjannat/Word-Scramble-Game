package WordScrambleGame;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private JTextField nameField;
    private JTextField answerField;

    private JLabel roundLabel;
    private JLabel scoreLabel;
    private JLabel scrambledLabel;
    private JLabel feedbackLabel;

    private JLabel resultLabel;
    private JLabel finalScoreLabel;

    private Player player;
    private WordGame game;

    public Main() {

        game = new WordGame();

        setTitle("Word Scramble Game");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        createWelcomeScreen();
        createGameScreen();
        createResultScreen();

        add(mainPanel);

        cardLayout.show(mainPanel, "WELCOME");

        setVisible(true);
    }

    // Welcome screen
    private void createWelcomeScreen() {

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(40, 60, 40, 60));

        JLabel title = new JLabel(
                "WORD SCRAMBLE", JLabel.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 30));

        JLabel instruction = new JLabel(
                "Enter your name to start the game",
                JLabel.CENTER);

        nameField = new JTextField();

        JButton startButton = new JButton("Start Game");

        panel.add(title);
        panel.add(instruction);
        panel.add(nameField);
        panel.add(startButton);

        startButton.addActionListener(e -> startGame());

        mainPanel.add(panel, "WELCOME");
    }

    // Game screen
    private void createGameScreen() {

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(30, 60, 30, 60));

        roundLabel = new JLabel("", JLabel.CENTER);
        scoreLabel = new JLabel("", JLabel.CENTER);

        scrambledLabel = new JLabel("", JLabel.CENTER);
        scrambledLabel.setFont(
                new Font("Arial", Font.BOLD, 32));

        answerField = new JTextField();

        JButton submitButton = new JButton("Submit Answer");

        feedbackLabel = new JLabel("", JLabel.CENTER);

        panel.add(roundLabel);
        panel.add(scoreLabel);
        panel.add(scrambledLabel);
        panel.add(answerField);
        panel.add(submitButton);
        panel.add(feedbackLabel);

        submitButton.addActionListener(e -> checkAnswer());

        answerField.addActionListener(e -> checkAnswer());

        mainPanel.add(panel, "GAME");
    }

    // Result screen
    private void createResultScreen() {

        JPanel panel = new JPanel(new GridLayout(5, 1, 5, 5));

        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 40, 15, 40));

        resultLabel = new JLabel("", JLabel.CENTER);
        resultLabel.setFont(
                new Font("Arial", Font.BOLD, 20));

        finalScoreLabel = new JLabel("", JLabel.CENTER);
        finalScoreLabel.setFont(
                new Font("Arial", Font.BOLD, 20));

        JButton playAgainButton = new JButton("Play Again");
        JButton exitButton = new JButton("Exit");

        panel.add(resultLabel);
        panel.add(finalScoreLabel);
        panel.add(new JLabel(""));
        panel.add(playAgainButton);
        panel.add(exitButton);

        playAgainButton.addActionListener(e -> {
            nameField.setText("");
            cardLayout.show(mainPanel, "WELCOME");
        });

        exitButton.addActionListener(e -> System.exit(0));

        mainPanel.add(panel, "RESULT");
    }

    // Start a new game
    private void startGame() {

        String name = nameField.getText().trim();

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please enter your name.");

            return;
        }

        player = new Player(name);

        game.resetGame();

        showNextWord();

        cardLayout.show(mainPanel, "GAME");
    }

    // Display the next word
    private void showNextWord() {

        roundLabel.setText(
                "Round " + game.getRoundNumber() + " / 10");

        scoreLabel.setText(
                "Score: " + player.getScore());

        scrambledLabel.setText(
                game.getNextWord());

        answerField.setText("");

        feedbackLabel.setText("Unscramble the letters!");
    }

    // Check the answer
    private void checkAnswer() {

        String answer = answerField.getText();

        if (game.checkAnswer(answer)) {

            player.addPoints(10);

            if (game.isFinished()) {

                showResult();

            } else {

                JOptionPane.showMessageDialog(
                        this, "Correct! Well done!");

                showNextWord();
            }

        } else {

            feedbackLabel.setText(
                    "Incorrect! Please try again.");

            answerField.setText("");
        }
    }

    // Display final result
    private void showResult() {

        finalScoreLabel.setText(
                "Final Score: " + player.getScore() + " / 100");

        resultLabel.setText(
                "<html><center>CONGRATULATIONS!<br>"
                        + "You completed all 10 rounds correctly!<br>"
                        + "You're a Word Scramble Master!</center></html>");

        cardLayout.show(mainPanel, "RESULT");
    }

    public static void main(String[] args) {

        new Main();
    }
}
