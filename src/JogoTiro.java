
   
    import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class JogoTiro extends JPanel implements ActionListener {

    private final int LARGURA = 800;
    private final int ALTURA = 600;
    private final int VELOCIDADE_NAVE = 8;

    private Timer timer;
    private Nave nave;
    private List<Tiro> tiros;
    private List<Asteroide> asteroides;
    private Random random;

    public JogoTiro() {
        initGame();
    }

    private void initGame() {
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());

        nave = new Nave(LARGURA / 2, ALTURA -   60);
        tiros = new ArrayList<>();
        asteroides = new ArrayList<>();
        random = new Random();

        timer = new Timer(16, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        desenhar(g);
    }

    private void desenhar(Graphics g) {
        nave.desenhar(g);

        for (Tiro tiro : tiros) {
            tiro.desenhar(g);
        }

        for (Asteroide asteroide : asteroides) {
            asteroide.desenhar(g);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        atualizar();
        repaint();
    }

    private void atualizar() {
        // Mover tiros e remover os que saem da tela
        Iterator<Tiro> itTiros = tiros.iterator();
        while (itTiros.hasNext()) {
            Tiro tiro = itTiros.next();
            tiro.mover();
            if (tiro.getY() < 0) {
                itTiros.remove();
            }
        }

        // Mover asteroides e remover os que saem da tela
        Iterator<Asteroide> itAsteroide = asteroides.iterator();
        while (itAsteroide.hasNext()) {
            Asteroide asteroide = itAsteroide.next();
            asteroide.mover();
            if (asteroide.getY() > ALTURA) {
                itAsteroide.remove();
            }
        }

        // Gerar novos asteroides
        if (random.nextInt(100) < 3) { // 3% de chance de gerar um novo asteroide a cada frame
            asteroides.add(new Asteroide(random.nextInt(LARGURA - 30), -30));
        }

        // Detecção de colisão entre tiros e asteroides
        itTiros = tiros.iterator();
        while (itTiros.hasNext()) {
            Tiro tiro = itTiros.next();
            itAsteroide = asteroides.iterator();
            while (itAsteroide.hasNext()) {
                Asteroide asteroide = itAsteroide.next();
                if (tiro.getBounds().intersects(asteroide.getBounds())) {
                    itAsteroide.remove();
                    itTiros.remove();
                    break; // Sai do loop interno para evitar erros
                }
            }
        }

        // Colisão entre nave e asteroides
        for (Asteroide asteroide : asteroides) {
            if (nave.getBounds().intersects(asteroide.getBounds())) {
                System.out.println("Fim de Jogo!");
                timer.stop();
            }
        }
    }

    private class TAdapter extends KeyAdapter {
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            nave.mover(-VELOCIDADE_NAVE);
        }
        if (key == KeyEvent.VK_RIGHT) {
            nave.mover(VELOCIDADE_NAVE);
        }
        if (key == KeyEvent.VK_SPACE) {
            // Ajusta a posição x do tiro para o centro da nave
            // (largura da nave / 2) - (largura do tiro / 2)
            int tiroX = nave.getX() + 25 - 1; 

            // Ajusta a posição y do tiro para o topo da nave
            int tiroY = nave.getY(); 

            tiros.add(new Tiro(tiroX, tiroY));
        }
    }
}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Jogo de Tiro");
        JogoTiro jogo = new JogoTiro();
        frame.add(jogo);
        frame.setSize(jogo.LARGURA, jogo.ALTURA);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}




