import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Exercicio04 {
    public static void main(String[] args) throws Exception {
        Path arquivo = Path.of("cadastro.txt");
        Path pasta = Path.of("backup");
        if (Files.notExists(arquivo)) {
            Files.writeString(arquivo, "Ana");
        }
        Files.createDirectories(pasta);
        Path copia = pasta.resolve(arquivo.getFileName());
        Files.copy(arquivo, copia, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Cópia: " + copia);
    }
}
