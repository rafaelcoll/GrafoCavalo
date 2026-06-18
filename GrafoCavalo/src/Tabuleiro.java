import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;

record Visita(Casa casa, int passo) {}

public class Tabuleiro {
    private final int[] caminho1 = { -1, -2 };
    private final int[] caminho2 = { 1, -2 };
    private final int[] caminho3 = { 2, -1 };
    private final int[] caminho4 = { 2, 1 };
    private final int[] caminho5 = { 1, 2 };
    private final int[] caminho6 = { -1, 2 };
    private final int[] caminho7 = { -2, 1 };
    private final int[] caminho8 = { -2, -1 };
    private final List<int[]> caminhosCavalo = List.of(caminho1, caminho2, caminho3, caminho4, caminho5, caminho6, caminho7, caminho8);

    private Casa[][] casas;
    private int tamanhoX;
    private int tamanhoY;
    private Casa cavalo;
    private Queue<Visita> visitas = new LinkedList<Visita>();

    public Tabuleiro(char[][] matriz) {
        this.casas = processaTabuleiro(matriz);
        encontraCavalo();
    }

    private Casa[][] processaTabuleiro(char[][] matriz) {
        this.casas = new Casa[matriz.length][matriz[0].length];
        this.tamanhoY = this.casas.length;
        this.tamanhoX = this.casas[0].length;

        for (int y = 0; y < matriz.length; y++) {
            for (int x = 0; x < matriz[0].length; x++) {
                this.casas[y][x] = new Casa(matriz[y][x], x, y);
            }
        }

        return this.casas;
    }

    private void encontraCavalo() {
        for (int y = 0; y < casas.length; y++) {
            for (int x = 0; x < casas[0].length; x++) {
                if (casas[y][x].conteudo == Casa.CAVALO) {
                    this.cavalo = casas[y][x];
                    return;
                }
            }
        }

        throw new NoSuchElementException("Cavalo não encontrado.");
    }

    @Override
    public String toString() {
        final String ANSI_RESET = "\u001B[0m";
        final String ANSI_BG_VERMELHO = "\u001B[41m";
        final String ANSI_BG_VERDE = "\u001B[42m";
        final String ANSI_BG_AMARELO = "\u001B[43m";

        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < casas.length; y++) {
            for (int x = 0; x < casas[0].length; x++) {
                if (casas[y][x].marcado) {
                    if (casas[y][x].conteudo == Casa.CAVALO) {
                        sb.append(ANSI_BG_AMARELO + casas[y][x].conteudo + ANSI_RESET);
                    } else if (casas[y][x].conteudo == Casa.SAIDA) {
                        sb.append(ANSI_BG_VERDE + casas[y][x].conteudo + ANSI_RESET);
                    } else {
                        sb.append(ANSI_BG_VERMELHO + casas[y][x].conteudo + ANSI_RESET);
                    }
                } else {
                    sb.append(casas[y][x].conteudo);
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public int encontraSaida() {
        return explorar(this.cavalo);
    }

    private int explorar(Casa inicial) {
        System.out.println("Inicial> " + inicial);
        int passo = 0;
        Casa casa = inicial;
        Visita visita = new Visita(casa, passo);
        visitas.add(visita);
        
        while (!visitas.isEmpty()) {
            visita = visitas.poll();
            casa = visita.casa();
            passo = visita.passo();
            
            // System.out.println("Atual> " + casa);
            // System.out.println("Passos> " + passo);
            // System.out.println("Tabuleiro>\n" + this);
            // System.out.println("|| ".repeat(passo) + "> " + casa);
            
            if (casa.marcado || casa.conteudo == Casa.PAREDE) {
                continue;
            }
            
            casa.marcado = true;

            if (casa.conteudo == Casa.SAIDA) {
                return passo;
            }

            passo++;
            for (int[] caminho : caminhosCavalo) {
                int destinoX = Math.floorMod(casa.posicaoX + caminho[0], this.tamanhoX);
                int destinoY = Math.floorMod(casa.posicaoY + caminho[1], this.tamanhoY);
                visitas.add(new Visita(casas[destinoY][destinoX], passo));
            }
        }

        return -1;
    }
}
