package xadrez;
public abstract class Peca {
    protected Coordenada coords;
    protected Jogador jogador;
    private String simbolo;
    public Peca(int x, int y, Jogador jogador) {
        this.coords = new Coordenada(x, y);
        this.jogador = jogador;
    }
    
    public String getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }

    public Jogador getJogador() {
        return jogador;
    }
    
    //esta nos limites do tabuleiro? tem uma peça sua no lugar? a peça esta no mesmo canto?
    public boolean podeAqui(int x, int y){
        if(x > 7 || x < 0 || y > 7 || y < 0){
            return false;
        }
        if(qualPeca(x, y) != null){
            if(qualPeca(x, y).jogador.equals(this.jogador)){
                return false;
            }
        }
        
        return true;
    }
    
    public abstract boolean regra(int X, int Y);
    //jogadasPeca() função que cria uma lista com as jogadas possiveis de uma peça
//uma jogada: peça, coord, é possivel? podeaqui(boolean): alcance do tabuleiro, casa ocupada. 
//regra(boolean).
//Se sim vai pra listaMovimentosPeca. e quando acabar retorna a lista.
    public abstract void jogadasPeca(boolean comRei);
    public boolean mover(int x, int y){
        if(this.regra(x, y)){
            if(this.ehPecaInimiga(x, y)){
                this.captura(this.qualPeca(x, y));
            }else{
                this.coords.setX(x);
                this.coords.setY(y);
            }
            return true;
        } else return false;
    }
    //reconhece se uma coordenada é inimiga
    public boolean ehPecaInimiga(int x, int y){
        if(qualPeca(x,y) != null && this.jogador != qualPeca(x, y).jogador){
            return true;
        }
        return false;
    }
    //Dada uma coordenada procura se há alguma peca e qual é
    public static Peca qualPeca(int x, int y){
        for(int i = 0; i < 32; i++){
            if(Pecas.listaPecas.get(i) != null){
                if(Pecas.listaPecas.get(i).coords.getX() == x && Pecas.listaPecas.get(i).coords.getY() == y){
                    return Pecas.listaPecas.get(i);
                }
            }
        }
        return null;
    }
    //Move a peca e captura excluindo a peca inimiga
    public void captura(Peca inimigo){
        int x = inimigo.coords.getX();
        int y = inimigo.coords.getY();
        this.coords.setX(x);
        this.coords.setY(y);
        for(int i = 0; i < 32; i++){
            if(inimigo.equals(Pecas.listaPecas.get(i))){
                Pecas.listaPecas.set(i, null);
                break;
            }
        }
    }
    
        // Simula o movimento, vê se o próprio rei fica em xeque e desfaz tudo.
    public boolean deixaReiEmXeque(int x, int y){
        int xo = coords.getX();
        int yo = coords.getY();
        Peca alvo = qualPeca(x, y);
        int idx = -1;
        if(alvo != null && alvo != this){
            idx = Pecas.listaPecas.indexOf(alvo);
            Pecas.listaPecas.set(idx, null);
        }
        coords.setX(x);
        coords.setY(y);

        King rei = (King) Pecas.listaPecas.get(0);
        if(rei.jogador != this.jogador) rei = (King) Pecas.listaPecas.get(1);
        boolean xeque = rei.ehXeque();

        coords.setX(xo);
        coords.setY(yo);
        if(idx >= 0) Pecas.listaPecas.set(idx, alvo);
        return xeque;
    }

    // Movimento completo: regra + não deixar o rei em xeque
    public boolean moverLegal(int x, int y){
        // roque já valida as casas atacadas dentro de King.roque
        if(this instanceof King && Math.abs(x - coords.getX()) == 2){
            return mover(x, y);
        }
        if(!regra(x, y)) return false;
        if(deixaReiEmXeque(x, y)) return false;
        return mover(x, y);
    }
}
