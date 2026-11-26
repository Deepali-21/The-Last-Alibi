
package thelastalibi;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class GamePanel extends JPanel {

    private GameWindow window;
    private JPanel roomPanel;
    private JPanel objectBar;   
    private JLabel roomTitle;
    private DefaultListModel<String> inventoryModel;
    private String currentRoom = "Study";

    private ArrayList<String> collectedClues =
        new ArrayList<>();

    public GamePanel(GameWindow window) {
        this.window = window;

        setLayout(new BorderLayout());
        setBackground(new Color(30, 25, 25));

        // Top navigation bar
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 8));
        topBar.setBackground(new Color(35, 25, 25));

        // Small case label stacked above the room title
        JLabel caseLabel = new JLabel("CASE #001");
        caseLabel.setFont(new Font("Serif", Font.ITALIC, 13));
        caseLabel.setForeground(new Color(170, 140, 100));
        caseLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        roomTitle = new JLabel("THE STUDY");
        roomTitle.setFont(new Font("Serif", Font.BOLD, 25));
        roomTitle.setForeground(new Color(230, 195, 135));
        roomTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel titleBlock = new JPanel();
        titleBlock.setLayout(new BoxLayout(titleBlock, BoxLayout.Y_AXIS));
        titleBlock.setOpaque(false);
        titleBlock.add(caseLabel);
        titleBlock.add(roomTitle);

        JButton studyButton = createButton("STUDY");
        JButton libraryButton = createButton("LIBRARY");
        JButton diningButton = createButton("DINING ROOM");
        JButton suspectsButton = createButton("SUSPECTS");
        JButton menuButton = createButton("MAIN MENU");

        // Gold border so SUSPECTS stands out from the room buttons
        suspectsButton.setBorder(BorderFactory.createLineBorder(
            new Color(220, 190, 130), 1
        ));

        topBar.add(titleBlock);
        topBar.add(studyButton);
        topBar.add(libraryButton);
        topBar.add(diningButton);
        topBar.add(suspectsButton);
        topBar.add(menuButton);

        add(topBar, BorderLayout.NORTH);
        // Center room area
        roomPanel = new RoomBackgroundPanel();
        roomPanel.setLayout(new BorderLayout());

        // Transparent strip at the bottom of the room that holds the Examine buttons
        objectBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 18));
        objectBar.setOpaque(false);
        roomPanel.add(objectBar, BorderLayout.SOUTH);

        add(roomPanel, BorderLayout.CENTER);

        // Inventory area
        JPanel inventoryPanel = new JPanel(new BorderLayout());
        inventoryPanel.setPreferredSize(new Dimension(1000, 125));
        inventoryPanel.setBackground(new Color(35, 25, 25));

        JLabel inventoryTitle = new JLabel("  YOUR CLUES");
        inventoryTitle.setForeground(new Color(230, 195, 135));
        inventoryTitle.setFont(new Font("Serif", Font.BOLD, 18));

        inventoryModel = new DefaultListModel<>();
        JList<String> inventoryList = new JList<>(inventoryModel);
        inventoryList.setVisibleRowCount(2);
        inventoryList.setBackground(new Color(55, 45, 45));
        inventoryList.setForeground(Color.WHITE);

        // Header row: "YOUR CLUES" on the left, ACCUSE button on the right
        JPanel inventoryHeader = new JPanel(new BorderLayout());
        inventoryHeader.setOpaque(false);
        inventoryHeader.add(inventoryTitle, BorderLayout.WEST);

        JButton accuseButton = createButton("ACCUSE");
        accuseButton.setBackground(new Color(150, 30, 30));   // muted red = serious action
        accuseButton.addActionListener(e ->
            window.showAccusationScreen()
        );

        JPanel accuseWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 2));
        accuseWrap.setOpaque(false);
        accuseWrap.add(accuseButton);
        inventoryHeader.add(accuseWrap, BorderLayout.EAST);

        inventoryPanel.add(inventoryHeader, BorderLayout.NORTH);
        inventoryPanel.add(new JScrollPane(inventoryList), BorderLayout.CENTER);

        add(inventoryPanel, BorderLayout.SOUTH);

        // Room navigation
        studyButton.addActionListener(e -> changeRoom("Study"));
        libraryButton.addActionListener(e -> changeRoom("Library"));
        diningButton.addActionListener(e -> changeRoom("Dining Room"));

        menuButton.addActionListener(e ->
            window.showScreen(GameWindow.MENU)
        );
            suspectsButton.addActionListener(e ->
            window.showInterrogationScreen()
        );
        
        

        changeRoom("Study");
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Serif", Font.BOLD, 14));
        button.setBackground(new Color(105, 45, 40));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void changeRoom(String room) {
        currentRoom = room;
        roomTitle.setText(room.toUpperCase());

        // Clear only the button bar, NOT roomPanel
        objectBar.removeAll();

        String[] objects;

        if (room.equals("Study")) {
            objects = new String[] {
                "Examine Desk", "Examine Letter", "Examine Clock"
            };
        } else if (room.equals("Library")) {
            objects = new String[] {
                "Examine Bookshelf", "Examine Photograph",
                "Examine Book"
            };
        } else {
            objects = new String[] {
                "Examine Dining Table", "Examine Glass",
                "Examine Chair"
            };
        }

        for (String object : objects) {
            JButton objectButton = createButton(object);
            objectButton.addActionListener(e -> investigateObject(object)
            );
            objectBar.add(objectButton);
        }

        String imageName;

        if (room.equals("Study")) {
            imageName = "study.png";
        } else if (room.equals("Library")) {
            imageName = "library.png";
        } else {
            imageName = "diningroom.png";
        }

        roomPanel.setOpaque(false);

        ((RoomBackgroundPanel) roomPanel).setBackgroundImage(
            "assets/backgrounds/" + imageName
        );

        objectBar.revalidate();
        objectBar.repaint();
        roomPanel.repaint();
    }
    private void investigateObject(String object) {
        String clue = object + " (" + currentRoom + ")";

        if (!collectedClues.contains(clue)) {
            collectedClues.add(clue);
            inventoryModel.addElement(clue);

            JOptionPane.showMessageDialog(
                this,
                "You investigated: " + object
                + "\nA new clue has been added to your inventory!",
                "Clue Discovered",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                this,
                "You have already investigated this object."
            );
        }
    }
    public void refreshInventory() {
        inventoryModel.clear();
        for (String clue : collectedClues) {
            inventoryModel.addElement(clue);
        }
    }
}
