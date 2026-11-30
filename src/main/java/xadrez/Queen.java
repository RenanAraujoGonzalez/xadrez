package xadrez;
public class Queen extends Peca{
    public Queen(int x, int y, Jogador jogador) {
        super(x, y, jogador);
        
        if(jogador.getCor().equals("Branco")){
            this.setSimbolo("♕");
        } else{
            this.setSimbolo("♛");
        }
    }
    
    @Override
    public boolean regra(int X, int Y){
        int Xo = this.coords.getX();
        int Yo = this.coords.getY();
        boolean reta = (X == Xo) ^ (Y == Yo);
        boolean diagonal = X != Xo && Math.abs(X - Xo) == Math.abs(Y - Yo);
        if((reta || diagonal) && this.podeAqui(X, Y)){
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
    public void jogadasPeca(boolean comRei) {
        //Torre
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
        //Bispo
        Xo = this.coords.getX();
        Yo = this.coords.getY();
        Xo++;
        Yo++;
        while(true){
            if(this.podeAqui(Xo, Yo) && this.regra(Xo, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo, Yo);
                Pecas.listaJogadas.add(j);
                Xo++;
                Yo++;
            }else{
                break;
            }
        }
        Xo = this.coords.getX();
        Yo = this.coords.getY();
        Xo--;
        Yo++;
        while(true){
            if(this.podeAqui(Xo, Yo) && this.regra(Xo, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo, Yo);
                Pecas.listaJogadas.add(j);
                Xo--;
                Yo++;
            }else{
                break;
            }
        }
        Xo = this.coords.getX();
        Yo = this.coords.getY();
        Xo--;
        Yo--;
        while(true){
            if(this.podeAqui(Xo, Yo) && this.regra(Xo, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo, Yo);
                Pecas.listaJogadas.add(j);
                Xo--;
                Yo--;
            }else{
                break;
            }
        }
        Xo = this.coords.getX();
        Yo = this.coords.getY();
        Xo++;
        Yo--;
        while(true){
            if(this.podeAqui(Xo, Yo) && this.regra(Xo, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo, Yo);
                Pecas.listaJogadas.add(j);
                Xo++;
                Yo--;
            }else{
                break;
            }
        }
    }
    
}
