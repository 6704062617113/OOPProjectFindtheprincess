package character;
import game.GameObject;
import java.awt.*;
import javax.swing.ImageIcon;
public class Knight extends GameObject {
    private int yVelocity = 0;
    private final int GRAVITY = 1;
    private int speed = 5;
    private int screenWidth;
    private boolean inLadderZone = false;
    private boolean climbing = false;
    private boolean isJumping = false;
    private boolean onPlatform = false;
    private boolean onGlue = false;
    private Image[] walkRightFrames = new Image[0];
    private Image[] walkLeftFrames = new Image[0];
    private Image idleRight = null, idleLeft = null, heartImage = null;
    private boolean facingLeft = false;
    private boolean isWalking = false;
    private int animFrame = 0, animCounter = 0;
    private final int ANIM_SPEED = 10;
    private int SECOND_FLOOR_Y = 0, GROUND_FLOOR_Y = 550;
    private int platformLeftX = 0, platformRightX = 1000;
    private int health = 3;
    private boolean invincible = false;
    private int invCounter = 0;
    public Knight(int x, int y, int size, int secondFloorY, int groundFloorY,
                  int platformLeftX, int platformRightX, int screenWidth) {
        super(x, y, size, size);
        this.SECOND_FLOOR_Y = secondFloorY;
        this.GROUND_FLOOR_Y = groundFloorY;
        this.platformLeftX = platformLeftX;
        this.platformRightX = platformRightX;
        this.screenWidth = screenWidth;
        try {
            walkRightFrames = new Image[] {
                new ImageIcon(getClass().getResource("/resources/knight_walk_right1.png")).getImage(),
                new ImageIcon(getClass().getResource("/resources/knight_walk_right2.png")).getImage()
            };
            walkLeftFrames = new Image[] {
                new ImageIcon(getClass().getResource("/resources/knight_walk_left1.png")).getImage(),
                new ImageIcon(getClass().getResource("/resources/knight_walk_left2.png")).getImage()
            };
            idleRight = new ImageIcon(getClass().getResource("/resources/knight_right.png")).getImage();
            idleLeft = new ImageIcon(getClass().getResource("/resources/knight_left.png")).getImage();
            heartImage = new ImageIcon(getClass().getResource("/resources/heart.png")).getImage();
        } catch (Exception e) {
        }
    }
    public void moveLeft() {
        int actual = climbing ? Math.max(1, speed/2) : speed;
        if (x > 0) {
            x -= actual;
            facingLeft = true;
            isWalking = true;
            updateAnim();
        }
    }
    public void moveRight() {
        int actual = climbing ? Math.max(1, speed/2) : speed;
        if (x + width < screenWidth) {
            x += actual;
            facingLeft = false;
            isWalking = true;
            updateAnim();
        }
    }
    public void stopWalking() {
        isWalking = false;
        animFrame = 0; animCounter = 0;
    }
    private void updateAnim() {
        animCounter++;
        if (animCounter >= ANIM_SPEED && walkRightFrames.length>0) {
            animCounter = 0;
            animFrame = (animFrame+1) % walkRightFrames.length;
        }
    }
    public void jump() {
        if (onGlue) return;
        if (climbing) {
            climbing = false;
            inLadderZone = false;
            yVelocity = -12;
            isJumping = true;
            return;
        }
        if (!isJumping && (onPlatform || y + height >= GROUND_FLOOR_Y)) {
            yVelocity = -15;
            isJumping = true;
            onPlatform = false;
        }
    }
    public void climbUp() {
        if (!inLadderZone && !climbing) return;
        climbing = true;
        y -= 4;
        yVelocity = 0;
        isJumping = false;
    }
    public void climbDown() {
        if (!inLadderZone && !climbing) return;
        climbing = true;
        y += 4;
        yVelocity = 0;
        isJumping = false;
    }
    @Override
    public void update() {
        if (!climbing) {
            y += yVelocity;
            yVelocity += GRAVITY;
        } else {
            yVelocity = 0;
        }
        if (onPlatform) {
            if (x + width >= platformLeftX && x <= platformRightX) {
                y = SECOND_FLOOR_Y - height;
                yVelocity = 0;
                isJumping = false;
            } else {
                onPlatform = false;
                isJumping = true;
            }
        }

        if (!onPlatform && !inLadderZone && y + height >= GROUND_FLOOR_Y) {
            y = GROUND_FLOOR_Y - height;
            yVelocity = 0;
            isJumping = false;
        }
        if (invincible) {
            invCounter++;
            if (invCounter >= 50) { invincible = false; invCounter = 0; }
        }
    }
    @Override
    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        if (invincible) {
            g2.setColor(new Color(255,255,255,120));
            g2.fillOval(x-8,y-8,width+16,height+16);
        }
        Image im = null;
        if (isWalking && walkRightFrames.length>0) im = facingLeft ? walkLeftFrames[animFrame] : walkRightFrames[animFrame];
        else im = facingLeft ? idleLeft : idleRight;
        if (im!=null) g2.drawImage(im, x, y, width, height, null);
        else {
            g2.setColor(Color.BLUE); g2.fillRect(x,y,width,height);
        }
    }
    public void drawHealth(Graphics g) {
        for (int i=0;i<health;i++) {
            if (heartImage!=null) g.drawImage(heartImage, 10 + i*30, 10, 20, 20, null);
            else { g.setColor(Color.PINK); g.fillOval(10 + i*30, 10, 20, 20); }
        }
    }
    @Override
    public Rectangle getBounds() { return new Rectangle(x,y,width,height); }
    public Rectangle getFootBounds() { return new Rectangle(x, y + height - 10, width, 10); }
    public void setSpeed(int s){ this.speed=s; }
    public void setScreenWidth(int w){ this.screenWidth = w; }
    public void setPlatformBounds(int l,int r){ this.platformLeftX = l; this.platformRightX = r; }
    public void setFloors(int second, int ground){ this.SECOND_FLOOR_Y = second; this.GROUND_FLOOR_Y = ground; }
    public void setPosition(int nx,int ny){ this.x=nx; this.y=ny; }
    public void resetState(int startX,int startY){
        setPosition(startX,startY);
        health=3; invincible=false; invCounter=0; isJumping=false; climbing=false; inLadderZone=false; onPlatform=false; yVelocity=0; stopWalking();
    }
    public void stopClimbing(){ climbing=false; }
    public void takeDamage(int d){ if(!invincible){ health-=d; invincible=true; invCounter=0; } }
    public int getHealth(){ return health; }
    public boolean isInvincible(){ return invincible; }
    public void setOnPlatform(boolean v){ this.onPlatform = v; }
    public void setYVelocity(int v){ this.yVelocity = v; }
    public int getYVelocity(){ return this.yVelocity; }
    public void setIsJumping(boolean v){ this.isJumping = v; }
    public boolean isJumping(){ return this.isJumping; }
    public boolean isClimbing(){ return this.climbing; }
    public void setClimbing(boolean v){ this.climbing = v; }
    public boolean isInLadderZone(){ return this.inLadderZone; }
    public void setInLadderZone(boolean v){ this.inLadderZone = v; if(!v) climbing=false; }
    public void setOnGlue(boolean v){ this.onGlue = v; }
    public boolean isOnGlue(){ return this.onGlue; }
    public int getXPos(){ return this.x; }
    public int getYPos(){ return this.y; }
}
