import java.nio.file.Files;
import java.nio.file.Path;

public class Exercicio02 {
    public static void main(String[] args) throws Exception {
        Path arquivo = Path.of("dados.txt");
        if (Files.notExists(arquivo)) {
            Files.writeString(arquivo, "Cadastro de alunos");
        }
        System.out.println(arquivo.toAbsolutePath());
        System.out.println("Tamanho: " + Files.size(arquivo) + " bytes");
        System.out.println("Última modificação: " + Files.getLastModifiedTime(arquivo));
    }
}
