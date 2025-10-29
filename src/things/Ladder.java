package things;

import game.GameObject;
import java.awt.*;
public class Ladder extends GameObject {
    public Ladder(int x, int y, int width, int height) {
        super(x, y, width, height); // กำหนดค่าให้ GameObject
    }
    @Override
    public void update() {
    }
    @Override
    public void draw(Graphics g) {
        g.setColor(new Color(90, 0, 180));
        g.fillRect(x, y, width, height);
        g.setColor(new Color(75, 0, 130));
        for (int i = y; i < y + height; i += 20) {
            g.fillRect(x, i, width, 3);
        }
    }
    @Override
    public Rectangle getBounds() {
        return new Rectangle(x + width / 4, y, width / 2, height);
    }
}