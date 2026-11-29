
package thelastalibi;

import javax.swing.*;
import java.awt.*;

public class PlaceholderPanel extends JPanel {

    public PlaceholderPanel(
        GameWindow window,
        String heading,
        String description,
        String nextScreen
    ) {

        setLayout(new GridBagLayout());
        setBackground(new Color(35, 29, 32));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.insets = new Insets(15, 10, 15, 10);

        JLabel title = new JLabel(heading);

        title.setFont(new Font("Serif", Font.BOLD, 38));
        title.setForeground(new Color(220, 190, 130));

        gbc.gridy = 0;
        add(title, gbc);

        JLabel text = new JLabel(
            "<html><div style='text-align:center;width:450px;'>"
            + description +
            "</div></html>"
        );

        text.setFont(new Font("Serif", Font.PLAIN, 18));
        text.setForeground(Color.WHITE);

        gbc.gridy = 1;
        add(text, gbc);

        JButton nextButton = new JButton("CONTINUE");

        gbc.gridy = 2;
        add(nextButton, gbc);

        nextButton.addActionListener(e -> {
            window.showScreen(nextScreen);
        });
    }
}
