package game;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
public class MenuPanel extends JPanel {
    private BufferedImage backgroundImage;
    public MenuPanel(MainFrame frame) {
        setLayout(null);
        try {
            backgroundImage = ImageIO.read(getClass().getResource("/resources/menu_background.png"));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("ไม่พบภาพ menu_background.png");
        }
        JButton startButton = new JButton("Start Game");
        startButton.setBounds(400, 250, 200, 50);
        add(startButton);
        startButton.addActionListener(e -> {
            System.out.println("Start button clicked");
            frame.startGame();
        });
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        } else {
            g.setColor(new Color(100, 100, 150)); 
            g.fillRect(0, 0, getWidth(), getHeight());
        }
        g.setColor(new Color(255, 255, 255, 200));
        g.fillRoundRect(330, 120, 340, 60, 15, 15);
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 36));
        g.drawString("Find the princess", 350, 160);
    }
}