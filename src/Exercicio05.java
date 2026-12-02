import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Exercicio05 {
    public static void main(String[] args) throws Exception {
        try (Stream<Path> arquivos = Files.list(Path.of("."))) {
            arquivos.filter(Files::isRegularFile)
                    .forEach(System.out::println);
        }
    }
}
