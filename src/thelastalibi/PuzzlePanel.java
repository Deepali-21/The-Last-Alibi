
package thelastalibi;

import puzzles.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class PuzzlePanel extends JPanel {

    private GameWindow window;
    private Game gameLogic;

    private String currentPuzzleId;

    private JLabel titleLabel;
    private JLabel questionLabel;
    private JLabel attemptsLabel;
    private JLabel feedbackLabel;

    private JTextField answerField;

    private JTextArea hintArea;
    private JTextArea rewardArea;

    private JButton submitButton;
    private JButton hintButton;

    private final Color backgroundColor =
        new Color(30, 25, 25);

    private final Color panelColor =
        new Color(45, 35, 35);

    private final Color goldColor =
        new Color(230, 195, 135);

    // Constructor
    public PuzzlePanel(
        GameWindow window, Game gameLogic) {

        this.window = window;
        this.gameLogic = gameLogic;

        setLayout(new BorderLayout(20, 20));
        setBackground(backgroundColor);

        setBorder(
            BorderFactory.createEmptyBorder(
                30, 100, 30, 100
            )
        );

        // Puzzle title
        titleLabel = new JLabel(
            "PUZZLE",
            SwingConstants.CENTER
        );

        titleLabel.setFont(
            new Font("Serif", Font.BOLD, 32)
        );

        titleLabel.setForeground(goldColor);

        add(titleLabel, BorderLayout.NORTH);

        // Main puzzle content
        JPanel contentPanel = new JPanel();

        contentPanel.setLayout(
            new BoxLayout(
                contentPanel,
                BoxLayout.Y_AXIS
            )
        );

        contentPanel.setBackground(panelColor);

        contentPanel.setBorder(
            BorderFactory.createEmptyBorder(
                20, 30, 20, 30
            )
        );

        // Puzzle question
        questionLabel = new JLabel("");

        questionLabel.setFont(
            new Font("Serif", Font.BOLD, 21)
        );

        questionLabel.setForeground(goldColor);

        questionLabel.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        contentPanel.add(questionLabel);

        contentPanel.add(
            Box.createVerticalStrut(20)
        );

        // Answer input
        answerField = new JTextField(25);

        answerField.setFont(
            new Font("SansSerif", Font.PLAIN, 18)
        );

        answerField.setMaximumSize(
            new Dimension(450, 40)
        );

        answerField.setHorizontalAlignment(
            JTextField.CENTER
        );

        answerField.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        contentPanel.add(answerField);

        contentPanel.add(
            Box.createVerticalStrut(15)
        );

        // Submit and hint buttons
        JPanel buttonPanel = new JPanel(
            new FlowLayout(
                FlowLayout.CENTER, 20, 5
            )
        );

        buttonPanel.setOpaque(false);

        submitButton = createButton(
            "SUBMIT ANSWER"
        );

        hintButton = createButton(
            "GET HINT"
        );

        buttonPanel.add(submitButton);
        buttonPanel.add(hintButton);

        contentPanel.add(buttonPanel);

        // Attempt counter
        attemptsLabel = new JLabel(
            "Attempts: 0"
        );

        attemptsLabel.setForeground(goldColor);

        attemptsLabel.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        contentPanel.add(attemptsLabel);

        contentPanel.add(
            Box.createVerticalStrut(10)
        );

        // Answer feedback
        feedbackLabel = new JLabel(" ");

        feedbackLabel.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        feedbackLabel.setForeground(Color.WHITE);

        contentPanel.add(feedbackLabel);

        contentPanel.add(
            Box.createVerticalStrut(10)
        );

        // Hint display
        hintArea = createTextArea(2);

        contentPanel.add(hintArea);

        contentPanel.add(
            Box.createVerticalStrut(10)
        );

        // Reward display
        rewardArea = createTextArea(5);

        contentPanel.add(
            new JScrollPane(rewardArea)
        );

        add(contentPanel, BorderLayout.CENTER);

        // Back button
        JButton backButton = createButton(
            "BACK TO INVESTIGATION"
        );

        JPanel bottomPanel = new JPanel();

        bottomPanel.setOpaque(false);

        bottomPanel.add(backButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // Button actions
        submitButton.addActionListener(
            e -> submitAnswer()
        );

        hintButton.addActionListener(
            e -> showHint()
        );

        answerField.addActionListener(
            e -> submitAnswer()
        );

        backButton.addActionListener(
            e -> window.showGameScreen()
        );
    }

    // Create styled buttons
    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Serif", Font.BOLD, 14)
        );

        button.setBackground(
            new Color(105, 45, 40)
        );

        button.setForeground(goldColor);

        button.setFocusPainted(false);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
            BorderFactory.createEmptyBorder(
                10, 20, 10, 20
            )
        );

        return button;
    }

    // Create a non-editable text display
    private JTextArea createTextArea(int rows) {

        JTextArea area = new JTextArea(rows, 35);

        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        area.setBackground(panelColor);
        area.setForeground(Color.WHITE);

        area.setFont(
            new Font("SansSerif", Font.PLAIN, 14)
        );

        return area;
    }

    // Load the selected puzzle
    public void loadPuzzle(String puzzleId) {

        Puzzle puzzle =
            gameLogic.getPuzzle(puzzleId);

        if (puzzle == null) {

            JOptionPane.showMessageDialog(
                this,
                "Puzzle not found."
            );

            return;
        }

        currentPuzzleId = puzzleId;

        if ("P1".equals(puzzleId)) {

            titleLabel.setText(
                "THE LOCKED DRAWER"
            );

        } else if ("P2".equals(puzzleId)) {

            titleLabel.setText(
                "THE SECRET BOOKSHELF"
            );
        }

        questionLabel.setText(
            puzzle.getQuestion()
        );

        answerField.setText("");
        hintArea.setText("");
        rewardArea.setText("");
        feedbackLabel.setText(" ");

        feedbackLabel.setForeground(Color.WHITE);

        boolean solved =
            gameLogic.isPuzzleSolved(puzzleId);

        answerField.setEnabled(!solved);
        submitButton.setEnabled(!solved);
        hintButton.setEnabled(!solved);

        updateAttempts();
        showRewards();

        if (solved) {

            feedbackLabel.setForeground(
                new Color(100, 220, 130)
            );

            feedbackLabel.setText(
                "This puzzle has already been solved."
            );
        }
    }

    // Submit the player's answer
    private void submitAnswer() {

        if (currentPuzzleId == null) {
            return;
        }

        if (
            gameLogic.isPuzzleSolved(
                currentPuzzleId
            )
        ) {
            return;
        }

        String answer =
            answerField.getText().trim();

        // Do not count empty input as an attempt
        if (answer.isEmpty()) {

            feedbackLabel.setForeground(
                Color.ORANGE
            );

            feedbackLabel.setText(
                "Please enter an answer."
            );

            return;
        }

        ArrayList<Clue> unlockedClues =
            gameLogic.submitPuzzleAnswer(
                currentPuzzleId,
                answer
            );

        updateAttempts();

        if (
            gameLogic.isPuzzleSolved(
                currentPuzzleId
            )
        ) {

            // Correct answer
            feedbackLabel.setForeground(
                new Color(100, 220, 130)
            );

            feedbackLabel.setText(
                "Correct! Evidence unlocked."
            );

            answerField.setEnabled(false);
            submitButton.setEnabled(false);
            hintButton.setEnabled(false);

            showRewards();

            // Refresh the main game inventory
            window.updateInventory();

            StringBuilder message =
                new StringBuilder(
                    "Puzzle solved!\n\n"
                );

            for (Clue clue : unlockedClues) {

                message.append(
                    clue.getName()
                );

                message.append("\n");

                message.append(
                    clue.getDescription()
                );

                message.append("\n\n");
            }

            JOptionPane.showMessageDialog(
                this,
                message.toString(),
                "Evidence Unlocked",
                JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            // Incorrect answer
            feedbackLabel.setForeground(
                new Color(255, 110, 110)
            );

            feedbackLabel.setText(
                "Incorrect answer. Try again!"
            );

            answerField.selectAll();
            answerField.requestFocusInWindow();
        }
    }

    // Display the existing hint
    private void showHint() {

        if (currentPuzzleId == null) {
            return;
        }

        String hint =
            gameLogic.getPuzzleHint(
                currentPuzzleId
            );

        hintArea.setText("Hint: " + hint);
    }

    // Update the attempt counter
    private void updateAttempts() {

        int attempts =
            gameLogic.getPuzzleAttempts(
                currentPuzzleId
            );

        attemptsLabel.setText(
            "Attempts: " + attempts
        );
    }

    // Display puzzle rewards
    private void showRewards() {

        Puzzle puzzle =
            gameLogic.getPuzzle(
                currentPuzzleId
            );

        if (puzzle == null) {
            return;
        }

        StringBuilder rewards =
            new StringBuilder();

        boolean solved = puzzle.isSolved();

        if (solved) {

            rewards.append(
                "UNLOCKED EVIDENCE\n\n"
            );

        } else {

            rewards.append(
                "LOCKED EVIDENCE\n\n"
            );
        }

        for (
            String clueId :
            puzzle.getUnlockedClueIds()
        ) {

            Clue clue =
                gameLogic.getClue(clueId);

            if (clue != null) {

                rewards.append("- ");
                rewards.append(clue.getName());
                rewards.append("\n");

                if (solved) {

                    rewards.append(
                        clue.getDescription()
                    );

                    rewards.append("\n\n");
                }
            }
        }

        rewardArea.setText(
            rewards.toString()
        );

        rewardArea.setCaretPosition(0);
    }
}
