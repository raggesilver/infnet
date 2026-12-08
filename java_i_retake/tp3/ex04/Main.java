import java.util.Locale;

public class Main {
  private static final Locale PT_BR = Locale.of("pt", "BR");

  public static void main(String[] args) {
    Pedido[] orders = {
      new PedidoPadrao("ABC1234", 12.5, new Endereco("Av. Paulista, 1000", "São Paulo")),
      new PedidoExpresso("DEF5678", 3.2, new Endereco("Rua das Flores, 45", "Curitiba"), 15),
      new PedidoPadrao("GHI9012", 40, new Endereco("Rua da Aurora, 300", "Recife")),
      new PedidoExpresso("JKL3456", 8, new Endereco("Av. Atlântica, 20", "Rio de Janeiro"), 30),
    };

    var total = 0.0;
    for (var order : orders) {
      var cost = order.calcularCustoTotal();
      System.out.printf(PT_BR, "%s %s: R$ %.2f%n", order.getClass().getSimpleName(), order.getCode(), cost);
      total += cost;
    }

    System.out.printf(PT_BR, "Custo total dos pedidos: R$ %.2f%n", total);
    System.out.println("Cada chamada usou a fórmula certa porque o Java escolhe o método em tempo de execução,"
      + " pela classe real do objeto, e não pelo tipo Pedido da referência.");
  }
}
