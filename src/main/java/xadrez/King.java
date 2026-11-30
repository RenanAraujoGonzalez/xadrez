package xadrez;
public class King extends Peca{
    private boolean podeRoque = true;
    public King(int x, int y, Jogador jogador) {
        super(x, y, jogador);
        
        if(jogador.getCor().equals("Branco")){
            this.setSimbolo("♔");
        } else{
            this.setSimbolo("♚");
        }
    }
    
    //King branco = (King) Pecas.listaPecas.get(0);
    //King preto = (King) Pecas.listaPecas.get(1);
    //Jogador inimigo = (this.jogador.equals(branco.jogador)) ? preto.jogador : branco.jogador;
    @Override
    public boolean mover(int x, int y){
        if(this.roque(x, y)) return true;
        if(this.regra(x, y)){
            if(this.ehPecaInimiga(x, y)){
                this.captura(qualPeca(x, y));
            }else{
                this.coords.setX(x);
                this.coords.setY(y);
            }
            this.podeRoque = false;
            return true;
        }
        return false;
    }
    //falta considerar se a casa esta ameaçada
    @Override
    public boolean regra(int X, int Y){
        int dX = Math.abs(X - this.coords.getX());
        int dY = Math.abs(Y - this.coords.getY());
        return (dX <= 1 && dY <= 1 && (dX + dY) > 0) && this.podeAqui(X, Y);
    }
    public boolean roque(int X, int Y){
    if(!this.podeRoque) return false;
    int Xo = this.coords.getX();
    int Yo = this.coords.getY();
    if(Y != Yo || Math.abs(X - Xo) != 2) return false;

    boolean curto = X > Xo;
    int passo = curto ? 1 : -1;
    int xTorre = curto ? 7 : 0;
    int xTorreDestino = Xo + passo;          // f (5) no curto, d (3) no longo

    // a torre precisa existir, ser sua e não ter se movido
    Peca t = qualPeca(xTorre, Yo);
    if(!(t instanceof Tower torre) || torre.getJogador() != this.jogador || !torre.isPodeRoque()){
        return false;
    }

    // todas as casas entre o rei e a torre precisam estar vazias
    for(int x = Xo + passo; x != xTorre; x += passo){
        if(qualPeca(x, Yo) != null) return false;
    }

    // rei não pode estar em xeque, passar por casa atacada, nem terminar em casa atacada
    King branco = (King) Pecas.listaPecas.get(0);
    King preto = (King) Pecas.listaPecas.get(1);
    Jogador inimigo = (this.jogador.equals(branco.jogador)) ? preto.jogador : branco.jogador;
    for(JogadaPossivel j : inimigo.casasAtacadasPor()){
        if(j.getY() == Yo && (j.getX() == Xo || j.getX() == Xo + passo || j.getX() == X)){
            return false;
        }
    }

    this.coords.setX(X);
    torre.coords.setX(xTorreDestino);
    this.podeRoque = false;
    return true;
}

    @Override
    public void jogadasPeca(boolean comRei) {
        int Xo = this.coords.getX();
        int Yo = this.coords.getY();
        if(comRei){
            if(this.podeAqui(Xo, Yo + 1) && this.regra(Xo, Yo + 1)){
            JogadaPossivel j = new JogadaPossivel(this, Xo, Yo + 1);
            Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo + 1, Yo + 1) && this.regra(Xo + 1, Yo + 1)){
                JogadaPossivel j = new JogadaPossivel(this, Xo + 1, Yo + 1);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo - 1, Yo + 1) && this.regra(Xo - 1, Yo + 1)){
                JogadaPossivel j = new JogadaPossivel(this, Xo - 1, Yo + 1);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo, Yo - 1) && this.regra(Xo, Yo - 1)){
                JogadaPossivel j = new JogadaPossivel(this, Xo, Yo - 1);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo + 1, Yo - 1) && this.regra(Xo + 1, Yo - 1)){
                JogadaPossivel j = new JogadaPossivel(this, Xo + 1, Yo - 1);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo - 1, Yo - 1) && this.regra(Xo - 1, Yo - 1)){
                JogadaPossivel j = new JogadaPossivel(this, Xo - 1, Yo - 1);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo + 1, Yo) && this.regra(Xo + 1, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo + 1, Yo);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo - 1, Yo) && this.regra(Xo - 1, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo - 1, Yo);
                Pecas.listaJogadas.add(j);
            }
        }else{
            if(this.podeAqui(Xo, Yo + 1)){
                JogadaPossivel j = new JogadaPossivel(this, Xo, Yo + 1);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo + 1, Yo + 1)){
                JogadaPossivel j = new JogadaPossivel(this, Xo + 1, Yo + 1);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo + 1, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo + 1, Yo);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo + 1, Yo - 1)){
                JogadaPossivel j = new JogadaPossivel(this, Xo + 1, Yo - 1);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo, Yo - 1)){
                JogadaPossivel j = new JogadaPossivel(this, Xo, Yo - 1);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo - 1, Yo - 1)){
                JogadaPossivel j = new JogadaPossivel(this, Xo - 1, Yo - 1);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo - 1, Yo)){
                JogadaPossivel j = new JogadaPossivel(this, Xo - 1, Yo);
                Pecas.listaJogadas.add(j);
            }if(this.podeAqui(Xo - 1, Yo + 1)){
                JogadaPossivel j = new JogadaPossivel(this, Xo - 1, Yo + 1);
                Pecas.listaJogadas.add(j);
            }
        }
        
    }

    
    
    
    public boolean ehXeque(){
        King branco = (King) Pecas.listaPecas.get(0);
        King preto = (King) Pecas.listaPecas.get(1);
        Jogador inimigo = (this.jogador.equals(branco.jogador)) ? preto.jogador : branco.jogador;
        int Xo = this.coords.getX();
        int Yo = this.coords.getY();
        for(JogadaPossivel j : inimigo.casasAtacadasPor()){
            if(Xo == j.getX() && Yo == j.getY()){
                return true;// verifica possivel mate
            }
        }
        return false;// verifica possivel afogamento se this.jogador.movimentosLegais(this.jogador) == null
        //Liste todas as peças do adversário.
        //Calcule os movimentos legais delas.
        //movimentosLegais
        //Se a casa atual do Rei estiver na lista de alvos de qualquer peça inimiga, o Rei está em xeque.
        //Se não estiver, pare aqui (não é mate).
        
    }
    public boolean ehXequeMate(){
        return !this.jogador.temMovimentoLegal();
    }
}
//verificaTabuleiro(): normal, xeque, mate, afogamento.
//laço: seleciona peça, entrada: possivel executa movimento quebra laço, invalida continua laço.
//troca jogador