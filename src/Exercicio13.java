import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class Exercicio13 {
    public static void main(String[] args) throws Exception {
        Path entrada = Path.of("entrada");
        Path processados = Path.of("processados");
        Files.createDirectories(entrada);
        Files.createDirectories(processados);
        int movidos = 0;
        try (DirectoryStream<Path> arquivos = Files.newDirectoryStream(entrada, "*.txt")) {
            for (Path arquivo : arquivos) {
                Path destino = processados.resolve(arquivo.getFileName());
                if (Files.isRegularFile(arquivo) && Files.notExists(destino)) {
                    Files.move(arquivo, destino);
                    System.out.println(destino);
                    movidos++;
                }
            }
        }
        System.out.println("Arquivos movidos: " + movidos);
    }
}
