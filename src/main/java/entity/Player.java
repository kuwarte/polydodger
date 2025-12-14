package entity;

import java.awt.*;
import input.InputHandler;

public class Player {
	public int x,y;
	public int width = 40;
	public int height = 40;
	public int screenWidth;
	public int screenHeight;

	private int speed = 10;
	private int score = 0;

	private int maxHealth = 100;
	private int health = 100;

	private String currentFace = "-_-";
	private int faceTimer = 0;

	public Player(int x, int y, int screenWidth, int screenHeight) {
		this.x = x;
		this.y = y;
		this.screenWidth = screenWidth;
		this.screenHeight = screenHeight;
	}

	public void update(InputHandler input) {
		boolean moving = false;

		if (input.left) { x -= speed; moving = true; }
		if (input.right) { x += speed; moving = true; }
		if (input.up) { y -= speed; moving = true; }
		if (input.down) { y += speed; moving = true; }
	
		x = Math.max(0, Math.min(screenWidth - width, x));
		y = Math.max(0, Math.min(screenHeight - height, y));

		if (isDead()) {
			currentFace = "X_X";
		} else if (faceTimer > 0) {
			faceTimer--;
		} else if (moving) {
			currentFace = "^_^"; 
		} else if (health <= maxHealth / 3) {
			currentFace = "T_T"; 
		} else {
			currentFace = "- _ -"; 
		}

	}

	public void takeDamage(int amount) {
		health -= amount;
		if (health < 0) health = 0;

		currentFace = ">O<";
		faceTimer = 10;
	}

	public boolean isDead() {
		return health <= 0;
	}

	public void draw(Graphics2D g2, String username) {
		if (health <= maxHealth /3) {
			g2.setColor(Color.RED); 
		} else if (health <= maxHealth /2) {
			g2.setColor(Color.ORANGE); 
		} else {
			g2.setColor(Color.GREEN); 
		}
		g2.fillRect(x, y, width, height);

		g2.setColor(Color.WHITE);
		g2.drawRect(x, y, width, height);

		drawHealthBar(g2);
		String faceToDraw = currentFace;

		if (isDead()) {
			faceToDraw = "*x*"; 
		}
		
		g2.setFont(new Font("Courier New", Font.BOLD, 18));
		int textWidth = g2.getFontMetrics().stringWidth(faceToDraw);
		int textHeight = g2.getFontMetrics().getAscent();
		int textX = x + (width - textWidth) / 2;
		int textY = y + (height + textHeight) / 2 - 2;
		g2.setColor(Color.WHITE);
		g2.drawString(faceToDraw, textX+1, textY+1);
		g2.setColor(Color.BLACK);
		g2.drawString(faceToDraw, textX, textY);

		if (username != null) {
			g2.setFont(new Font("Arial", Font.BOLD, 16));
			int nameWidth = g2.getFontMetrics().stringWidth(username);
			int nameX = x + (width - nameWidth) / 2;
			int nameY = y + height + 18; 
			g2.setColor(Color.WHITE);
			g2.drawString(username, nameX, nameY);
		}
	}

	private void drawHealthBar(Graphics2D g2) {
		int barWidth = width;
		int barHeight = 6;
		int barX = x;
		int barY = y-10;

		g2.setColor(Color.BLACK);
		g2.fillRect(barX, barY, barWidth, barHeight);
		
		int currentWidth = (int) ((health/(double)maxHealth) * barWidth);
		if (health <= maxHealth /3) {
			g2.setColor(Color.RED);
		} else if (health <= maxHealth/2){
			g2.setColor(Color.ORANGE);
		} else {
			g2.setColor(Color.GREEN); 
		}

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
