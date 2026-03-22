import java.awt.*;

public class Enemy {
    int x;
    int y;

    public Enemy(int startX, int startY) {
        x = startX;
        y = startY;
    }

    public void move() {
        y += 3;
    }

    public void draw(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillRect(x, y, 30, 30);
    }
}
