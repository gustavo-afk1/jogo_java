
    
    import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Tiro {
    private int x, y;
    private final int VELOCIDADE = 5;
    private final int LARGURA = 3, ALTURA = 10;
    
    public Tiro(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void mover() {
        y -= VELOCIDADE;
    }

    public void desenhar(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(x, y, LARGURA, ALTURA);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, LARGURA, ALTURA);
    }

    public int getY() {
        return y;
    }
}

