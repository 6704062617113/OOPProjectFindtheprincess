package level;

import character.Knight;
import enemy.Enemy;
import java.awt.Image;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import things.Door;
import things.Glue;
import things.Ladder;
import things.Platform;
import things.Spike;

public abstract class GameLevel {
    protected Image background;
    protected List<Platform> platforms = new ArrayList<>();
    protected Door door;
    protected List<Ladder> ladders = new ArrayList<>();
    protected List<Enemy> enemies = new ArrayList<>();
    protected List<Spike> spikes = new ArrayList<>();
    protected List<Glue> glues = new ArrayList<>();
    public abstract void load(Knight knight);
    public abstract int getStartX();
    public abstract int getStartY();
    public abstract int getLevelNumber();
    public final List<Platform> getPlatforms() {
        return Collections.unmodifiableList(platforms);
    }
    public final Door getDoor() {
        return door;
    }
    public final List<Ladder> getLadders() {
        return Collections.unmodifiableList(ladders);
    }
    public final List<Enemy> getEnemies() {
        return Collections.unmodifiableList(enemies);
    }
    public final List<Spike> getSpikes() {
        return Collections.unmodifiableList(spikes);
    }
    public final List<Glue> getGlues() {
        return Collections.unmodifiableList(glues);
    }
    public final Image getBackgroundImage() {
        return background;
    }
}