
package puzzles;

import java.util.ArrayList;

public class Puzzle
{
    private String puzzleId;
    private String question;
    private String answer;
    private String hint;

    private ArrayList<String> unlockedClueIds;

    private boolean solved;
    private int attempts;

    // Constructor
    public Puzzle(String puzzleId, String question,
                  String answer, String hint,
                  ArrayList<String> unlockedClueIds)
    {
        this.puzzleId = puzzleId;
        this.question = question;
        this.answer = answer;
        this.hint = hint;

        this.unlockedClueIds =
            new ArrayList<String>(unlockedClueIds);

        this.solved = false;
        this.attempts = 0;
    }

    // Getters
    public String getPuzzleId()
    {
        return puzzleId;
    }

    public String getQuestion()
    {
        return question;
    }

    public String getHint()
    {
        return hint;
    }

    public int getAttempts()
    {
        return attempts;
    }

    public ArrayList<String> getUnlockedClueIds()
    {
        return new ArrayList<String>(unlockedClueIds);
    }

    public boolean isSolved()
    {
        return solved;
    }

    // Check player's answer
    public boolean checkAnswer(String userAnswer)
    {
        if (solved || userAnswer == null)
        {
            return false;
        }

        attempts++;

        if (answer.equalsIgnoreCase(userAnswer.trim()))
        {
            solved = true;
            return true;
        }

        return false;
    }
}