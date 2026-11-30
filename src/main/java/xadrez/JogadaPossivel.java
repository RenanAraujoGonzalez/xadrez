package xadrez;
public class JogadaPossivel {
    private Peca p;
    private int x;
    private int y;

    public JogadaPossivel(Peca p, int x, int y) {
        this.p = p;
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Peca getP() {
        return p;
    }
    
    
}
