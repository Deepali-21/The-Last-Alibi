
public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       THE LAST ALIBI");
        System.out.println("================================");

        GameLogic game = new GameLogic();

        game.startNewGame();

        System.out.println("Investigation started!");
        System.out.println("Current Room: " + game.getCurrentRoomName());

    }
}
