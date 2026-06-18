import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class App {
    public static void main(String[] args) {
        args = new String[] { "exemplo.txt" }; // --- IGNORE ---
        // args = new String[] { "caso020.txt" }; // --- IGNORE ---
        // args = new String[] { "caso040.txt" }; // --- IGNORE ---
        // args = new String[] { "caso060.txt" }; // --- IGNORE ---
        // args = new String[] { "caso080.txt" }; // --- IGNORE ---
        // args = new String[] { "caso100.txt" }; // --- IGNORE ---
        // args = new String[] { "caso120.txt" }; // --- IGNORE ---
        // args = new String[] { "caso140.txt" }; // --- IGNORE ---
        // args = new String[] { "caso200.txt" }; // --- IGNORE ---

        if (args.length != 1) {
            System.out.println("Uso: java App <caminho_tabuleiro>");
            return;
        }

        System.out.println("Carregando tabuleiro... " + args[0]);
        char[][] matrizTabuleiro = carregarMatrizTabuleiro(args[0]);
        Tabuleiro tabuleiro = new Tabuleiro(matrizTabuleiro);

        System.out.println("Tabuleiro carregado com sucesso.");
        System.out.println(tabuleiro);

        int totalPassos = tabuleiro.encontraSaida();
        System.out.println("Tabuleiro final:\n" + tabuleiro);

        if (totalPassos < 0) {
            System.out.println("Saída não encontrada.");
        } else {
            System.out.println("Total de passos: " + totalPassos);
        }
    }

    private static char[][] carregarMatrizTabuleiro(String caminhoArquivo) {
        char[][] matriz = new char[0][0];

        try {
            List<String> linhas = Files.readAllLines(Path.of(caminhoArquivo));
            matriz = new char[linhas.size()][];

            for (int y = 0; y < linhas.size(); y++) {
                matriz[y] = linhas.get(y).toCharArray();
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao ler tabuleiro: " + caminhoArquivo, e);
        }

        return matriz;
    }
}
