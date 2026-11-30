package xadrez;
public class Bishop extends Peca{
    public Bishop(int x, int y, Jogador jogador) {
        super(x, y, jogador);
        
        if(jogador.getCor().equals("Branco")){
            this.setSimbolo("♗");
        } else{
            this.setSimbolo("♝");
        }
    }
    
    @Override
    public boolean regra(int X, int Y){
        int Xo = this.coords.getX();
        int Yo = this.coords.getY();
        if(Math.abs(X - Xo ) == Math.abs(Y - Yo) && this.podeAqui(X, Y)){
            int x1 = Xo, y1 = Yo;
            if(X > Xo && Y > Yo){//nordeste
                x1++;
                y1++;
                while(x1 < X){
                    if(qualPeca(x1, y1) != null){
                        return false;
                    }
                    x1++;
                    y1++;
                }
            } else if(X < x1 && Y > y1){ // noroeste
                x1--;
                y1++;
                while(x1 > X){
                    if(qualPeca(x1, y1) != null){
                        return false;
                    }
                    x1--;
                    y1++;
                }
            } else if(X < x1 && Y < y1){ // sudoeste
                x1--;
                y1--;
                while(x1 > X){
                    if(qualPeca(x1, y1) != null){
                        return false;
                    }
                    x1--;
                    y1--;
                }
            } else{ //sudeste
                x1++;
                y1--;
                while(x1 < X){
                    if(qualPeca(x1, y1) != null){
                        return false;
                    }
                    x1++;
                    y1--;
                }
            }
            return true;
        } else return false;
    }

    @Override
    public void jogadasPeca(boolean comRei) {
        int Xo = this.coords.getX();
        int Yo = this.coords.getY();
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
