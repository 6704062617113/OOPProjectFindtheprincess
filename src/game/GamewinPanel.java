package game;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
public class GamewinPanel extends JPanel {
    private int elapsedTime;
    private int deathCount;
    private BufferedImage backgroundImage;
    public GamewinPanel(MainFrame frame, int elapsedTime,int deathCount) {
        this.elapsedTime = elapsedTime;
        this.deathCount = deathCount;
        setLayout(null);
        try {
            backgroundImage = ImageIO.read(getClass().getResource("/resources/win_background.png"));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("ไม่สามารถโหลดภาพพื้นหลัง Game Win ได้");
        }
        JButton restartButton = new JButton("Restart");
        restartButton.setBounds(400, 350, 200, 50);
        add(restartButton);
        restartButton.addActionListener(e -> frame.startGame());
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
        g.setColor(new Color(255, 255, 255, 200));
        g.fillRoundRect(350, 140, 300, 160, 15, 15);
        g.setFont(new Font("Arial", Font.BOLD, 36));
        g.setColor(Color.RED);
        g.drawString("Game Win", 405, 190);
        g.setColor(Color.BLACK);
        g.drawString("Deaths: " + deathCount, 425, 235);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Time: " + elapsedTime + "s", 450, 270);
    }
}