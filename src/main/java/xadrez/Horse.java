package xadrez;
public class Horse extends Peca{
    public Horse(int x, int y, Jogador jogador) {
        super(x, y, jogador);
        
        if(jogador.getCor().equals("Branco")){
            this.setSimbolo("♘");
        } else{
            this.setSimbolo("♞");
        }
    }
    
    @Override
    public boolean regra(int X, int Y){
        int dX = Math.abs(X - this.coords.getX());
        int dY = Math.abs(Y - this.coords.getY());
        if(((dX == 1 && dY == 2) || (dX == 2 && dY == 1)) && this.podeAqui(X, Y)){
            return true;
        }else return false;
    }
    
    @Override
    public void jogadasPeca(boolean comRei){
        int Xo = this.coords.getX();
        int Yo = this.coords.getY();
        if(this.podeAqui(Xo + 1, Yo + 2) && this.regra(Xo + 1, Yo + 2)){
            JogadaPossivel j = new JogadaPossivel(this, Xo + 1, Yo + 2);
            Pecas.listaJogadas.add(j);
        }if(this.podeAqui(Xo - 1, Yo + 2) && this.regra(Xo - 1, Yo + 2)){
            JogadaPossivel j = new JogadaPossivel(this, Xo - 1, Yo + 2);
            Pecas.listaJogadas.add(j);
        }if(this.podeAqui(Xo - 2, Yo + 1) && this.regra(Xo - 2, Yo + 1)){
            JogadaPossivel j = new JogadaPossivel(this, Xo - 2, Yo + 1);
            Pecas.listaJogadas.add(j);
        }if(this.podeAqui(Xo - 2, Yo - 1) && this.regra(Xo - 2, Yo - 1)){
            JogadaPossivel j = new JogadaPossivel(this, Xo - 2, Yo - 1);
            Pecas.listaJogadas.add(j);
        }if(this.podeAqui(Xo - 1, Yo - 2) && this.regra(Xo - 1, Yo - 2)){
            JogadaPossivel j = new JogadaPossivel(this, Xo - 1, Yo - 2);
            Pecas.listaJogadas.add(j);
        }if(this.podeAqui(Xo + 1, Yo - 2) && this.regra(Xo + 1, Yo - 2)){
            JogadaPossivel j = new JogadaPossivel(this, Xo + 1, Yo - 2);
            Pecas.listaJogadas.add(j);
        }if(this.podeAqui(Xo + 2, Yo - 1) && this.regra(Xo + 2, Yo - 1)){
            JogadaPossivel j = new JogadaPossivel(this, Xo + 2, Yo - 1);
            Pecas.listaJogadas.add(j);
        }if(this.podeAqui(Xo + 2, Yo + 1) && this.regra(Xo + 2, Yo + 1)){
            JogadaPossivel j = new JogadaPossivel(this, Xo + 2, Yo + 1);
            Pecas.listaJogadas.add(j);
        }
    }
}
