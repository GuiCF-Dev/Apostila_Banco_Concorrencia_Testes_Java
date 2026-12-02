import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;

public class Exercicio11 {
    public static void main(String[] args) throws Exception {
        Path arquivo = Path.of("linhas.txt");
        if (Files.notExists(arquivo)) {
            Files.writeString(arquivo, "Ana\n\nLeo\n  \nBia");
        }
        int quantidade = 0;
        try (BufferedReader leitor = Files.newBufferedReader(arquivo)) {
            String linha = leitor.readLine();
            while (linha != null) {
                if (!linha.isBlank()) {
                    quantidade++;
                }
                linha = leitor.readLine();
            }
        }
        System.out.println("Linhas preenchidas: " + quantidade);
    }
}
