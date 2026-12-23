package ui.swing.rpg;

import java.awt.*;
import java.awt.image.BufferedImage;

public class AssetManager {

    public static final int TILE_SIZE = 48; // 48x48 pixels

    public static BufferedImage getFloor() {
        BufferedImage img = new BufferedImage(TILE_SIZE, TILE_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();

        // Base
        g.setColor(new Color(245, 245, 220));
        g.fillRect(0, 0, TILE_SIZE, TILE_SIZE);

        // Texture
        g.setColor(new Color(230, 230, 200));
        g.fillRect(2, 2, TILE_SIZE - 4, TILE_SIZE - 4);

        g.dispose();
        return img;
    }

    public static BufferedImage getWall() {
        BufferedImage img = new BufferedImage(TILE_SIZE, TILE_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();

        // Brick Color
        g.setColor(new Color(139, 69, 19)); // Brown
        g.fillRect(0, 0, TILE_SIZE, TILE_SIZE);

        // Mortar lines
        g.setColor(new Color(160, 82, 45));
        g.setStroke(new BasicStroke(2));
        g.drawRect(0, 0, TILE_SIZE, TILE_SIZE);
        g.drawLine(0, TILE_SIZE / 2, TILE_SIZE, TILE_SIZE / 2);
        g.drawLine(TILE_SIZE / 2, 0, TILE_SIZE / 2, TILE_SIZE / 2);

        g.dispose();
        return img;
    }

    public static BufferedImage getPlayer() {
        BufferedImage img = new BufferedImage(TILE_SIZE, TILE_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();

        // Hat (Red/Ash style)
        g.setColor(Color.RED);
        g.fillArc(4, 4, TILE_SIZE - 8, TILE_SIZE - 8, 0, 180);

        // Face
        g.setColor(new Color(255, 220, 177)); // Skin tone
        g.fillOval(8, 16, TILE_SIZE - 16, TILE_SIZE - 16);

        // Eyes
        g.setColor(Color.BLACK);
        g.fillRect(16, 24, 4, 6);
        g.fillRect(28, 24, 4, 6);

        // Body
        g.setColor(Color.BLUE);
        g.fillRect(10, 36, TILE_SIZE - 20, 12);

        g.dispose();
        return img;
    }

    public static BufferedImage getDoor() {
        BufferedImage img = new BufferedImage(TILE_SIZE, TILE_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, TILE_SIZE, TILE_SIZE);

        g.setColor(new Color(100, 100, 100)); // Dark Grey frame
        g.setStroke(new BasicStroke(4));
        g.drawRect(2, 2, TILE_SIZE - 4, TILE_SIZE - 4);

        g.dispose();
        return img;
    }

    public static BufferedImage getTreasure() {
        BufferedImage img = new BufferedImage(TILE_SIZE, TILE_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();

        // Chest Box
        g.setColor(new Color(139, 69, 19)); // Brown
        g.fillRect(4, 10, TILE_SIZE - 8, TILE_SIZE - 20);

        // Gold Bands
        g.setColor(new Color(255, 215, 0)); // Gold
        g.fillRect(4, 20, TILE_SIZE - 8, 4);
        g.fillRect(TILE_SIZE / 2 - 4, 10, 8, TILE_SIZE - 20);

        g.dispose();
        return img;
    }

    public static BufferedImage getLever(boolean pulled) {
        BufferedImage img = new BufferedImage(TILE_SIZE, TILE_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();

        // Base
        g.setColor(Color.GRAY);
        g.fillOval(8, 30, TILE_SIZE - 16, 10);

        g.setColor(Color.RED);
        g.setStroke(new BasicStroke(4));

        if (pulled) {
            // Handle Down (Right)
            g.drawLine(TILE_SIZE / 2, 35, TILE_SIZE - 10, 20);
            g.fillOval(TILE_SIZE - 14, 16, 8, 8); // Knob
        } else {
            // Handle Up (Left)
            g.drawLine(TILE_SIZE / 2, 35, 10, 10);
            g.fillOval(6, 6, 8, 8); // Knob
        }

        g.dispose();
        return img;
    }

    public static BufferedImage getEnigmaScroll() {
        BufferedImage img = new BufferedImage(TILE_SIZE, TILE_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();

        // Paper
        g.setColor(new Color(240, 230, 140)); // Khaki
        g.fillRect(10, 8, TILE_SIZE - 20, TILE_SIZE - 16);

        // Text lines
        g.setColor(Color.BLACK);
        g.drawLine(14, 14, TILE_SIZE - 14, 14);
        g.drawLine(14, 20, TILE_SIZE - 14, 20);
        g.drawLine(14, 26, TILE_SIZE - 20, 26);

        // Question Mark
        g.setColor(Color.RED);
        g.setFont(new Font("Serif", Font.BOLD, 20));
        g.drawString("?", TILE_SIZE / 2 - 5, TILE_SIZE - 12);

        g.dispose();
        return img;
    }
}
