package enemy;
import game.GameObject;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.imageio.ImageIO;
public class Enemy extends GameObject {
    private int attackCooldown = 0;
    private final int FIRE_INTERVAL = 100;
    public List<Projectile> projectiles = new ArrayList<>();
    private BufferedImage imgR, imgL;
    private boolean facingRight = false;
    public Enemy(int x,int y) {
        super(x,y,50,50);
        try {
            imgR = ImageIO.read(getClass().getResource("/resources/enemy_right.png"));
            imgL = ImageIO.read(getClass().getResource("/resources/enemy_left.png"));
        } catch (IOException e) {}
    }
    public void setFacingRight(boolean f){ this.facingRight = f; }
    @Override
    public void update() {
        attackCooldown++;
        if (attackCooldown >= FIRE_INTERVAL) {
            attackCooldown = 0;
            int sp = 3;
            projectiles.add(new Projectile(x, y + 10, sp, facingRight));
        }
        Iterator<Projectile> it = projectiles.iterator();
        while (it.hasNext()) {
            Projectile p = it.next();
            p.update();
            if (!p.isVisible()) it.remove();
        }
    }
    @Override
    public void draw(Graphics g) {
        if (facingRight) {
            if (imgR!=null) g.drawImage(imgR,x,y,width,height,null);
            else { g.setColor(Color.RED); g.fillRect(x,y,width,height); }
        } else {
            if (imgL!=null) g.drawImage(imgL,x,y,width,height,null);
            else { g.setColor(Color.RED); g.fillRect(x,y,width,height); }
        }
    }
    public List<Projectile> getProjectiles(){ return projectiles; }
}
