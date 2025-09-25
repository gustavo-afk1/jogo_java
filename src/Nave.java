import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;
import java.net.URL;

public class Nave {
    private int x, y;
    private int largura, altura;
    private Image imagem;
    
    // Define o tamanho da nave para o efeito de pixel-art
    private final int LARGURA_NAVE = 30;
    private final int ALTURA_NAVE = 30;

    public Nave(int x, int y) {
        this.x = x;
        this.y = y;
        carregarImagem();
    }

    private void carregarImagem() {
        // Usa o ClassLoader de forma mais robusta para encontrar a imagem
        URL url = getClass().getResource("nave2.png");
        
        if (url != null) {
            ImageIcon ii = new ImageIcon(url);
            
            // Redimensiona a imagem com qualidade
            imagem = ii.getImage().getScaledInstance(LARGURA_NAVE, ALTURA_NAVE, Image.SCALE_SMOOTH);
            
            // As variáveis de largura e altura agora usam o novo tamanho
            largura = LARGURA_NAVE;
            altura = ALTURA_NAVE;
        } else {
            // Caso a imagem não seja encontrada, desenha um quadrado preto no lugar
            System.err.println("Imagem 'nave.png' não encontrada. Verifique se o arquivo está na pasta 'src'.");
            largura = LARGURA_NAVE;
            altura = ALTURA_NAVE;
            imagem = new ImageIcon().getImage(); // Cria uma imagem em branco
        }
    }

    public void mover(int dx) {
        x += dx;
    }

    public void desenhar(Graphics g) {
        // Se a imagem não for nula, desenha a imagem. Caso contrário, desenha um quadrado preto.
        if (imagem != null) {
            g.drawImage(imagem, x, y, null);
        } else {
            
            g.fillRect(x, y, largura, altura);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, largura, altura);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}