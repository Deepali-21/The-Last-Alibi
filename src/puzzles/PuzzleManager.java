


package puzzles;

import java.util.ArrayList;
import java.util.HashMap;

public class PuzzleManager
{
    private HashMap<String, Clue> clues;
    private HashMap<String, Puzzle> puzzles;

    // Constructor
    public PuzzleManager(String drawerAnswer,
                         String bookshelfAnswer)
    {
        clues = new HashMap<String, Clue>();
        puzzles = new HashMap<String, Puzzle>();

        createClues();
        createPuzzles(drawerAnswer, bookshelfAnswer);
    }

    // Create all six clues
    private void createClues()
    {
        clues.put("C1", new Clue(
            "C1",
            "Torn Letter",
            "Richard planned to expose financial fraud.",
            "Study"
        ));

        clues.put("C2", new Clue(
            "C2",
            "Photograph",
            "Arthur had access to restricted company documents.",
            "Study"
        ));

        clues.put("C3", new Clue(
            "C3",
            "Hidden Company Ledger",
            "Missing company money was transferred by Arthur.",
            "Library"
        ));

        clues.put("C4", new Clue(
            "C4",
            "Secret Handwritten Note",
            "Arthur was supposed to meet Richard at 9:45 PM.",
            "Library"
        ));

        clues.put("C5", new Clue(
            "C5",
            "Broken Glass",
            "Suggests a struggle occurred.",
            "Study"
        ));

        clues.put("C6", new Clue(
            "C6",
            "Dinner Guest List",
            "Establishes who attended the gathering.",
            "Dining Room"
        ));
    }

    // Create both puzzles
    private void createPuzzles(String drawerAnswer,
                               String bookshelfAnswer)
    {
        ArrayList<String> drawerClues =
            new ArrayList<String>();

        drawerClues.add("C1");
        drawerClues.add("C2");

        Puzzle drawerPuzzle = new Puzzle(
            "P1",
            "The year our partnership began holds the key.",
            drawerAnswer,
            "Look for the year mentioned in the company document.",
            drawerClues
        );

        puzzles.put("P1", drawerPuzzle);


        ArrayList<String> bookshelfClues =
            new ArrayList<String>();

        bookshelfClues.add("C3");
        bookshelfClues.add("C4");

        Puzzle bookshelfPuzzle = new Puzzle(
            "P2",
            "Arrange the books in the correct sequence.",
            bookshelfAnswer,
            "Pay attention to the order mentioned in the handwritten instructions.",
            bookshelfClues
        );

        puzzles.put("P2", bookshelfPuzzle);
    }

    // Get a clue using its ID
    public Clue getClue(String clueId)
    {
        return clues.get(clueId);
    }

    // Get a puzzle using its ID
    public Puzzle getPuzzle(String puzzleId)
    {
        return puzzles.get(puzzleId);
    }

    // Check whether a puzzle is solved
    public boolean isPuzzleSolved(String puzzleId)
    {
        Puzzle puzzle = puzzles.get(puzzleId);

        if (puzzle == null)
        {
            return false;
        }

        return puzzle.isSolved();
    }

    // Get hint using puzzle ID
    public String getPuzzleHint(String puzzleId)
    {
        Puzzle puzzle = puzzles.get(puzzleId);

        if (puzzle == null)
        {
            return "Puzzle not found.";
        }

        return puzzle.getHint();
    }

    // Get number of attempts for a puzzle
    public int getPuzzleAttempts(String puzzleId)
    {
        Puzzle puzzle = puzzles.get(puzzleId);

        if (puzzle == null)
        {
            return 0;
        }

        return puzzle.getAttempts();
    }

    // Submit answer and return unlocked clues
    public ArrayList<Clue> submitAnswer(
        String puzzleId, String userAnswer)
    {
        ArrayList<Clue> unlockedClues =
            new ArrayList<Clue>();

        Puzzle puzzle = puzzles.get(puzzleId);

        if (puzzle == null)
        {
            return unlockedClues;
        }

        if (puzzle.checkAnswer(userAnswer))
        {
            for (String clueId :
                 puzzle.getUnlockedClueIds())
            {
                Clue clue = clues.get(clueId);

                if (clue != null)
                {
                    unlockedClues.add(clue);
                }
            }
        }

        return unlockedClues;
    }
}