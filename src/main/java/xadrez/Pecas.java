package xadrez;
import java.util.ArrayList;
import java.util.List;
public class Pecas {
     // public: qualquer classe enxerga
    // static: pode ser acessado sem criar "new Pecas()"
    public static List<Peca> listaPecas = new ArrayList<>();
    public static List<JogadaPossivel> listaJogadas = new ArrayList<>();
    public static List<JogadaPossivel> listaJogadasGeral = new ArrayList<>();
    public static List<JogadaPossivel> listaJogadasVirtuais = new ArrayList<>();
}
//NomeDaClasse.nomeDoVetor
//Pecas.listaPecas
// Lendo o elemento na posição i
//Object elemento = NomeDaClasse.nomeDoVetor.get(i);

// Modificando o elemento na posição i
//NomeDaClasse.nomeDoVetor.set(i, "Novo Valor");
