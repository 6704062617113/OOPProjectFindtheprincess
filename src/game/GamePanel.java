package game;
import character.Knight;
import enemy.Enemy;
import enemy.Projectile;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.*;
import level.GameLevel;
import level.Level1;
import level.Level2;
import level.Level3;
import things.*;
public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private Knight knight;
    private List<Enemy> enemies = new ArrayList<>();
    private Timer timer;
    private MainFrame frame;
    private List<Ladder> ladders = new ArrayList<>();
    private Door door;
    private List<Platform> platforms = new ArrayList<>();
    private List<Spike> spikes = new ArrayList<>();
    private List<Glue> glues = new ArrayList<>();
    private GameLevel currentLevel;
    private int currentLevelNumber = 1;
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean upPressed = false;
    private boolean downPressed = false;
    private boolean spacePressed = false;
    private Image backgroundImage;
    private int timeCounter = 0;
    private final int groundHeight = 550;
    private boolean paused = false;
    private boolean levelChanging = false;
    public GamePanel(MainFrame frame) {
        this.frame = frame;
        initCommon(frame, 1);
    }
    public GamePanel(MainFrame frame, int levelNumber) {
        this.frame = frame;
        initCommon(frame, levelNumber);
    }
    private void initCommon(MainFrame frame, int levelNumber) {
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        addKeyListener(this);
        this.currentLevelNumber = levelNumber;
        knight = new Knight(0, 0, 50, 0, groundHeight, 0, 0, 1000);
        loadLevel(currentLevelNumber);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (paused) {
                    resumeGame();
                } else {
                    requestFocusInWindow();
                }
            }
        });
        timer = new Timer(20, this);
        timer.start();
        SwingUtilities.invokeLater(this::requestFocusInWindow);
    }
    private void loadLevel(int levelNum) {
        levelChanging = false; 
        switch (levelNum) {
            case 1 -> currentLevel = new Level1();
            case 2 -> currentLevel = new Level2();
            case 3 -> currentLevel = new Level3();
            default -> {
                if (timer != null) timer.stop();
                frame.showGameWin(frame.elapsedTime, frame.deathCount);           
                return;
            }
        }
        currentLevel.load(knight);
        spikes = new ArrayList<>(currentLevel.getSpikes());
        glues = new ArrayList<>(currentLevel.getGlues());
        platforms = new ArrayList<>(currentLevel.getPlatforms());
        door = currentLevel.getDoor();
        ladders = new ArrayList<>(currentLevel.getLadders());
        enemies = new ArrayList<>(currentLevel.getEnemies());
        knight.setPosition(currentLevel.getStartX(), currentLevel.getStartY());
        knight.resetState(currentLevel.getStartX(), currentLevel.getStartY());
        backgroundImage = currentLevel.getBackgroundImage();
        SwingUtilities.invokeLater(this::requestFocusInWindow);
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
        g.setColor(new Color(75, 0, 130));
        g.fillRect(0, groundHeight, getWidth(), getHeight() - groundHeight);
        for (Platform p : platforms) p.draw(g);
        for (Ladder l : ladders) l.draw(g);
        for (Glue gl : glues) gl.draw(g);
        for (Spike s : spikes) s.draw(g);
        if (door != null) door.draw(g);
        for (Enemy en : enemies) {
            en.draw(g);
            try {
                for (Projectile p : en.getProjectiles()) p.draw(g);
            } catch (Exception ex) {
            }
        }
        knight.draw(g);
        knight.drawHealth(g);
        String levelText = "Level " + currentLevelNumber;
        g.setFont(new Font("Arial", Font.BOLD, 24));
        FontMetrics fm = g.getFontMetrics();
        int levelTextWidth = fm.stringWidth(levelText);
        int levelTextHeight = fm.getHeight();
        int levelX = getWidth() / 2 - levelTextWidth / 2;
        int levelY = 40;
        g.setColor(new Color(255,255,255,255));
        g.fillRoundRect(levelX - 10, levelY - levelTextHeight + fm.getDescent() - 5,
                levelTextWidth + 20, levelTextHeight + 10, 0, 0);
        g.setColor(Color.BLACK);
        g.drawString(levelText, levelX, levelY);
        String timeText = "Time: " + frame.elapsedTime + "s";
        g.setFont(new Font("Arial", Font.BOLD, 20));
        fm = g.getFontMetrics();
        int timeTextWidth = fm.stringWidth(timeText);
        int timeX = getWidth() - 150;
        int timeY = 40;
        g.setColor(new Color(255,255,255,255));
        g.fillRoundRect(timeX - 10, timeY - fm.getHeight() + fm.getDescent() - 5,
                timeTextWidth + 20, fm.getHeight() + 10, 0, 0);
        g.setColor(Color.BLACK);
        g.drawString(timeText, timeX, timeY);
        if (paused) {
            String pausedMsg = "PAUSED — Click to Contine";
            g.setFont(new Font("Arial", Font.BOLD, 28));
            int w = g.getFontMetrics().stringWidth(pausedMsg);
            int h = 40;
            int cx = getWidth()/2 - w/2;
            int cy = getHeight()/2 - h/2;
            g.setColor(new Color(0,0,0,160));
            g.fillRect(cx - 20, cy - 10, w + 40, h + 20);
            g.setColor(Color.WHITE);
            g.drawString(pausedMsg, cx, cy + 25);
        }
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (paused) return; 
        timeCounter++;
        if (timeCounter >= 50) {
            frame.elapsedTime++;
            timeCounter = 0;
        }
        boolean onLadderZone = false;
        Ladder touchedLadder = null;
        Rectangle knightBounds = knight.getBounds();
        Rectangle footBounds = knight.getFootBounds();
        for (Ladder ladder : ladders) {
            Rectangle lb = ladder.getBounds();
            if (lb.intersects(knightBounds) || lb.intersects(footBounds)) {
                onLadderZone = true;
                touchedLadder = ladder;
                break;
            }
        }
        knight.setInLadderZone(onLadderZone);
        if (onLadderZone && touchedLadder != null && knight.isJumping()) {
            knight.setClimbing(true);
            knight.setYVelocity(0);
        }
        if (onLadderZone && upPressed && !knight.isClimbing()) {
            knight.setClimbing(true);
            knight.setYVelocity(0);
        }
        if (!onLadderZone && knight.isClimbing()) {
            knight.stopClimbing();
            knight.setInLadderZone(false);
        }
        if (leftPressed) knight.moveLeft();
        if (rightPressed) knight.moveRight();
        if (knight.isClimbing()) {
            if (upPressed) knight.climbUp();
            else if (downPressed) knight.climbDown();
            else {
                knight.setYVelocity(0);
                knight.setIsJumping(false);
                knight.stopWalking();
            }
        }
        if (spacePressed) {
            knight.jump();
            spacePressed = false; 
        }
        knight.update();
        boolean onAnyPlatform = false;
        for (Platform platform : platforms) {
            Rectangle pb = platform.getBounds();
            knightBounds = knight.getBounds();
            boolean withinX = knightBounds.x + knightBounds.width > pb.x &&
                              knightBounds.x < pb.x + pb.width;
            boolean nearTop = Math.abs((knightBounds.y + knightBounds.height) - pb.y) < 10;
            if (withinX && nearTop && knight.getYVelocity() >= 0) {
                onAnyPlatform = true;
                knight.setPosition(knight.getXPos(), pb.y - knight.getHeight());
                knight.setOnPlatform(true);
                knight.setYVelocity(0);
                knight.setIsJumping(false);
                break;
            }
        }
        knight.setOnPlatform(onAnyPlatform);
        for (Enemy enemy : enemies) {
            enemy.update();
            Iterator<Projectile> iter = enemy.getProjectiles().iterator();
            while (iter.hasNext()) {
                Projectile p = iter.next();
                p.update();
                if (!p.isVisible()) {
                    iter.remove();
                    continue;
                }
                if (p.getBounds().intersects(knight.getBounds())) {
                    knightHit();
                    iter.remove();
                    if (knight.getHealth() <= 0) {
                        return;
                    }
                }
            }
        }
        for (Spike spike : spikes) {
            if (spike.getBounds().intersects(knight.getBounds()) && !knight.isInvincible()) {
                knightHit();
                if (knight.getHealth() <= 0) return;
            }
        }
        if (knight.getYPos() + knight.getHeight() >= groundHeight) {
            knight.setPosition(knight.getXPos(), groundHeight - knight.getHeight());
            knight.setYVelocity(0);
            knight.setIsJumping(false);
            knight.stopClimbing();
            knight.setOnPlatform(false);
        }
        if (!levelChanging && door != null && door.isOpen()) {
            try {
                if (door.intersects(knight.getBounds())) {
                    levelChanging = true;        
                    try { door.setOpen(false); } catch (Exception ignore) {}
                    currentLevelNumber++;
                    System.out.println("Reached door, going to level " + currentLevelNumber);
                    if (currentLevelNumber > 3) {
                        if (timer != null) timer.stop();
                        frame.showGameWin(frame.elapsedTime, frame.deathCount);
                        return;
                    } else {
                        loadLevel(currentLevelNumber);
                        return; 
                    }
                }
            } catch (Exception ex) {
                Rectangle db = door.getBounds();
                if (db.intersects(knight.getBounds())) {
                    levelChanging = true;
                    try { door.setOpen(false); } catch (Exception ignore) {}
                    currentLevelNumber++;
                    if (currentLevelNumber > 3) {
                        if (timer != null) timer.stop();
                        frame.showGameWin(frame.elapsedTime, frame.deathCount);
                        timer.restart();
                        return;
                    } else {
                        loadLevel(currentLevelNumber);
                        return;
                    }
                }
            }
        }
        boolean onGlue = false;
        for (Glue glue : glues) {
            if (glue.getBounds().intersects(knight.getBounds())) {
                onGlue = true;
                break;
            }
        }
        knight.setOnGlue(onGlue);
        if (!knight.isClimbing()) knight.setSpeed(onGlue ? 1 : 5);
        repaint();
    }
    private void knightHit() {
        if (!knight.isInvincible()) {
            knight.takeDamage(1);
            System.out.println("Knight hit -> health=" + knight.getHealth());
            if (knight.getHealth() <= 0) {
                if (timer != null) timer.stop();
                frame.deathCount++;
                System.out.println("Knight died -> showGameOver");
                frame.showGameOver(frame.elapsedTime, currentLevelNumber, frame.deathCount);
            } else {
            }
        } else {
        }
    }
    public void pauseGame() {
        if (paused) return;
        paused = true;
        if (timer != null) timer.stop();
        leftPressed = rightPressed = upPressed = downPressed = spacePressed = false;
        repaint();
    }
    public void resumeGame() {
        if (!paused) return;
        paused = false;
        if (timer != null) timer.start();
        SwingUtilities.invokeLater(this::requestFocusInWindow); 
        repaint();
    }
    public boolean isPaused() {
        return paused;
    }
    @Override
    public void keyPressed(KeyEvent e) {
        if (paused) return;
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> leftPressed = true;
            case KeyEvent.VK_RIGHT -> rightPressed = true;
            case KeyEvent.VK_SPACE -> spacePressed = true;
            case KeyEvent.VK_UP -> upPressed = true;
            case KeyEvent.VK_DOWN -> downPressed = true;
        }
    }
    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> {
                leftPressed = false;
                if (!rightPressed) knight.stopWalking();
            }
            case KeyEvent.VK_RIGHT -> {
                rightPressed = false;
                if (!leftPressed) knight.stopWalking();
            }
            case KeyEvent.VK_UP -> upPressed = false;
            case KeyEvent.VK_DOWN -> downPressed = false;
        }
    }
    @Override
    public void keyTyped(KeyEvent e) {}
}
