import java.nio.file.Files;
import java.nio.file.Path;

public class Exercicio01 {
    public static void main(String[] args) throws Exception {
        Path arquivo = Path.of("mensagem.txt");
        Files.writeString(arquivo, "Estudando Java");
        System.out.println(Files.readString(arquivo));
    }
}
