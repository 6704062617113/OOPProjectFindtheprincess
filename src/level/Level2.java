package level;
import character.Knight;
import enemy.Enemy;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import things.Door;
import things.Ladder;
import things.Platform;
import things.Spike;
public class Level2 extends GameLevel {
    public Level2() {
        background = new ImageIcon(this.getClass().getResource("/resources/bg_level2.png")).getImage();
        platforms = new ArrayList<>();
        platforms.add(new Platform(0, 375, 700, 10));
        platforms.add(new Platform(240, 200, 800, 10)); 
        door = new Door(850, 125, 80, 80, "/resources/door2.png"); 
        ladders = new ArrayList<>();
        ladders.add(new Ladder(700, 375, 40, 200));
        ladders.add(new Ladder(200, 200, 40, 175)); 
        enemies = new ArrayList<>();
        Enemy enemy1 = new Enemy(800, 500);
        Enemy enemy2 = new Enemy(100, 325);
        enemy1.setFacingRight(false);
        enemy2.setFacingRight(true);
        enemies.add(enemy1);
        enemies.add(enemy2);
        spikes = new ArrayList<>();
        spikes.add(new Spike(200, 530, 40, 20)); 
        spikes.add(new Spike(500, 530, 40, 20));
        spikes.add(new Spike(450, 355, 40, 20));
        spikes.add(new Spike(350, 180, 40, 20));
        spikes.add(new Spike(700, 180, 40, 20)); 
    }
    @Override
    public void load(Knight knight) {
    }
    @Override
    public int getStartX() {
        return 40;
    }
    @Override
    public int getStartY() {
        return 500;
    }
    @Override
    public int getLevelNumber() {
        return 2;
    }
}