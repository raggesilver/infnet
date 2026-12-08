public class Main {
  public static void main(String[] args) {
    var standard = new PedidoPadrao("ABC1234", 12.5, new Endereco("Av. Paulista, 1000", "São Paulo"));
    var express = new PedidoExpresso("DEF5678", 3.2, new Endereco("Rua das Flores, 45", "Curitiba"), 15);
    var productReturn = new Devolucao("GHI9012", "produto avariado");

    standard.updateStatus("Em trânsito");
    express.updateStatus("Saiu para entrega");
    productReturn.updateStatus("Coleta agendada");

    Rastreavel[] items = {standard, express, productReturn};
    for (var item : items) {
      System.out.println(item.statusAtual());
    }

    System.out.println("Histórico do pedido padrão: " + standard.getHistory().getEvents());
    System.out.println("Histórico do pedido expresso: " + express.getHistory().getEvents());
    System.out.println("Histórico da devolução: " + productReturn.getHistory().getEvents());
  }
}
