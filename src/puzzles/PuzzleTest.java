
package puzzles;

import java.util.ArrayList;
import thelastalibi.Game;

public class PuzzleTest
{
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args)
    {
        System.out.println(
            "THE LAST ALIBI - FINAL PUZZLE TESTS"
        );

        PuzzleManager manager = new PuzzleManager(
            "1998",
            "BLUE,RED,GREEN"
        );

        ArrayList<Clue> result;

        // TEST 1: Initial status
        System.out.println("\n--- INITIAL STATUS ---");

        check("P1 initially unsolved",
            !manager.isPuzzleSolved("P1"));

        check("P2 initially unsolved",
            !manager.isPuzzleSolved("P2"));

        check("P1 initial attempts",
            manager.getPuzzleAttempts("P1") == 0);

        check("P2 initial attempts",
            manager.getPuzzleAttempts("P2") == 0);

        // TEST 2: Incorrect answers
        System.out.println("\n--- WRONG ANSWERS ---");

        result = manager.submitAnswer("P1", "1980");

        check("Wrong answer unlocks no clues",
            result.isEmpty());

        check("Attempt counter increases",
            manager.getPuzzleAttempts("P1") == 1);

        manager.submitAnswer("P1", "2000");

        check("Second attempt recorded",
            manager.getPuzzleAttempts("P1") == 2);

        // TEST 3: Hints
        System.out.println("\n--- HINT SYSTEM ---");

        check("P1 hint available",
            !manager.getPuzzleHint("P1").isEmpty());

        check("P2 hint available",
            !manager.getPuzzleHint("P2").isEmpty());

        check("Hints do not increase attempts",
            manager.getPuzzleAttempts("P1") == 2);

        // TEST 4: Correct P1 answer
        System.out.println("\n--- LOCKED DRAWER ---");

        result = manager.submitAnswer("P1", "1998");

        check("P1 unlocks two clues",
            result.size() == 2);

        check("P1 marked as solved",
            manager.isPuzzleSolved("P1"));

        check("P1 total attempts equals three",
            manager.getPuzzleAttempts("P1") == 3);

        check("P1 rewards are correct",
            result.size() == 2
            && result.get(0).getName().equals("Torn Letter")
            && result.get(1).getName().equals("Photograph"));

        // TEST 5: Repeated solving
        System.out.println("\n--- REPEATED SOLVING ---");

        result = manager.submitAnswer("P1", "1998");

        check("No repeated rewards",
            result.isEmpty());

        check("Solved puzzle attempts unchanged",
            manager.getPuzzleAttempts("P1") == 3);

        // TEST 6: P2
        System.out.println("\n--- SECRET BOOKSHELF ---");

        result = manager.submitAnswer(
            "P2", "RED,BLUE,GREEN"
        );

        check("Wrong P2 answer rejected",
            result.isEmpty());

        check("P2 attempt recorded",
            manager.getPuzzleAttempts("P2") == 1);

        result = manager.submitAnswer(
            "P2", "blue,red,green"
        );

        check("P2 unlocks two clues",
            result.size() == 2);

        check("P2 marked as solved",
            manager.isPuzzleSolved("P2"));

        check("P2 rewards are correct",
            result.size() == 2
            && result.get(0).getName()
                     .equals("Hidden Company Ledger")
            && result.get(1).getName()
                     .equals("Secret Handwritten Note"));

        // TEST 7: Invalid puzzle
        System.out.println("\n--- INVALID PUZZLE ---");

        check("Invalid puzzle rejected",
            manager.submitAnswer(
                "P99", "ANY ANSWER"
            ).isEmpty());

        // TEST 8: Main game integration
        System.out.println("\n--- GAME INTEGRATION ---");

        Game game = new Game();

        check("Initial inventory empty",
            game.getInventory().isEmpty());

        check("Old drawer answer rejected",
            game.submitPuzzleAnswer(
                "P1", "TEST123"
            ).isEmpty());

        game.submitPuzzleAnswer("P1", "1998");

        check("Torn Letter collected",
            game.hasClue("Torn Letter"));

        check("Photograph collected",
            game.hasClue("Photograph"));

        game.changeRoom("Library");

        check("Old bookshelf answer rejected",
            game.submitPuzzleAnswer(
                "P2", "BOOK1,BOOK2,BOOK3"
            ).isEmpty());

        result = game.submitPuzzleAnswer(
            "P2", "Blue, Red, Green"
        );

        check("Colour answer accepts spaces",
            result.size() == 2
            && game.isPuzzleSolved("P2"));

        check("Hidden Company Ledger collected",
            game.hasClue("Hidden Company Ledger"));

        check("Secret Handwritten Note collected",
            game.hasClue("Secret Handwritten Note"));

        // TEST 9: Direct clues
        System.out.println("\n--- DIRECT CLUES ---");

        game.changeRoom("Dining Room");

        game.investigate("glass");

        check("Broken Glass collected",
            game.hasClue("Broken Glass"));

        // Repeat before reaching inventory capacity
        int previousCount =
            game.getInventory().size();

        game.investigate("glass");

        check("Duplicate clues prevented",
            game.getInventory().size() == previousCount);

        game.investigate("dining table");

        check("Dinner Guest List collected",
            game.hasClue("Dinner Guest List"));

        check("All six clues collected",
            game.getInventory().size() == 6);

        // TEST 10: New game reset
        System.out.println("\n--- GAME RESET ---");

        game.startNewGame();

        check("Inventory reset",
            game.getInventory().isEmpty());

        check("P1 reset",
            !game.isPuzzleSolved("P1"));

        check("P2 reset",
            !game.isPuzzleSolved("P2"));

        check("P1 attempts reset",
            game.getPuzzleAttempts("P1") == 0);

        check("P2 attempts reset",
            game.getPuzzleAttempts("P2") == 0);

        check("Room reset to Study",
            game.getCurrentRoomName().equals("Study"));

        // Final results
        System.out.println("\n========================");
        System.out.println("TESTS PASSED: " + passed);
        System.out.println("TESTS FAILED: " + failed);
        System.out.println("TOTAL TESTS: " + (passed + failed));
        System.out.println("========================");

        if (failed == 0)
        {
            System.out.println("ALL TESTS PASSED!");
        }
        else
        {
            System.out.println("SOME TESTS FAILED!");

            throw new AssertionError(
                "Puzzle tests failed."
            );
        }
    }

    private static void check(
        String testName, boolean condition)
    {
        if (condition)
        {
            passed++;
            System.out.println("[PASS] " + testName);
        }
        else
        {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }
}
