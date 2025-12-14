package entity;

import java.awt.*; 
import java.util.Random;

public class Obstacle {
	public enum Direction {
        DOWN,
        LEFT,
        RIGHT
    }

	public int x, y;
	public int width;
	public int height;
    public int speed;
	public int screenWidth;
	public int screenHeight;

	private boolean hit = false;

	private Direction direction;

	private Rectangle bounds = new Rectangle();
	private static final Random rand = new Random();

	public Obstacle(int screenWidth, int screenHeight, Direction direction) {
		this.screenWidth = screenWidth;
		this.screenHeight = screenHeight;
		this.direction = direction;

		width = 20 + rand.nextInt(10);
		height = 60 + rand.nextInt(40);
		speed = 8 + rand.nextInt(3);

		switch (direction) {
			case DOWN -> {
				x = rand.nextInt(screenWidth - width);
				y = -height;
			}
			case LEFT -> {
				x = screenWidth + width;
				y = rand.nextInt(screenHeight - height);
			}
			case RIGHT -> {
				x = -width;
				y = rand.nextInt(screenHeight - height);
			}
		}
	}

	public void markHit() {
		hit = true;
	}

	public boolean wasHit() {
		return hit;
	}

	
	public void update() {
		switch (direction) {
			case DOWN -> y += speed;
			case LEFT -> x -= speed;
			case RIGHT -> x += speed;
		}
	}

	public void draw(Graphics2D g2) { 
        g2.setColor(Color.RED);
        g2.fillRect(x, y, width, height);
    }

	public Rectangle getBounds() {
		bounds.setBounds(x, y, width, height);

		return bounds;
	}

	public boolean collides(Player player) {
		return player.getBounds().intersects(getBounds());
	}

	public boolean isOffScreen() {
		return x < -width || x > screenWidth ||
			   y < -height || y > screenHeight;
	}
}
