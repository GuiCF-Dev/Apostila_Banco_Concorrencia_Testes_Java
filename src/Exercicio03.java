import java.nio.file.Files;
import java.nio.file.Path;

public class Exercicio03 {
    public static void main(String[] args) throws Exception {
        Path pasta = Path.of("dados", "alunos");
        Files.createDirectories(pasta);
        System.out.println(pasta.toAbsolutePath());
    }
}
