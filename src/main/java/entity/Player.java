package entity;

import java.awt.*;

public class Player {
	public int x,y;
	public int width = 40;
	public int height = 40;
	private int speed = 5;

	public Player(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public void update(InputHandler input) {
		if (input.left) x-= speed;
		if (input.right) x+= speed;
		if (input.top) y-= speed;
		if (input.down) y+= speed;
	
		x = Math.max(0, Math.min(GamePanel.WIDTH - width, x));
		y = Math.max(0, Math.min(GamePanel.HEIGHT - height, y));
	}

	public void draw(Graphics2D g2) {
		g2.setColor(Color.GREEN);
		g2.fillRect(x, y, width, height);
	}

	public Rectangle getBounds() {
		return new Rectangle(x, y, width, height);
	}
	
}
