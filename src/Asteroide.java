import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Asteroide {
    private int x, y;
    private int largura = 30, altura = 30;
    private final int VELOCIDADE = 1;

    public Asteroide(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void mover() {
        y += VELOCIDADE;
    }

    public void desenhar(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(x, y, largura, altura);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, largura, altura);
    }

    public int getY() {
        return y;
    }
}