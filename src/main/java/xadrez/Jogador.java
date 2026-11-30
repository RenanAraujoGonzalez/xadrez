package xadrez;
import java.util.ArrayList;
import java.util.List;
public class Jogador {
    private String nome;
    private String cor;
    private int numPecas;
//tempo = x
    public Jogador(String nome, String cor) {
        this.nome = nome;
        this.cor = cor;
        
    }

    public int getNumPecas() {
        return numPecas;
    }

    public void setNumPecas(int numPecas) {
        this.numPecas = numPecas;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }
    
    
    //metodo numero de jogadas possiveis se 0 perde
    public void consultar(){
        
    }
    
    public void pausar(){
        
    }
    public void abandonar(){
        
    }
    public void pedirEmpate(){
        
    }
    ////Liste todas as peças do adversário.
        //Calcule os movimentos legais delas.
    public void movimentosLegais(){
        // 1 movmento legal de um jogador se refere a uma peça  e uma coordenada(x,y) possivel
        //retorna uma lista de coordenadas
        Pecas.listaJogadasGeral.clear();
        Pecas.listaJogadas.clear();
        for(int i = 0; i < 32; i++){
            if(Pecas.listaPecas.get(i) != null && Pecas.listaPecas.get(i).getJogador().equals(this)){
                Peca p = Pecas.listaPecas.get(i);
                p.jogadasPeca(true);
                Pecas.listaJogadasGeral.addAll(Pecas.listaJogadas);
                Pecas.listaJogadas.clear();
            }
        }
    }
    public List<JogadaPossivel> casasAtacadasPor(){
        //Pecas.listaJogadasGeral.clear();
        //Pecas.listaJogadas.clear();
        List<JogadaPossivel> atacadas = new ArrayList<>();
        
        for(int i = 0; i < 32; i++){
            Peca p = Pecas.listaPecas.get(i);
            if(p != null && p.getJogador().equals(this)){
                List<JogadaPossivel> salvas = new ArrayList<>(Pecas.listaJogadas);
                Pecas.listaJogadas.clear();
                p.jogadasPeca(false);              
                atacadas.addAll(Pecas.listaJogadas);
                Pecas.listaJogadas.clear();
                Pecas.listaJogadas.addAll(salvas);
                
            }
        }
        return atacadas;
    }
    public boolean temMovimentoLegal(){
        movimentosLegais();
        List<JogadaPossivel> todas = new ArrayList<>(Pecas.listaJogadasGeral);
        for(JogadaPossivel j : todas){
            if(!j.getP().deixaReiEmXeque(j.getX(), j.getY())) return true;
        }
        return false;
    }
} 
//jogadasPeca() função que cria uma lista com as jogadas possiveis de uma peça
//uma jogada: peça, coord, é possivel? podeaqui(boolean): alcance do tabuleiro, casa ocupada. 
//regra(boolean).
//Se sim vai pra listaMovimentosPeca. e quando acabar retorna a lista.

//movimentosLegais()
//primeiro acha uma peça sua, executa jogadasPeca() e concatena a listaMovimentosPeca à listaCoordenadas
//pula pra proxima peça sua, ate acabar e retornar a listacoordanadas