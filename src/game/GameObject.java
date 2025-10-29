package game;
import java.awt.Graphics;
import java.awt.Rectangle;
public abstract class GameObject {
    protected int x, y;
    protected int width, height;
    public GameObject(int x, int y, int width, int height) {
        this.x = x; this.y = y; this.width = width; this.height = height;
    }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public void setPosition(int newX, int newY) { this.x = newX; this.y = newY; }
    public abstract void update();
    public abstract void draw(Graphics g);
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}



