package level;

import character.Knight;
import enemy.Enemy;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import things.Door;
import things.Glue;
import things.Ladder;
import things.Platform;
import things.Spike;
public class Level3 extends GameLevel {
    public Level3() {
        background = new ImageIcon(this.getClass().getResource("/resources/bg_level3.png")).getImage();
        platforms = new ArrayList<>();
        platforms.add(new Platform(0, 200, 700, 10));
        platforms.add(new Platform(240, 375, 800, 10));
        door = new Door(100, 125, 80, 80, "/resources/door3.png"); 
        ladders = new ArrayList<>();
        ladders.add(new Ladder(200, 375, 40, 200));
        ladders.add(new Ladder(700, 200, 40, 175));  
        enemies = new ArrayList<>();
        Enemy enemy1 = new Enemy(800, 325);
        Enemy enemy2 = new Enemy(100, 500);
        enemy1.setFacingRight(false);
        enemy2.setFacingRight(true);
        enemies.add(enemy1);
        enemies.add(enemy2);
        spikes = new ArrayList<>();
        spikes.add(new Spike(350, 530, 40, 20)); 
        spikes.add(new Spike(250, 180, 40, 20)); 
        glues = new ArrayList<>();
        glues.add(new Glue(600, 540, 100, 10)); 
        glues.add(new Glue(500, 190, 100, 10));
    }

    @Override
    public void load(Knight knight) {
    }

    @Override
    public int getStartX() {
        return 800;
    }

    @Override
    public int getStartY() {
        return 500;
    }

    @Override
    public int getLevelNumber() {
        return 3;
    }
}