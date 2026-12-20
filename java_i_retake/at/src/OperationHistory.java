import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OperationHistory {
  private static final Path FILE = Path.of("historico_operacoes.txt");
  private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

  public void save(String operation) {
    try (var writer = Files.newBufferedWriter(FILE, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
      writer.write(LocalDateTime.now().format(TIMESTAMP) + " - " + operation);
      writer.newLine();
    } catch (IOException e) {
      System.out.println("Não foi possível gravar o histórico: " + e.getMessage());
    }
  }

  public Path getFile() {
    return FILE;
  }
}
