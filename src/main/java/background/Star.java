package background;

import java.awt.*;

public class Star {
    public int x, y, size;
    public int speedX, speedY;
    private int screenWidth, screenHeight;

    public Star(int screenWidth, int screenHeight) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        x = (int)(Math.random() * screenWidth);
        y = (int)(Math.random() * screenHeight);
        size = 2 + (int)(Math.random() * 3);
        speedY = 1 + (int)(Math.random() * 3);
        speedX = 1 + (int)(Math.random() * 2); 
    }

    public void update() {
        x += speedX;
        y += speedY;

        if (y > screenHeight) {
            y = 0;
            x = (int)(Math.random() * screenWidth);
        }
        if (x > screenWidth) {
            x = 0;
        }
    }

    public void draw(Graphics2D g2) {
        g2.setColor(Color.GRAY);
        g2.fillOval(x, y, size, size);
    }
}

