import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class OrderReport {
  public static void write(List<Pedido> orders, Path file) throws IOException {
    try (var writer = Files.newBufferedWriter(file)) {
      for (var order : orders) {
        writer.write(order.toString());
        writer.newLine();
      }
    }
  }
}
