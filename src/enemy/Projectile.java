package enemy;
import game.GameObject;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
public class Projectile extends GameObject {
    private BufferedImage[] rightFrames = new BufferedImage[0];
    private BufferedImage[] leftFrames = new BufferedImage[0];
    private boolean facingRight;
    public boolean visible = true;
    private int speed = 3;
    private int animFrame = 0, animCounter = 0;
    private final int ANIM_SPEED = 8;
    private final int SCREEN_WIDTH = 1000;
    public Projectile(int x, int y, int speed, boolean facingRight) {
        super(x,y,20,20);
        this.speed = speed; this.facingRight = facingRight;
        try {
            rightFrames = new BufferedImage[] {
                ImageIO.read(getClass().getResource("/resources/projectile_right1.png")),
                ImageIO.read(getClass().getResource("/resources/projectile_right2.png")),
                ImageIO.read(getClass().getResource("/resources/projectile_right3.png"))
            };
            leftFrames = new BufferedImage[] {
                ImageIO.read(getClass().getResource("/resources/projectile_left1.png")),
                ImageIO.read(getClass().getResource("/resources/projectile_left2.png")),
                ImageIO.read(getClass().getResource("/resources/projectile_left3.png"))
            };
        } catch (Exception e) {}
    }
    @Override
    public void update() {
        x += facingRight ? speed : -speed;
        if (x < -50 || x > SCREEN_WIDTH + 50) visible = false;
        animCounter++;
        if (animCounter >= ANIM_SPEED && rightFrames.length>0) { animCounter=0; animFrame=(animFrame+1)%rightFrames.length; }
    }
    @Override
    public void draw(Graphics g) {
        Image im = null;
        if (rightFrames.length>0) im = facingRight ? rightFrames[animFrame] : leftFrames[animFrame];
        if (im != null) g.drawImage(im, x, y, width, height, null);
        else { g.setColor(Color.ORANGE); g.fillOval(x,y,width,height); }
    }
    @Override
    public Rectangle getBounds() { return new Rectangle(x,y,width,height); }
    public boolean isVisible(){ return visible; }
}
