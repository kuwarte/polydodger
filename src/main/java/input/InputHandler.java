package input;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class InputHandler extends KeyAdapter {
	public boolean up, down, left, right;

	public void reset() {
		up = false;
		down = false;
		left = false;
		right = false;
	}

	@Override
	public void keyPressed(KeyEvent e) {
		switch (e.getKeyCode()) {
			case KeyEvent.VK_UP -> up = true;
			case KeyEvent.VK_DOWN -> down = true;
			case KeyEvent.VK_LEFT -> left = true;
			case KeyEvent.VK_RIGHT -> right = true;
		}
	}

	@Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> up = false;
            case KeyEvent.VK_DOWN -> down = false;
            case KeyEvent.VK_LEFT -> left = false;
            case KeyEvent.VK_RIGHT -> right = false;
        }
    }
	
}
