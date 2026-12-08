import java.util.Locale;

public class Main {
  private static final Locale PT_BR = Locale.of("pt", "BR");

  public static void main(String[] args) {
    PedidoExpresso[] orders = {
      new PedidoExpresso("ABC1234", 12.5, new Endereco("Av. Paulista, 1000", "São Paulo"), 25),
      new PedidoExpresso("DEF5678", 3.2, new Endereco("Rua das Flores, 45", "Curitiba"), 15),
    };

    for (var order : orders) {
      System.out.println(order);
      System.out.printf(PT_BR, "Custo total: R$ %.2f%n", order.calcularCustoTotal());
    }
  }
}
