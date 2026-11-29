package thelastalibi;

import javax.swing.*;
import java.awt.*;

public class InstructionsPanel extends RoomBackgroundPanel {

    public InstructionsPanel(GameWindow window) {
        setBackgroundImage("assets/backgrounds/mainmenu.png");
        setLayout(new GridBagLayout());

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("HOW TO PLAY");
        title.setFont(new Font("Serif", Font.BOLD, 46));
        title.setForeground(new Color(235, 205, 150));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel text = new JLabel(
            "<html><div style='width:520px;'>"
            + "&#8226; Click objects to investigate them.<br><br>"
            + "&#8226; Collect clues and add them to your inventory.<br><br>"
            + "&#8226; Solve puzzles to unlock hidden evidence.<br><br>"
            + "&#8226; Interrogate the suspects.<br><br>"
            + "&#8226; Use the evidence to identify the murderer."
            + "</div></html>"
        );
        text.setFont(new Font("Serif", Font.PLAIN, 21));
        text.setForeground(Color.WHITE);
        text.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton backButton = createButton("BACK TO MENU");
        backButton.addActionListener(e ->
            window.showScreen(GameWindow.MENU)
        );

        content.add(title);
        content.add(Box.createVerticalStrut(30));
        content.add(text);
        content.add(Box.createVerticalStrut(40));
        content.add(backButton);

        add(content);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Serif", Font.BOLD, 17));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(105, 35, 35));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(
            new Color(220, 190, 130), 2
        ));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(290, 48));
        button.setPreferredSize(new Dimension(290, 48));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(0, 0, 0, 170));
        g.fillRect(0, 0, getWidth(), getHeight());
    }
}
