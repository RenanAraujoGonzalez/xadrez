package xadrez;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.input.MouseAction;
import com.googlecode.lanterna.input.MouseActionType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.MouseCaptureMode;

import java.io.IOException;
public class Xadrez {
    private static final int ORIGEM_X = 5;
    private static final int ORIGEM_Y = 3;
    private static final int LARGURA_CASA = 5;
    private static final int ALTURA_CASA = 3;
    
    private static String casaClicada = "Nenhuma";
    private static Coordenada c;
    private static Peca p;
    public static void main(String[] args) {
        Tabuleiro jogo = new Tabuleiro();
        System.out.print("Nome do jogador 1: ");
        String nome = Entrada.LEITOR.nextLine();
        Jogador j1 = new Jogador(nome, "Branco");
        System.out.print("Nome do jogador 2: ");
        nome = Entrada.LEITOR.nextLine();
        Jogador j2 = new Jogador(nome, "Preto");
        Jogador atual = j1;
        //Rei Branco
        Pecas.listaPecas.add(new King(4, 0, j1));
        King branco = (King) Pecas.listaPecas.get(0);
        //Rei Preto
        Pecas.listaPecas.add(new King(4, 7, j2));
        King preto = (King) Pecas.listaPecas.get(1);
        //Peões brancos e Pretos
        for(int i = 0; i < 8; i++){
            //Pawn p1 = new Pawn()
            Pecas.listaPecas.add(new Pawn(i, 1, j1));
            Pecas.listaPecas.add(new Pawn(i, 6, j2));
        }
        //Pecas Brancas
        Pecas.listaPecas.add(new Tower(0, 0, j1));
        Pecas.listaPecas.add(new Tower(7, 0, j1));
        Pecas.listaPecas.add(new Horse(1, 0, j1));
        Pecas.listaPecas.add(new Horse(6, 0, j1));
        Pecas.listaPecas.add(new Bishop(2, 0, j1));
        Pecas.listaPecas.add(new Bishop(5, 0, j1));
        Pecas.listaPecas.add(new Queen(3, 0, j1));
        
        //Pecas Pretas
        Pecas.listaPecas.add(new Tower(0, 7, j2));
        Pecas.listaPecas.add(new Tower(7, 7, j2));
        Pecas.listaPecas.add(new Horse(1, 7, j2));
        Pecas.listaPecas.add(new Horse(6, 7, j2));
        Pecas.listaPecas.add(new Bishop(2, 7, j2));
        Pecas.listaPecas.add(new Bishop(5, 7, j2));
        Pecas.listaPecas.add(new Queen(3, 7, j2));
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        factory.setMouseCaptureMode(MouseCaptureMode.CLICK_RELEASE);
        try{
            Screen screen = factory.createScreen();
            screen.startScreen();
            TextGraphics tg = screen.newTextGraphics();
            // 1. Desenha o estado inicial da tela ANTES de entrar no loop
            screen.clear();
            desenharTabuleiro(tg, screen, jogo);
            desenharInterfaceDeStatus(tg);
            screen.refresh();
            
            boolean rodando = true;
            while (rodando) {
                // 2. readInput() pausa o programa aqui até receber um clique ou tecla
                KeyStroke input = screen.readInput();
                
                // Se pressionar ESC ou fechar a janela, sai do loop
                if (input.getKeyType() == KeyType.Escape || input.getKeyType() == KeyType.EOF) {
                    rodando = false;
                    continue; 
                }
                
                // Identifica se a entrada foi um clique de mouse
                if (input instanceof MouseAction) {
                    MouseAction mouseAction = (MouseAction) input;
                    
                    if (mouseAction.getActionType() == MouseActionType.CLICK_DOWN) {
                        
                        if(processarClique(mouseAction.getPosition()) != null){
                            c = processarClique(mouseAction.getPosition());
                        }
                        //Peca.qualPeca(c.getX(),c.getY()).jogador == j1
                        // 3. Atualiza a tela APENAS depois de um clique ocorrer
                        // Como os métodos já preenchem os fundos com cor, 
                        // não precisamos nem chamar screen.clear() aqui, o que elimina totalmente o piscar.
                        desenharTabuleiro(tg, screen, jogo);
                        desenharInterfaceDeStatus(tg);
                        screen.refresh();
                    }
                    
                }
                if(c != null && p == null){//selecionar peca
                    Peca pecaClicada = Peca.qualPeca(c.getX(), c.getY());
                    if(pecaClicada != null && pecaClicada.jogador == atual){
                        p = pecaClicada;
                        c = null;
                    } else{
                        c = null;
                    }
                }
                if(p != null && c != null){//mover peca
                    if(p.moverLegal(c.getX(), c.getY())){
                        King reiAtual = (atual.equals(j1)) ? branco : preto;
                        King reiInimigo = (atual.equals(j1)) ? preto : branco;
                        atual = (atual == j1) ? j2 : j1;
                        if(fim(reiInimigo, reiAtual)){
                            rodando = false;
                        }
                    }
                    p = null;
                    c = null;
                }
                desenharTabuleiro(tg, screen, jogo);
                desenharInterfaceDeStatus(tg);
                screen.refresh();
            }
            
            screen.stopScreen();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static boolean fim(King rei, King adversario){
        if(rei.ehXeque()){
            if(rei.ehXequeMate()){
                System.out.println("Xeque Mate");
                System.out.println("Vencedor: " + adversario.jogador.getNome());
                return true;
            }
        }else if(!rei.jogador.temMovimentoLegal()){
            System.out.println("Afogamento");
            return true;
        }
        return false;
    }
    private static void desenharTabuleiro(TextGraphics tg, Screen screen, Tabuleiro jogo) {
        TextColor corClara = TextColor.ANSI.WHITE_BRIGHT;
        TextColor corEscura = TextColor.ANSI.BLACK_BRIGHT;
        
        // Pinta o fundo de preto para garantir margens limpas
        tg.setBackgroundColor(TextColor.ANSI.BLACK);
        tg.fillRectangle(new TerminalPosition(0, 0), screen.getTerminalSize(), ' ');
        jogo.atualizarTab();
        for (int c = 0; c < 8; c++) {
            char letra = (char) ('A' + c);
            tg.putString(ORIGEM_X + (c * LARGURA_CASA) + (LARGURA_CASA / 2), ORIGEM_Y - 1, String.valueOf(letra));
        }

        for (int l = 0; l < 8; l++) {
            int numero = 8 - l;
            tg.putString(ORIGEM_X - 2, ORIGEM_Y + (l * ALTURA_CASA) + (ALTURA_CASA / 2), String.valueOf(numero));
        }

        for (int linha = 0; linha < 8; linha++) {
            for (int coluna = 0; coluna < 8; coluna++) {
                TextColor corFundo = ((linha + coluna) % 2 == 0) ? corClara : corEscura;

                TerminalPosition posicaoCasa = new TerminalPosition(
                        ORIGEM_X + (coluna * LARGURA_CASA),
                        ORIGEM_Y + (linha * ALTURA_CASA)
                );
                TerminalSize tamanhoCasa = new TerminalSize(LARGURA_CASA, ALTURA_CASA);

                tg.setBackgroundColor(corFundo);
                tg.setForegroundColor(TextColor.ANSI.BLACK);
                tg.fillRectangle(posicaoCasa, tamanhoCasa, ' ');//5 3
                String emoji = jogo.getTab()[7 - linha][coluna];
                if(emoji == null){
                    emoji = " ";
                }
                //tg.putString(posicaoCasa, emoji);
                tg.putString(ORIGEM_X + (coluna * LARGURA_CASA) + 2,ORIGEM_Y + (linha * ALTURA_CASA) + 1, emoji);
                
            }
        }
    }
    private static void desenharInterfaceDeStatus(TextGraphics tg) {
        // Redesenha o texto do status. O fundo preto do tabuleiro já apagou o texto anterior
        tg.setBackgroundColor(TextColor.ANSI.WHITE);
        tg.putString(5, 1, "Pressione ESC para sair.");
        tg.putString(5, ORIGEM_Y + (8 * ALTURA_CASA) + 2, "Casa Clicada: " + casaClicada + "   "); // Espaços extras no final limpam resíduos do texto anterior
    }
    private static Coordenada processarClique(TerminalPosition mousePos) {
        int cliqueX = mousePos.getColumn();
        int cliqueY = mousePos.getRow();

        int xRelativo = cliqueX - ORIGEM_X;
        int yRelativo = cliqueY - ORIGEM_Y;

        if (xRelativo < 0 || yRelativo < 0) return null;

        int colunaXadrez = xRelativo / LARGURA_CASA;
        int linhaXadrez = yRelativo / ALTURA_CASA;

        if (colunaXadrez >= 0 && colunaXadrez < 8 && linhaXadrez >= 0 && linhaXadrez < 8) {
            char letraColuna = (char) ('A' + colunaXadrez);
            int numeroLinha = 8 - linhaXadrez; 
            Coordenada casa = new Coordenada(colunaXadrez, 7 - linhaXadrez);
            casaClicada = "" + letraColuna + numeroLinha;
            return casa;
        }
        return null;
    }
    
}
//String nome = Entrada.LEITOR.nextLine();
//verificaTabuleiro(): normal, xeque, mate, afogamento.
//laço: seleciona peça, entrada: possivel executa movimento quebra laço, invalida continua laço.
//troca jogador