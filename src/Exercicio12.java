import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Exercicio12 {
    public static void main(String[] args) throws Exception {
        try (Stream<Path> caminhos = Files.walk(Path.of("."))) {
            long quantidade = caminhos.filter(Files::isRegularFile)
                    .filter(arquivo -> arquivo.toString().endsWith(".java"))
                    .count();
            System.out.println("Arquivos Java: " + quantidade);
        }
    }
}
