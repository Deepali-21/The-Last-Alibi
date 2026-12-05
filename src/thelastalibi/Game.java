package thelastalibi;
import puzzles.*;

import java.util.List;

public class Game implements GameActions {

    private GameLogic gameLogic;

    public Game() {
        gameLogic = new GameLogic();
    }

    public void unlockClue(String clueName)
    {
        gameLogic.unlockClue(clueName);
    }

    @Override
    public void startNewGame() {
        gameLogic.startNewGame();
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
        // To be connected with Member 4's accusation logic.
        return false;
    }
}
