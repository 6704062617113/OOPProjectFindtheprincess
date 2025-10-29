package level;

import character.Knight;
import enemy.Enemy;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import things.Door;
import things.Ladder;
import things.Platform;

public class Level1 extends GameLevel {
    public Level1() {
        background = new ImageIcon(this.getClass().getResource("/resources/bg_level1.png")).getImage();
        platforms = new ArrayList<>();
        platforms.add(new Platform(240, 375, 800, 10));
        platforms.add(new Platform(440, 200, 600, 10));  
        door = new Door(850, 125, 80, 80, "/resources/door1.png"); 
        ladders = new ArrayList<>();
        ladders.add(new Ladder(200, 375, 40, 200));
        ladders.add(new Ladder(400, 200, 40, 175)); 
        enemies = new ArrayList<>();
        Enemy enemy1 = new Enemy(800, 500);
        Enemy enemy2 = new Enemy(800, 325);
        spikes = new ArrayList<>();
        enemy1.setFacingRight(false);
        enemy2.setFacingRight(false);
        enemies.add(enemy1);
        enemies.add(enemy2);
    }
    @Override
    public void load(Knight knight) {
    }
    @Override
    public int getStartX() {
        return 50;
    }
    @Override
    public int getStartY() {
        return 490;
    }
    @Override
    public int getLevelNumber() {
        return 1;
    }
}