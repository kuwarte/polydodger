package game;

import javax.swing.*;

import entity.Obstacle;
import entity.Player;
import input.InputHandler;
import background.Star;

import java.awt.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable {
	
	private enum GameState {
		RUNNING,
		GAME_OVER
	}

	private GameState gameState = GameState.RUNNING;
	private int damageFlashTimer = 0;
	private static final int DAMAGE_FLASH_DURATION = 10;

	public static final int WIDTH = 800;
	public static final int HEIGHT = 800;

	private Thread gameThread;

	private Player player;
	private ArrayList<Obstacle> obstacles;
	private ArrayList<Star> stars = new ArrayList<>();

	private InputHandler input;

	private String username;

	public GamePanel() {
		setPreferredSize(new Dimension(WIDTH, HEIGHT));
		setBackground(Color.BLACK);
		setFocusable(true);
		
		input = new InputHandler();
		addKeyListener(input);
		
		player = new Player(380, 500, WIDTH, HEIGHT);
		obstacles = new ArrayList<>();
		for (int i = 0; i < 100; i++) stars.add(new Star(WIDTH, HEIGHT));
	}

	public void startGame() {
		username = JOptionPane.showInputDialog(this, "Enter your username:", "Player Name", JOptionPane.PLAIN_MESSAGE);

		if (username == null || username.trim().isEmpty()) { 
			username = "Player"; 
		}
		gameThread = new Thread(this);
		gameThread.start();
	}

	@Override
	public void run() {
		final double FPS = 60.0;
		final double drawingInterval = 1_000_000_000/FPS;

		double delta = 0;
		long lastTime = System.nanoTime();

		while (true) {
			long now = System.nanoTime();
			delta += (now - lastTime) / drawingInterval;
			lastTime = now;

			if (delta >= 1) {
				if (gameState == GameState.RUNNING) {
					update();
				}	
				repaint();
				delta--;

			}

		}
	}	

	private void update() {
		player.update(input);

		if (Math.random() < .09) {
			double r = Math.random();

			if (r < 0.33) {
				obstacles.add(new Obstacle(WIDTH, HEIGHT, Obstacle.Direction.DOWN));
			} else if (r < 0.66) {
				obstacles.add(new Obstacle(WIDTH, HEIGHT, Obstacle.Direction.LEFT));
			} else {
				obstacles.add(new Obstacle(WIDTH, HEIGHT, Obstacle.Direction.RIGHT));
			}	
		}

		for (Obstacle o: obstacles) {
			o.update();
			if (!o.wasHit() && o.collides(player)) {
				player.takeDamage(12);
				o.markHit();
				damageFlashTimer = DAMAGE_FLASH_DURATION;
			}
		}

		for (Star s : stars) s.update();

		if (player.isDead() && gameState != GameState.GAME_OVER) {
			gameState = GameState.GAME_OVER;

			new javax.swing.Timer(200, e -> {
				handleGameOver();
				((javax.swing.Timer)e.getSource()).stop();
				}).start();
		}

		obstacles.removeIf(o -> {
			if (o.wasHit()) {
				return true; 
			}

			if (o.isOffScreen()) {
				player.addScore();
				return true;
			}

			return false;
		});
		
		if (damageFlashTimer > 0) {
			damageFlashTimer--;
		}
	}

	private void resetGame() {
		player = new Player(380, 500, WIDTH, HEIGHT);
		obstacles.clear();
		input.reset();
		gameState = GameState.RUNNING;
	}

	private void handleGameOver() {
		int choice = JOptionPane.showOptionDialog(
			this,
			"Score: " + player.getScore(),
			"GAME OVER",
			JOptionPane.YES_NO_OPTION,
			JOptionPane.INFORMATION_MESSAGE,
			null,
			new String[]{"Try Again", "Exit"},
			"Try Again"
		);	

		if (choice == JOptionPane.YES_OPTION) {
			resetGame();
		} else {
			System.exit(0);
		}
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;

		player.draw(g2, username);
		for (Obstacle o : obstacles) {
			// int shade = 100 + (int)(Math.random() * 81); 
			// g2.setColor(new Color(shade, shade, shade));
			g2.setColor(Color.GRAY);
			g2.fillRect(o.x, o.y, o.width, o.height);
			g2.setColor(Color.WHITE);
			g2.drawRect(o.x, o.y, o.width, o.height);
		}		
		g2.setColor(Color.WHITE);
		g2.setFont(new Font("Arial", Font.BOLD, 20));
		g2.drawString("Score: " + player.getScore(), 10, 25);

		g2.setColor(Color.WHITE);
	
		g2.setFont(new Font("Arial", Font.BOLD, 20));
		g2.drawString(
			"Health: " + player.getHealth() + " / " + player.getMaxHealth(),
			10,
			50
		);

		for (Star s : stars) s.draw(g2);

		if (damageFlashTimer > 0) {
			int alpha = damageFlashTimer * 8;
			g2.setColor(new Color(255, 0, 0, Math.min(alpha, 120)));
			g2.fillRect(0, 0, WIDTH, HEIGHT);
		}
	}
}

