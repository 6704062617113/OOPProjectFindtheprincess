package game;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
public class GameOverPanel extends JPanel {
    private int elapsedTime;
    private int levelNumber;
    private int deathCount;
    private BufferedImage backgroundImage;
    public GameOverPanel(MainFrame frame, int elapsedTime, int levelNumber,int deathCount) {
        this.elapsedTime = elapsedTime;
        this.levelNumber = levelNumber;
        this.deathCount = deathCount;
        setLayout(null);
        try {
            switch (levelNumber) {
                case 1 -> backgroundImage = ImageIO.read(getClass().getResource("/resources/gameover_level1.png"));
                case 2 -> backgroundImage = ImageIO.read(getClass().getResource("/resources/gameover_level2.png"));
                case 3 -> backgroundImage = ImageIO.read(getClass().getResource("/resources/gameover_level3.png"));
                default -> backgroundImage = ImageIO.read(getClass().getResource("/resources/gameover_background.png"));
            }
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("ไม่สามารถโหลดภาพพื้นหลัง Game Over ได้");
            backgroundImage = null;
        }
        JButton restartButton = new JButton("Restart Level " + levelNumber);
        restartButton.setBounds(400, 320, 200, 50);
        add(restartButton);
        restartButton.addActionListener(e -> frame.restartLevel(levelNumber));
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        } else {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, getWidth(), getHeight());
        }
        g.setColor(new Color(255, 255, 255, 200));
        g.fillRoundRect(350, 140, 300, 160, 15, 15);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.setColor(Color.RED);
        g.drawString("Game Over - Level " + levelNumber, 360, 190);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.setColor(Color.BLACK);
        g.drawString("Deaths: " + deathCount, 430, 235);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.setColor(Color.BLACK);
        g.drawString("Time: " + elapsedTime + "s", 440, 270);
    }
}