package things;
import game.GameObject;
import java.awt.*;
public class Spike extends GameObject {
    public Spike(int x, int y, int width, int height) {
        super(x, y, width, height);
    }
    @Override
    public void update() {
    }
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.WHITE);
        int[] xPoints = {x, x + width / 2, x + width};
        int[] yPoints = {y + height, y, y + height};
        g.fillPolygon(xPoints, yPoints, 3);
        g.setColor(Color.GRAY);
        g.drawPolygon(xPoints, yPoints, 3);
    }
    @Override
    public Rectangle getBounds() {
        return super.getBounds();
    }
}