
package thelastalibi;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class MainMenuPanel extends JPanel {

    private GameWindow window;
    private BufferedImage background;

    public MainMenuPanel(GameWindow window) {
        this.window = window;

        try {
            background = ImageIO.read(
                new File("assets/backgrounds/mainmenu.png")
            );
        } catch (Exception e) {
            System.out.println("Menu background not found. Using fallback.");
        }

        setLayout(new GridBagLayout());

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("THE LAST ALIBI");
        title.setFont(new Font("Serif", Font.BOLD, 58));
        title.setForeground(new Color(235, 205, 150));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("A Murder Mystery Escape Room");
        subtitle.setFont(new Font("Serif", Font.ITALIC, 22));
        subtitle.setForeground(Color.WHITE);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton start = createButton("START INVESTIGATION");
        JButton instructions = createButton("HOW TO PLAY");
        JButton exit = createButton("EXIT GAME");

        content.add(Box.createVerticalStrut(30));
        content.add(title);
        content.add(Box.createVerticalStrut(10));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(55));
        content.add(start);
        content.add(Box.createVerticalStrut(15));
        content.add(instructions);
        content.add(Box.createVerticalStrut(15));
        content.add(exit);

        add(content);

        start.addActionListener(e ->
            window.showScreen(GameWindow.STORY)
        );

        instructions.addActionListener(e ->
            window.showScreen(GameWindow.INSTRUCTIONS)
        );

        exit.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                window,
                "Are you sure you want to leave the investigation?",
                "Exit",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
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

        if (background != null) {
            int panelWidth = getWidth();
            int panelHeight = getHeight();

            double scale = Math.max(
                (double) panelWidth / background.getWidth(),
                (double) panelHeight / background.getHeight()
            );

            int width = (int) (background.getWidth() * scale);
            int height = (int) (background.getHeight() * scale);

            int x = (panelWidth - width) / 2;
            int y = (panelHeight - height) / 2;

            g.drawImage(background, x, y, width, height, this);
        } else {
            g.setColor(new Color(30, 20, 25));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
       

        // Dark overlay makes menu text easier to read.
        g.setColor(new Color(0, 0, 0, 145));
        g.fillRect(0, 0, getWidth(), getHeight());
    }
}
