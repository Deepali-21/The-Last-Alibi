
package puzzles;

import java.util.ArrayList;
import java.util.HashMap;

public class PuzzleManager
{
    private HashMap<String, Clue> clues;
    private HashMap<String, Puzzle> puzzles;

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
            "Dining Room"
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

            "<html><center>"
            + "The year our partnership began holds the key."
            + "<br>Enter the four-digit year."
            + "</center></html>",

            drawerAnswer,

            "Examine the letter in the Study. "
            + "It contains the original partnership agreement.",

            drawerClues
        );

        puzzles.put("P1", drawerPuzzle);

        ArrayList<String> bookshelfClues =
            new ArrayList<String>();

        bookshelfClues.add("C3");
        bookshelfClues.add("C4");

        Puzzle bookshelfPuzzle = new Puzzle(
            "P2",

            "<html><center>"
            + "Arrange the books in the correct colour sequence."
            + "<br>Enter three colours separated by commas."
            + "</center></html>",

            bookshelfAnswer,

            "Examine the book in the Library. "
            + "The handwritten message describes three colours "
            + "in the correct order.",

            bookshelfClues
        );

        puzzles.put("P2", bookshelfPuzzle);
    }

    public Clue getClue(String clueId)
    {
        return clues.get(clueId);
    }

    public Puzzle getPuzzle(String puzzleId)
    {
        return puzzles.get(puzzleId);
    }

    public boolean isPuzzleSolved(String puzzleId)
    {
        Puzzle puzzle = puzzles.get(puzzleId);

        if (puzzle == null)
        {
            return false;
        }

        return puzzle.isSolved();
    }

    public String getPuzzleHint(String puzzleId)
    {
        Puzzle puzzle = puzzles.get(puzzleId);

        if (puzzle == null)
        {
            return "Puzzle not found.";
        }

        return puzzle.getHint();
    }

    public int getPuzzleAttempts(String puzzleId)
    {
        Puzzle puzzle = puzzles.get(puzzleId);

        if (puzzle == null)
        {
            return 0;
        }

        return puzzle.getAttempts();
    }

    // Validate answer and return unlocked clues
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
