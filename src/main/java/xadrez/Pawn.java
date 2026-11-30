package xadrez;
public class Pawn extends Peca{
    private boolean puloDuplo = true;
    public Pawn(int x, int y, Jogador jogador) {
        super(x, y, jogador);
        
        if(jogador.getCor().equals("Branco")){
            this.setSimbolo("♙");
        } else{
            this.setSimbolo("♟️");
        }
    }

    public boolean isPuloDuplo() {
        return puloDuplo;
    }

    public void setPuloDuplo(boolean puloDuplo) {
        this.puloDuplo = puloDuplo;
    }
    
    String cor = this.getJogador().getCor();
    public void transformar(){
        String c;
        while(true){
            System.out.print("Digite para Rainha(1), Cavalo(2), Torre(3), Bispo(4): ");
            int peca = Entrada.LEITOR.nextInt();
            if(peca == 1){
                c = (cor.equals("Branco")) ? "Q" : "q"; break;
            }else if(peca == 2){
                c = (cor.equals("Branco")) ? "H" : "h"; break;
            }else if(peca == 3){
                c = (cor.equals("Branco")) ? "T" : "t"; break;
            }else if(peca == 4){
                c = (cor.equals("Branco")) ? "B" : "b"; break;
            }else{
                System.out.println("Entrada inválida");
            }
        }
        this.setSimbolo(c);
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
            this.setPuloDuplo(false);
            return true;
        } else return false;
    }
    
    @Override
    public boolean regra(int X, int Y){
        int Xo = this.coords.getX();
        int Yo = this.coords.getY();
        int dir = cor.equals("Branco") ? 1 : -1;
        if(X == Xo && Y == Yo + dir && qualPeca(X, Y) == null) return true;
        if(this.puloDuplo && X == Xo && Y == Yo + 2*dir
                && qualPeca(Xo, Yo + dir) == null && qualPeca(X, Y) == null) return true;
        if(Math.abs(X - Xo) == 1 && Y == Yo + dir && this.ehPecaInimiga(X, Y)) return true;
        return false;
    }
    //jogadasPeca() função que cria uma lista com as jogadas possiveis de uma peça
//uma jogada: peça, coord, é possivel? podeaqui(boolean): alcance do tabuleiro, casa ocupada. 
//regra(boolean).
//Se sim vai pra listaMovimentosPeca. e quando acabar retorna a lista.
    @Override
    public void jogadasPeca(boolean comRei){
        int Xo = this.coords.getX();
        int Yo = this.coords.getY();
        int dir = cor.equals("Branco") ? 1 : -1;
        if(!comRei){
            for(int dx : new int[]{-1, 1}){
                int x = Xo + dx, y = Yo + dir;
                if(x >= 0 && x <= 7 && y >= 0 && y <= 7){
                    Pecas.listaJogadas.add(new JogadaPossivel(this, x, y));
                }
            }
            return;
        }
        int[][] alvos = {{Xo, Yo + dir}, {Xo, Yo + 2*dir}, {Xo + 1, Yo + dir}, {Xo - 1, Yo + dir}};
        for(int[] a : alvos){
            if(this.podeAqui(a[0], a[1]) && this.regra(a[0], a[1])){
                Pecas.listaJogadas.add(new JogadaPossivel(this, a[0], a[1]));
            }
        }
    }
}
