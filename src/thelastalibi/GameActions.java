package thelastalibi;

import java.util.List;

/**
 * Contract between the GUI (Member 1) and the game logic (Member 2).
 * Game.java should implement this interface.
 */
public interface GameActions {

    void startNewGame();

    void changeRoom(String roomName);

    String getCurrentRoomName();

    void investigate(String objectId);

    boolean hasClue(String clueName);

    // Temporarily List<String> so the project compiles before Member 3's
    // Clue class exists. Change to List<Clue> once the team agrees on it.
    List<String> getInventory();

    // Member 4's part: true if the accused suspect is the murderer
    boolean makeAccusation(String suspectName);
}