package xadrez;
public class Tower extends Peca{
    private boolean podeRoque = true;
    public Tower(int x, int y, Jogador jogador) {
        super(x, y, jogador);
        
        if(jogador.getCor().equals("Branco")){
            this.setSimbolo("♖");
        } else{
            this.setSimbolo("♜");
        }
    }

    public boolean isPodeRoque() {
        return podeRoque;
    }

    public void setPodeRoque(boolean podeRoque) {
        this.podeRoque = podeRoque;
    }
    
    
    
    @Override
    public boolean mover(int X, int Y){
        if(this.regra(X, Y)){
            if(this.ehPecaInimiga(X, Y)){
                this.captura(qualPeca(X, Y));
            }else{
                this.coords.setX(X);
                this.coords.setY(Y);
            }
            this.setPodeRoque(false);
            return true;
        } else return false;
    }
    
    @Override
    public boolean regra(int X, int Y){
        int Xo = this.coords.getX();
        int Yo = this.coords.getY();
        if(((X == Xo) ^ (Y == Yo)) && this.podeAqui(X, Y)){
            int dx = Integer.signum(X - Xo);
            int dy = Integer.signum(Y - Yo);
            int x1 = Xo + dx, y1 = Yo + dy;
            while(x1 != X || y1 != Y){
                if(qualPeca(x1, y1) != null) return false;
                x1 += dx;
                y1 += dy;
            }
            return true;
        }
        return false;
    }
    @Override
    public void jogadasPeca(boolean comRei){
        int Xo = this.coords.getX();
        int Yo = this.coords.getY();
        Yo++;
        while(true){
            if(this.podeAqui(Xo, Yo) && this.regra(Xo, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo, Yo);
                Pecas.listaJogadas.add(j);
                Yo++;
            }else{
                break;
            }
        }
        Yo = this.coords.getY();
        Yo--;
        while(true){
            if(this.podeAqui(Xo, Yo) && this.regra(Xo, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo, Yo);
                Pecas.listaJogadas.add(j);
                Yo--;
            }else{
                break;
            }
        }
        Yo = this.coords.getY();
        Xo++;
        while(true){
            if(this.podeAqui(Xo, Yo) && this.regra(Xo, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo, Yo);
                Pecas.listaJogadas.add(j);
                Xo++;
            }else{
                break;
            }
        }
        Xo = this.coords.getX();
        Xo--;
        while(true){
            if(this.podeAqui(Xo, Yo) && this.regra(Xo, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo, Yo);
                Pecas.listaJogadas.add(j);
                Xo--;
            }else{
                break;
            }
        }
    }
}
