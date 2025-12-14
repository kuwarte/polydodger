package entity;

import java.awt.*; 
import java.util.Random;

public class Obstacle {
	public int x, y;
	public int size;
	public int speed;
	public int sides;
	public int screenWidth;

	private static final Random rand = new Random();

	public Obstacle(int screenWidth) {
		this.screenWidth = screenWidth;

		size = 20 + rand.nextInt(30);
		x = rand.nextInt(this.screenWidth);
		y = -size;
		speed = 2 + rand.nextInt(4);
		sides = 3 + rand.nextInt(5);

	}	
	
	public void update() {
		y += speed;
	}

	public void draw(Graphics2D g2) {
		g2.setColor(Color.RED);
		Polygon p = new Polygon();

		for (int i = 0; i < sides; i++) {
			double angle = 2 * Math.PI * i / sides;
			int px = (int) (x + size * Math.cos(angle));
			int py = (int) (y + size * Math.sin(angle));
			p.addPoint(px, py);
		}

		g2.fillPolygon(p);
	} 

	public boolean collides(Player player) {
		return player.getBounds().intersects(new Rectangle(x - size, y-size, size*2, size*2));
	}
}
