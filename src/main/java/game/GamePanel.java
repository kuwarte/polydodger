package game;

import javax.swing.*;

import entity.Obstacle;
import entity.Player;
import input.InputHandler;

import java.awt.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable {
	
	public static final int WIDTH = 800;
	public static final int HEIGHT = 600;

	private Thread gameThread;
	private boolean running = false;

	private Player player;
	private ArrayList<Obstacle> obstacles;

	private InputHandler input;

	public GamePanel() {
		setPreferredSize(new Dimension(WIDTH, HEIGHT));
		setBackground(Color.BLACK);
		setFocusable(true);
		
		input = new InputHandler();
		addKeyListener(input);
		
		player = new Player(380, 500, WIDTH, HEIGHT);
		obstacles = new ArrayList<>();
	}

	public void startGame() {
		running = true; 
		gameThread = new Thread(this);
		gameThread.start();
	}

	@Override
	public void run() {
		final double FPS = 60.0;
		final double drawingInterval = 1_000_000_000/FPS;

		double delta = 0;
		long lastTime = System.nanoTime();

		while (running) {
			long now = System.nanoTime();
			delta += (now - lastTime) / drawingInterval;
			lastTime = now;

			if (delta >= 1) {
				update();
				repaint();
				delta--;
			}

		}
	}	

	private void update() {
		player.update(input);

		if (Math.random() < .02) {
			obstacles.add(new Obstacle(WIDTH));
		}

		for (Obstacle o: obstacles) {
			o.update();
			if (o.collides(player)) {
				player.takeDamage(10);
				o.y = HEIGHT + 100;
			}
		}

		if (player.isDead()) {
			running = false;
		}

		obstacles.removeIf(o -> o.y > HEIGHT + 50);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;

		player.draw(g2);
		for (Obstacle o: obstacles) {
			if (o.y + o.size < 0 || o.y - o.size > HEIGHT) continue;
			o.draw(g2);
		}

		if (!running) {
			g2.setColor(Color.WHITE);
			g2.drawString("GAME OVER", WIDTH/2 - 40, HEIGHT/2);
		}
	}
}

