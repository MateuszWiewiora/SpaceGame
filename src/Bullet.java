import javax.swing.*;
import java.awt.*;

public class Bullet {
    int x;
    int y;

    public Bullet(int startX, int startY) {
        x = startX;
        y = startY;
    }

    public void move(){
        y -= 5;
    }

    public void draw(Graphics g) {
        g.fillRect(x, y, 5, 15);
    }
}
