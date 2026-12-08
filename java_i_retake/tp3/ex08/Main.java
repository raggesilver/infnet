import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    try {
      var first = new PedidoPadrao("ABC1234", 12.5, new Endereco("Av. Paulista, 1000", "São Paulo"));
      var second = new PedidoExpresso("DEF5678", 3.2, new Endereco("Rua das Flores, 45", "Curitiba"), 15);

      var summary = Path.of("resumo_diario.txt");
      OrderReport.write(List.of(first, second), summary);
      System.out.println("Resumo gravado em " + summary.toAbsolutePath());

      writeWithFailure(List.of(first, second, failingOrder()), Path.of("resumo_diario_falha.txt"));
    } catch (DestinoInvalidoException e) {
      System.out.println("Erro de destino: " + e.getMessage());
    } catch (IOException e) {
      System.out.println("Erro de arquivo: " + e.getMessage());
    }
  }

  private static void writeWithFailure(List<Pedido> orders, Path file) throws IOException {
    try {
      OrderReport.write(orders, file);
    } catch (UncheckedIOException e) {
      System.out.println("Falha durante a escrita: " + e.getCause().getMessage());
      System.out.println("O try-with-resources fechou o arquivo antes deste catch. Linhas salvas pelo fechamento: "
        + Files.readAllLines(file).size());
    }
  }

  /** Pedido de teste que falha ao ser convertido em texto, quando o arquivo já está aberto. */
  private static Pedido failingOrder() throws DestinoInvalidoException {
    return new PedidoPadrao("ERR0000", 1, new Endereco("Rua da Aurora, 300", "Recife")) {
      @Override
      public String toString() {
        throw new UncheckedIOException(new IOException("erro simulado no meio da gravação"));
      }
    };
  }
}
