

package thelastalibi;

import javax.swing.*;
import java.awt.*;
import java.io.File;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class GamePanel extends JPanel {

    private GameWindow window;
    private Game gameLogic;
    private JPanel roomPanel;
    private JPanel objectBar;
    private JLabel roomTitle;

    private DefaultListModel<String>
        inventoryModel;

    private String currentRoom = "Study";

    public GamePanel(
        GameWindow window, Game gameLogic) {

        this.window = window;
        this.gameLogic = gameLogic;

        setLayout(new BorderLayout());

        setBackground(
            new Color(30, 25, 25)
        );

        // Top navigation bar
        JPanel topBar = new JPanel(
            new FlowLayout(
                FlowLayout.CENTER, 20, 8
            )
        );

        topBar.setBackground(
            new Color(35, 25, 25)
        );

        // Case label
        JLabel caseLabel =
            new JLabel("CASE #001");

        caseLabel.setFont(
            new Font("Serif", Font.ITALIC, 13)
        );

        caseLabel.setForeground(
            new Color(170, 140, 100)
        );

        caseLabel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        // Room title
        roomTitle = new JLabel("THE STUDY");

        roomTitle.setFont(
            new Font("Serif", Font.BOLD, 25)
        );

        roomTitle.setForeground(
            new Color(230, 195, 135)
        );

        roomTitle.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        JPanel titleBlock = new JPanel();

        titleBlock.setLayout(
            new BoxLayout(
                titleBlock,
                BoxLayout.Y_AXIS
            )
        );

        titleBlock.setOpaque(false);

        titleBlock.add(caseLabel);
        titleBlock.add(roomTitle);

        // Navigation buttons
        JButton studyButton =
            createButton("STUDY");

        JButton libraryButton =
            createButton("LIBRARY");

        JButton diningButton =
            createButton("DINING ROOM");

        JButton suspectsButton =
            createButton("SUSPECTS");

        JButton menuButton =
            createButton("MAIN MENU");

        suspectsButton.setBorder(
            BorderFactory.createLineBorder(
                new Color(220, 190, 130),
                1
            )
        );

        topBar.add(titleBlock);
        topBar.add(studyButton);
        topBar.add(libraryButton);
        topBar.add(diningButton);
        topBar.add(suspectsButton);
        topBar.add(menuButton);

        add(topBar, BorderLayout.NORTH);

        // Center room area
        roomPanel = new RoomBackgroundPanel();

        roomPanel.setLayout(
            new BorderLayout()
        );

        // Investigation buttons
        objectBar = new JPanel(
            new FlowLayout(
                FlowLayout.CENTER, 25, 18
            )
        );

        objectBar.setOpaque(false);

        roomPanel.add(
            objectBar,
            BorderLayout.SOUTH
        );

        add(roomPanel, BorderLayout.CENTER);

        // Inventory area
        JPanel inventoryPanel =
            new JPanel(new BorderLayout());

        inventoryPanel.setPreferredSize(
            new Dimension(1000, 125)
        );

        inventoryPanel.setBackground(
            new Color(35, 25, 25)
        );

        JLabel inventoryTitle =
            new JLabel("  YOUR CLUES");

        inventoryTitle.setForeground(
            new Color(230, 195, 135)
        );

        inventoryTitle.setFont(
            new Font("Serif", Font.BOLD, 18)
        );

        inventoryModel =
            new DefaultListModel<>();

        JList<String> inventoryList =
            new JList<>(inventoryModel);

        inventoryList.setVisibleRowCount(2);

        inventoryList.setBackground(
            new Color(55, 45, 45)
        );

        inventoryList.setForeground(
            Color.WHITE
        );

        // Inventory header
        JPanel inventoryHeader =
            new JPanel(new BorderLayout());

        inventoryHeader.setOpaque(false);

        inventoryHeader.add(
            inventoryTitle,
            BorderLayout.WEST
        );

        // Accusation button
        JButton accuseButton =
            createButton("ACCUSE");

        accuseButton.setBackground(
            new Color(150, 30, 30)
        );

        accuseButton.addActionListener(
            e -> window.showAccusationScreen()
        );

        JPanel accuseWrap = new JPanel(
            new FlowLayout(
                FlowLayout.RIGHT, 10, 2
            )
        );

        accuseWrap.setOpaque(false);

        accuseWrap.add(accuseButton);

        inventoryHeader.add(
            accuseWrap,
            BorderLayout.EAST
        );

        inventoryPanel.add(
            inventoryHeader,
            BorderLayout.NORTH
        );

        inventoryPanel.add(
            new JScrollPane(inventoryList),
            BorderLayout.CENTER
        );

        add(
            inventoryPanel,
            BorderLayout.SOUTH
        );

        // Room navigation
        studyButton.addActionListener(
            e -> changeRoom("Study")
        );

        libraryButton.addActionListener(
            e -> changeRoom("Library")
        );

        diningButton.addActionListener(
            e -> changeRoom("Dining Room")
        );

        menuButton.addActionListener(
            e -> window.showScreen(
                GameWindow.MENU
            )
        );

        suspectsButton.addActionListener(
            e -> window.showInterrogationScreen()
        );

        changeRoom("Study");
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

        button.setForeground(
            new Color(35, 25, 25)
        );

        button.setOpaque(true);

        button.setContentAreaFilled(true);

        button.setBorderPainted(true);

        button.setFocusPainted(false);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // Change the current investigation room
    private void changeRoom(String room) {

        gameLogic.changeRoom(room);

        currentRoom =
            gameLogic.getCurrentRoomName();

        roomTitle.setText(
            currentRoom.toUpperCase()
        );

        objectBar.removeAll();

        String[] objects;

        if (currentRoom.equals("Study")) {

            objects = new String[] {

                "Examine Desk",
                "Examine Letter",
                "Examine Clock"
            };

        } else if (
            currentRoom.equals("Library")
        ) {

            objects = new String[] {

                "Examine Bookshelf",
                "Examine Photograph",
                "Examine Book"
            };

        } else {

            objects = new String[] {

                "Examine Dining Table",
                "Examine Glass",
                "Examine Chair"
            };
        }

        // Create investigation buttons
        for (String object : objects) {

            JButton objectButton =
                createButton(object);

            objectButton.addActionListener(
                e -> investigateObject(object)
            );

            objectBar.add(objectButton);
        }

        // Existing background image logic
        // Member 1 implementation preserved
        String imageName;

        if (currentRoom.equals("Study")) {

            imageName = "study.png";

        } else if (
            currentRoom.equals("Library")
        ) {

            imageName = "library.png";

        } else {

            imageName = "diningroom.png";
        }

        roomPanel.setOpaque(false);

        (
            (RoomBackgroundPanel) roomPanel
        ).setBackgroundImage(
            "assets/backgrounds/" + imageName
        );

        objectBar.revalidate();
        objectBar.repaint();
        roomPanel.repaint();
    }

    // Member 3: Investigation and puzzles
    private void investigateObject(String object) {

        String objectId =
            object.replace("Examine ", "")
                  .toLowerCase();

        boolean hadGlass =
            gameLogic.hasClue("Broken Glass");

        boolean hadGuestList =
            gameLogic.hasClue("Dinner Guest List");

        // Preserve room investigation tracking
        gameLogic.investigate(objectId);

        window.updateInventory();

        // =============================
        // STUDY
        // =============================

        if (currentRoom.equals("Study")) {

            // Open Locked Drawer puzzle
            if (objectId.equals("desk")) {

                window.showPuzzleScreen("P1");

                return;
            }

            // Discover partnership information
            if (objectId.equals("letter")) {

                showPartnershipDocument();

                return;
            }
        }

        // =============================
        // LIBRARY
        // =============================

        if (currentRoom.equals("Library")) {

            // Open Secret Bookshelf puzzle
            if (objectId.equals("bookshelf")) {

                window.showPuzzleScreen("P2");

                return;
            }

            // Discover bookshelf instructions
            if (objectId.equals("book")) {

                showBookshelfInstructions();

                return;
            }
        }

        // =============================
        // DINING ROOM
        // =============================

        if (currentRoom.equals("Dining Room")) {

            if (objectId.equals("glass")) {

                showClueMessage(
                    "C5",
                    hadGlass
                );

                return;
            }

            if (objectId.equals("dining table")) {

                showClueMessage(
                    "C6",
                    hadGuestList
                );

                return;
            }
        }

        // Existing default investigation message
        JOptionPane.showMessageDialog(

            this,

            "You investigated: " + object
        );
    }

    // Member 3: Information needed for P1
    private void showPartnershipDocument() {

        String message =
            "You discover an old partnership agreement.\n\n"
            + "BLACKWOOD & WILSON\n"
            + "--------------------------------\n"
            + "PARTNERSHIP AGREEMENT\n\n"
            + "Established: 17 June 1998\n\n"
            + "Founding partners:\n"
            + "Richard Blackwood\n"
            + "Arthur Wilson\n\n"
            + "The document appears to be "
            + "an original business agreement.";

        JOptionPane.showMessageDialog(

            this,

            message,

            "Investigation - Partnership Document",

            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Member 3: Information needed for P2
    private void showBookshelfInstructions() {

        String message =
            "You find a handwritten message "
            + "inside an old book.\n\n"
            + "Begin with the colour of the ocean,\n"
            + "Follow with the colour of blood,\n"
            + "And finish with the colour of the forest.\n\n"
            + "The message seems to describe "
            + "a secret arrangement of books.";

        JOptionPane.showMessageDialog(

            this,

            message,

            "Investigation - Mysterious Book",

            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Display direct clue information
    private void showClueMessage(
        String clueId,
        boolean alreadyCollected) {

        puzzles.Clue clue =
            gameLogic.getClue(clueId);

        if (clue == null) {

            return;
        }

        String message;

        if (alreadyCollected) {

            message =
                "You have already collected this clue.";

        } else if (
            gameLogic.hasClue(clue.getName())
        ) {

            message = "New evidence discovered!";

        } else {

            message =
                "This clue was not added to the inventory.";
        }

        JOptionPane.showMessageDialog(

            this,

            message
            + "\n\n"
            + clue.getName()
            + "\n"
            + clue.getDescription(),

            "Investigation",

            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Refresh inventory from shared game logic
    public void refreshInventory() {

        String actualRoom =
            gameLogic.getCurrentRoomName();

        if (!actualRoom.equals(currentRoom)) {

            changeRoom(actualRoom);
        }

        inventoryModel.clear();

        for (
            String clue :
            gameLogic.getInventory()
        ) {

            inventoryModel.addElement(clue);
        }
    }
}
