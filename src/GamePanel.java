import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    int shipX = 375;
    int shipY = 500;
    int velocityX = 0;

    Timer timer;

    public GamePanel() {
        setBackground(Color.BLACK);
        timer = new Timer(30, this);
        timer.start();
        setFocusable(true);
        addKeyListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLUE);
        g.fillRect(shipX, shipY, 50, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        shipX += velocityX;
        if (shipX > 735) {
            shipX = 735;
        }
        if (shipX < 0) {
            shipX = 0;
        }
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            velocityX = -5;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            velocityX = 5;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if  (e.getKeyCode() == KeyEvent.VK_LEFT) {
            velocityX = 0;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            velocityX = 0;
        }
    }
}
