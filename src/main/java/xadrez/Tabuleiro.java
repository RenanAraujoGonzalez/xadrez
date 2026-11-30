package xadrez;
public class Tabuleiro {
    private final String[][] tab = new String[8][8];

    public String[][] getTab() {
        return tab;
    }
    
    
    public void atualizarTab() {
        zerarMatriz(this.tab);
        for(int i = 0; i < 32; i++){
            if(Pecas.listaPecas.get(i) != null){
                int x = Pecas.listaPecas.get(i).coords.getX();
                int y = Pecas.listaPecas.get(i).coords.getY();
                String c = Pecas.listaPecas.get(i).getSimbolo();
                this.tab[y][x] = c;
            }
        }
    }
    
    public static void zerarMatriz(String[][] tab) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                tab[i][j] = null;
            }
        }
    }

    
    public void atualizarVisualizar(){
        this.atualizarTab();
        // Loop para cada linha do tabuleiro
        for (int i = 7; i >= 0; i--) {
            // 1. Imprime a linha divisória horizontal superior de cada célula
            for (int j = 0; j < 8; j++) {
                System.out.print("+---");
            }
            System.out.println("+"); // Fecha a borda direita da linha

            // 2. Imprime o conteúdo da célula e as divisórias verticais
            for (int j = 0; j < 8; j++) {
                // Alterna a cor das casas usando espaços ou caracteres ASCII (Ex: █)
                if ((i + j) % 2 == 0) {
                    if(this.tab[i][j] != null){
                        System.out.print("|█" +  this.tab[i][j] + "█");
                    }else{
                        System.out.print("|███"); // Casa clara
                    }
                    
                } else {
                    if(this.tab[i][j] != null){
                        System.out.print("| " + this.tab[i][j] + " ");
                    }else{
                        System.out.print("|   "); // Casa escura
                    }
                }
            }
            System.out.println("|"); // Fecha a borda direita do conteúdo
        }

        // Imprime a última linha divisória inferior do tabuleiro
        for (int j = 0; j < 8; j++) {
            System.out.print("+---");
        }
        System.out.println("+");
    }
}
