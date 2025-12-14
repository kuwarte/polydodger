package entity;

import java.awt.*;
import input.InputHandler;

public class Player {
	public int x,y;
	public int width = 40;
	public int height = 40;
	public int screenWidth;
	public int screenHeight;

	private int speed = 5;
	private int score = 0;

	private int maxHealth = 100;
	private int health = 100;

	public Player(int x, int y, int screenWidth, int screenHeight) {
		this.x = x;
		this.y = y;
		this.screenWidth = screenWidth;
		this.screenHeight = screenHeight;
	}

	public void update(InputHandler input) {
		if (input.left) x-= speed;
		if (input.right) x+= speed;
		if (input.up) y-= speed;
		if (input.down) y+= speed;
	
		x = Math.max(0, Math.min(screenWidth - width, x));
		y = Math.max(0, Math.min(screenHeight - height, y));
	}

	public void takeDamage(int amount) {
		health -= amount;
		if (health < 0) health = 0;
	}

	public boolean isDead() {
		return health <= 0;
	}

	public void draw(Graphics2D g2) {
		g2.setColor(Color.GREEN);
		g2.fillRect(x, y, width, height);

		g2.setColor(Color.WHITE);
		g2.drawRect(x, y, width, height);

		drawHealthBar(g2);
	}

	private void drawHealthBar(Graphics2D g2) {
		int barWidth = width;
		int barHeight = 6;
		int barX = x;
		int barY = y-10;

		g2.setColor(Color.BLACK);
		g2.fillRect(barX, barY, barWidth, barHeight);
		
		int currentWidth = (int) ((health/(double)maxHealth) * barWidth);
		g2.setColor(Color.GREEN);
		g2.fillRect(barX, barY, currentWidth, barHeight);

		g2.setColor(Color.WHITE);
		g2.drawRect(barX, barY, barWidth, barHeight);
	}

	public int getScore() {
		return score;
	}

	public void addScore() {
		score++;
	}

	public int getHealth() {
		return health;
	}

	public int getMaxHealth() {
		return maxHealth;
	}

	public Rectangle getBounds() {
		return new Rectangle(x, y, width, height);
	}
	
}
