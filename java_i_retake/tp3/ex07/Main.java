public class Main {
  public static void main(String[] args) {
    createOrder("ABC1234", 12.5, "São Paulo");
    createOrder("DEF5678", 0, "Curitiba");
    createOrder("GHI9012", 8, "Manaus");
  }

  private static void createOrder(String code, double weight, String city) {
    try {
      var order = new PedidoPadrao(code, weight, new Endereco("Rua Central, 100", city));
      System.out.println("Pedido criado: " + order);
    } catch (IllegalArgumentException e) {
      System.out.println("Erro de peso no pedido " + code + ": " + e.getMessage());
    } catch (DestinoInvalidoException e) {
      System.out.println("Erro de destino no pedido " + code + ": " + e.getMessage());
    } finally {
      System.out.println("Tentativa de criação do pedido " + code + " concluída.");
    }
  }
}
