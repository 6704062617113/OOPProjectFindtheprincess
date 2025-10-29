package things;

import game.GameObject;
import java.awt.*;
public class Glue extends GameObject {
    public Glue(int x, int y, int width, int height) {
        super(x, y, width, height); 
    }
    @Override
    public void update() {
    }
    @Override
    public void draw(Graphics g) {
        g.setColor(new Color(255, 220, 50));
        g.fillRect(x, y, width, height);
        g.setColor(Color.DARK_GRAY);
        g.drawRect(x, y, width, height);
    }
    @Override
    public Rectangle getBounds() {
        return super.getBounds(); 
    }
}