import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable {
	
	public static final int WIDTH = 800;
	public static final int HEIGHT = 600;

	private Thread gameThread;
	private boolean running = false;

	// private ArrayList<Obstacle> obstacles;

	public GamePanel() {
		setPreferredSize(new Dimension(WIDTH, HEIGHT));
		setBackground(Color.BLACK);
		setFocusable(true);
		
		// TODO input
		
		// TODO player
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
		
	}

	// @Override
	// protected void paintComponent(Graphic g) {
	// 	super.paintComponent(g);
	// 	Graphics2D g2 = (Graphics2D) g;

	// 	player.draw(g2);
	// 	for (Obstacle o: obstacles) {
	// 		o.draw(g2);
	// 	}

	// 	if (!running) {
	// 		g2.setColor(Color.WHITE);
	// 		g2.drawString("GAME OVER", WIDTH/2 - 40, HEIGHT/2);
	// 	}
	// }
}

