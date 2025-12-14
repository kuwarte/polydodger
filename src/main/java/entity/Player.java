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

	public void draw(Graphics2D g2) {
		g2.setColor(Color.GREEN);
		g2.fillRect(x, y, width, height);
	}

	public Rectangle getBounds() {
		return new Rectangle(x, y, width, height);
	}
	
}
