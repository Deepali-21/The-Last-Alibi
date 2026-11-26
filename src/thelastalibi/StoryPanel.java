package thelastalibi;

import javax.swing.*;
import java.awt.*;

public class StoryPanel extends RoomBackgroundPanel {

    public StoryPanel(GameWindow window) {
        setBackgroundImage("assets/backgrounds/mainmenu.png");
        setLayout(new GridBagLayout());

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("THE STORY");
        title.setFont(new Font("Serif", Font.BOLD, 46));
        title.setForeground(new Color(235, 205, 150));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel text = new JLabel(
            "<html><div style='text-align:center; width:600px;'>"
            + "You have been invited to Blackwood Mansion for a private "
            + "gathering. During the night, the host is found murdered. "
            + "The mansion doors are locked, and four people remain "
            + "inside.<br><br>Everyone has a secret. "
            + "<b>One of them is a killer.</b>"
            + "</div></html>"
        );
        text.setFont(new Font("Serif", Font.PLAIN, 21));
        text.setForeground(Color.WHITE);
        text.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton continueButton = createButton("CONTINUE");
        continueButton.addActionListener(e ->
            window.showScreen(GameWindow.GAME)
        );

        content.add(title);
        content.add(Box.createVerticalStrut(30));
        content.add(text);
        content.add(Box.createVerticalStrut(40));
        content.add(continueButton);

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
        super.paintComponent(g);   // draws the cropped background
        g.setColor(new Color(0, 0, 0, 170));   // dark overlay for readability
        g.fillRect(0, 0, getWidth(), getHeight());
    }
}