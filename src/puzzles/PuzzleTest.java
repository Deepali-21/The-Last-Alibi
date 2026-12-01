

package puzzles;

import java.util.ArrayList;

public class PuzzleTest
{
    public static void main(String[] args)
    {
        PuzzleManager manager = new PuzzleManager(
            "TEST123",
            "BOOK1,BOOK2,BOOK3"
        );

        System.out.println("PUZZLE ATTEMPT TRACKER TEST");

        // Check initial attempts
        System.out.println("\nINITIAL ATTEMPTS");

        System.out.println(
            "P1 attempts: " +
            manager.getPuzzleAttempts("P1")
        );


        // Submit an incorrect answer
        System.out.println("\nWRONG ANSWER TEST");

        ArrayList<Clue> result =
            manager.submitAnswer("P1", "WRONG");

        System.out.println(
            "Clues unlocked: " + result.size()
        );

        System.out.println(
            "P1 attempts: " +
            manager.getPuzzleAttempts("P1")
        );


        // Submit another incorrect answer
        System.out.println("\nSECOND WRONG ANSWER");

        manager.submitAnswer("P1", "ANOTHER WRONG ANSWER");

        System.out.println(
            "P1 attempts: " +
            manager.getPuzzleAttempts("P1")
        );


        // Submit the correct answer
        System.out.println("\nCORRECT ANSWER TEST");

        result = manager.submitAnswer("P1", "TEST123");

        System.out.println(
            "Clues unlocked: " + result.size()
        );

        System.out.println(
            "P1 attempts: " +
            manager.getPuzzleAttempts("P1")
        );


        // Try again after solving
        System.out.println("\nANSWER AFTER SOLVING");

        manager.submitAnswer("P1", "TEST123");

        System.out.println(
            "P1 attempts: " +
            manager.getPuzzleAttempts("P1")
        );

        System.out.println(
            "P1 solved: " +
            manager.isPuzzleSolved("P1")
        );
    }
}