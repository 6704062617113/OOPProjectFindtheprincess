package things;
import game.GameObject;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
public class Door extends GameObject {
    private boolean isOpen = true;
    private BufferedImage doorImage;
    public Door(int x, int y, int width, int height, String imagePath) {
        super(x, y, width, height);
        if (imagePath != null) {
            try {
                doorImage = ImageIO.read(getClass().getResource(imagePath));
            } catch (IOException | IllegalArgumentException e) {
                System.err.println("ไม่พบภาพประตู: " + imagePath);
                doorImage = null;
            }
        }
    }
    public Door(int x, int y, int width, int height) {
        this(x, y, width, height, null);
    }
    @Override
    public void update() {
    }
    @Override
    public void draw(Graphics g) {
        if (doorImage != null) {
            g.drawImage(doorImage, x, y, width, height, null);
        } else {
            g.setColor(new Color(150, 75, 0)); 
            g.fillRect(x, y, width, height);
            g.setColor(Color.BLACK);
            g.fillOval(x + width - 10, y + height / 2, 5, 5);
        }
    }
    @Override
    public Rectangle getBounds() {
        return super.getBounds();
    }
    public boolean intersects(Rectangle other) {
        return getBounds().intersects(other);
    }
    public boolean isOpen() {
        return isOpen;
    }
    public void setOpen(boolean open) {
        this.isOpen = open;
    }
}