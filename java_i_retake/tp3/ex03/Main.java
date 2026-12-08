import java.util.Locale;

public class Main {
  private static final Locale PT_BR = Locale.of("pt", "BR");

  public static void main(String[] args) {
    var address = new Endereco("Av. Paulista, 1000", "São Paulo");

    // A linha abaixo não compila: "error: Pedido is abstract; cannot be instantiated".
    // Uma classe abstrata só pode ser instanciada por meio de uma subclasse concreta.
    // var order = new Pedido("XYZ0000", 10, address, Prioridade.PADRAO);

    var standard = new PedidoPadrao("ABC1234", 12.5, address);
    var express = new PedidoExpresso("DEF5678", 12.5, address, 25);

    System.out.println(standard);
    System.out.printf(PT_BR, "Custo total: R$ %.2f%n", standard.calcularCustoTotal());
    System.out.println(express);
    System.out.printf(PT_BR, "Custo total: R$ %.2f%n", express.calcularCustoTotal());
  }
}
