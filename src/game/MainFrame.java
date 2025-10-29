package game;
import javax.swing.*;
public class MainFrame extends JFrame {
    public int elapsedTime = 0;
    public int deathCount = 0;
    private JLayeredPane layeredPane;
    private JButton pauseButton;
    public GamePanel currentGamePanel;
    public MainFrame() {
        setTitle("Find the princess");
        setSize(1000,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        layeredPane = new JLayeredPane();
        layeredPane.setLayout(null);
        setContentPane(layeredPane);
        setupPauseButton();
        showMenu();
        setVisible(true);
    }
    private void setupPauseButton() {
        pauseButton = new JButton("Pause");
        pauseButton.setBounds(700,20,100,30);
        pauseButton.setVisible(false);
        pauseButton.addActionListener(e -> {
            if (currentGamePanel != null) currentGamePanel.pauseGame();
        });
        layeredPane.add(pauseButton, JLayeredPane.PALETTE_LAYER);
    }
    public void showMenu() {
        layeredPane.removeAll();
        MenuPanel menu = new MenuPanel(this);
        menu.setBounds(0,0,getWidth(),getHeight());
        layeredPane.add(menu, JLayeredPane.DEFAULT_LAYER);
        pauseButton.setVisible(false);
        revalidate(); repaint();
    }
    public void startGame() {
        this.elapsedTime=0;
        GamePanel gp = new GamePanel(this);
        gp.setBounds(0,0,getWidth(),getHeight());
        layeredPane.removeAll();
        layeredPane.add(gp, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(pauseButton, JLayeredPane.PALETTE_LAYER);
        currentGamePanel = gp;
        pauseButton.setText("Pause");
        pauseButton.setVisible(true);
        revalidate(); repaint();
        SwingUtilities.invokeLater(() -> currentGamePanel.requestFocusInWindow());
    }
    public void showGameOver(int elapsedTime, int levelNumber, int deathCount) {
        layeredPane.removeAll();
        GameOverPanel p = new GameOverPanel(this, elapsedTime, levelNumber, deathCount);
        p.setBounds(0,0,getWidth(),getHeight());
        layeredPane.add(p, JLayeredPane.DEFAULT_LAYER);
        pauseButton.setVisible(false);
        revalidate(); repaint();
    }
    public void showGameWin(int elapsedTime, int deathCount) {
        layeredPane.removeAll();
        GamewinPanel p = new GamewinPanel(this, elapsedTime, deathCount);
        p.setBounds(0,0,getWidth(),getHeight());
        layeredPane.add(p, JLayeredPane.DEFAULT_LAYER);
        pauseButton.setVisible(false);
        revalidate(); repaint();
    }
    public void restartLevel(int levelNumber) {
        GamePanel gp = new GamePanel(this, levelNumber);
        gp.setBounds(0,0,getWidth(),getHeight());
        layeredPane.removeAll();
        layeredPane.add(gp, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(pauseButton, JLayeredPane.PALETTE_LAYER);
        currentGamePanel = gp;
        pauseButton.setVisible(true);
        revalidate(); repaint();
        SwingUtilities.invokeLater(() -> currentGamePanel.requestFocusInWindow());
    }
    public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new MainFrame());
}
}
