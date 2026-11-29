package thelastalibi;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class RoomBackgroundPanel extends JPanel {

    private BufferedImage background;

    public void setBackgroundImage(String path) {
        try {
            background = ImageIO.read(new File(path));
        } catch (Exception e) {
            background = null;
            System.out.println("Could not load background: " + path);
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (background != null) {
            int panelWidth = getWidth();
            int panelHeight = getHeight();

            // Scale so the image covers the whole panel, keeping its aspect ratio
            double scale = Math.max(
                (double) panelWidth / background.getWidth(),
                (double) panelHeight / background.getHeight()
            );

            int width = (int) (background.getWidth() * scale);
            int height = (int) (background.getHeight() * scale);

            // Centre the image; the overflow is cropped automatically
            int x = (panelWidth - width) / 2;
            int y = (panelHeight - height) / 2;
            System.out.println("Image: " + background.getWidth() + "x" + background.getHeight()
            + " | Panel: " + panelWidth + "x" + panelHeight
            + " | Drawn: " + width + "x" + height);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR
            );
            g2.drawImage(background, x, y, width, height, this);
            g2.dispose();
        }
    }
}