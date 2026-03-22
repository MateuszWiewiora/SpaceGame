import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    int shipX = 375;
    int shipY = 500;
    int velocityX = 0;
    ArrayList<Bullet> bullets = new ArrayList<>();
    long lastShootTime = 0;
    int shootDelay = 1000;
    ArrayList<Enemy> enemies = new ArrayList<>();
    Random rand = new Random();
    long lastEnemySpawn = 0;
    int enemySpawnDelay = 2000;
    short healthPoints = 3;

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
        g.setColor(Color.WHITE);
        for (Bullet bullet : bullets) {
            bullet.draw(g);
        }
        for (Enemy enemy: enemies) {
            enemy.draw(g);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastEnemySpawn > enemySpawnDelay){
            int randomX = rand.nextInt(750);
            enemies.add(new Enemy(randomX, 0));
            lastEnemySpawn =  currentTime;
        }
        shipX += velocityX;
        if (shipX > 735) {
            shipX = 735;
        }
        if (shipX < 0) {
            shipX = 0;
        }
        for (int i = bullets.size() - 1; i >= 0; i--) {
            Bullet bullet = bullets.get(i);
            bullet.move();
            if (bullet.y < -15) {
                bullets.remove(i);
            }
        }
        for (int j = enemies.size() - 1; j >= 0; j--) {
            Enemy enemy = enemies.get(j);
            enemy.move();
            Rectangle enemyBox = new Rectangle(enemy.x, enemy.y, 30, 30);
            Rectangle playerBox = new Rectangle(shipX, shipY, 50, 30);
            if (enemyBox.intersects(playerBox)) {
                healthPoints--;
                enemies.remove(j);
                if (healthPoints == 0) {
                    timer.stop();
                    System.out.println("Game Over");
                }
            }
            else if (enemy.y > 600) {
                healthPoints--;
                enemies.remove(j);
                if (healthPoints == 0) {
                    timer.stop();
                    System.out.println("Game Over");
                }
            }
        }
        for (int i = bullets.size() - 1; i >= 0; i--) {
            Bullet bullet = bullets.get(i);
            Rectangle bulletBox = new Rectangle(bullet.x, bullet.y, 5, 15);
            for (int j = enemies.size() - 1; j >= 0; j--) {
                Enemy enemy = enemies.get(j);
                Rectangle enemyBox = new Rectangle(enemy.x, enemy.y, 30, 30);
                if (bulletBox.intersects(enemyBox)) {
                    enemies.remove(j);
                    bullets.remove(i);
                    break;
                }
            }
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
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            long currentTime = System.currentTimeMillis();
            if(currentTime - lastShootTime > shootDelay) {
                Bullet newBullet = new Bullet(shipX + 22, shipY);
                bullets.add(newBullet);
                lastShootTime = currentTime;
            }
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
