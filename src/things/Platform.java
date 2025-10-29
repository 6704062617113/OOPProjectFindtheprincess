package things;

import game.GameObject;
import java.awt.*;


public class Platform extends GameObject {
    private Color color = new Color(75, 0, 130);
    public Platform(int x, int y, int width, int height) {
        super(x, y, width, height);
    }
    @Override
    public void update() {
    }
    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, width, height);
    }
    @Override
    public Rectangle getBounds() {
        return super.getBounds();
    }
}