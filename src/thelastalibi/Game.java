
package thelastalibi;

import puzzles.*;
import java.util.List;
import java.util.ArrayList;

public class Game implements GameActions {

    private GameLogic gameLogic;

    // Member 3: Puzzle management
    private PuzzleManager puzzleManager;

    // Final puzzle answers
    private static final String DRAWER_ANSWER =
        "1998";

    private static final String BOOKSHELF_ANSWER =
        "BLUE,RED,GREEN";

    public Game() {

        gameLogic = new GameLogic();

        puzzleManager = new PuzzleManager(
            DRAWER_ANSWER,
            BOOKSHELF_ANSWER
        );
    }

    public void unlockClue(String clueName) {

        gameLogic.unlockClue(clueName);
    }

    public Puzzle getPuzzle(String puzzleId) {

        return puzzleManager.getPuzzle(puzzleId);
    }

    public Clue getClue(String clueId) {

        return puzzleManager.getClue(clueId);
    }

    public String getPuzzleHint(String puzzleId) {

        return puzzleManager.getPuzzleHint(puzzleId);
    }

    public int getPuzzleAttempts(String puzzleId) {

        return puzzleManager.getPuzzleAttempts(puzzleId);
    }

    public boolean isPuzzleSolved(String puzzleId) {

        return puzzleManager.isPuzzleSolved(puzzleId);
    }

    // Submit a puzzle answer and unlock evidence
    public ArrayList<Clue> submitPuzzleAnswer(
        String puzzleId, String userAnswer) {

        // Allow spaces between bookshelf colours
        if ("P2".equals(puzzleId)
            && userAnswer != null) {

            userAnswer = userAnswer.replaceAll(
                "\\s*,\\s*", ","
            );
        }

        ArrayList<Clue> unlockedClues =
            puzzleManager.submitAnswer(
                puzzleId,
                userAnswer
            );

        for (Clue clue : unlockedClues) {

            gameLogic.unlockClue(clue.getName());
        }

        return unlockedClues;
    }

    @Override
    public void startNewGame() {

        gameLogic.startNewGame();

        puzzleManager = new PuzzleManager(
            DRAWER_ANSWER,
            BOOKSHELF_ANSWER
        );
    }

    @Override
    public void changeRoom(String roomName) {

        gameLogic.changeRoom(roomName);
    }

    @Override
    public String getCurrentRoomName() {

        return gameLogic.getCurrentRoomName();
    }

    @Override
    public void investigate(String objectId) {

        gameLogic.investigate(objectId);

        String roomName =
            gameLogic.getCurrentRoomName();

        if ("Dining Room".equals(roomName)) {

            if ("glass".equalsIgnoreCase(objectId)) {

                Clue clue = puzzleManager.getClue("C5");

                if (clue != null) {
                    unlockClue(clue.getName());
                }

            } else if (
                "dining table".equalsIgnoreCase(objectId)
            ) {

                Clue clue = puzzleManager.getClue("C6");

                if (clue != null) {
                    unlockClue(clue.getName());
                }
            }
        }
    }

    @Override
    public boolean hasClue(String clueName) {

        return gameLogic.hasClue(clueName);
    }

    @Override
    public List<String> getInventory() {

        return gameLogic.getInventory();
    }

    @Override
    public boolean makeAccusation(String suspectName) {

        // Existing placeholder preserved.
        // AccusationPanel handles the actual accusation.
        return false;
    }
}
