public class Devolucao implements Rastreavel {
  private final String orderCode;
  private final String reason;
  private final HistoricoRastreamento history = new HistoricoRastreamento("Devolução solicitada");

  public Devolucao(String orderCode, String reason) {
    this.orderCode = orderCode;
    this.reason = reason;
  }

  public void updateStatus(String status) {
    history.register(status);
  }

  public HistoricoRastreamento getHistory() {
    return history;
  }

  @Override
  public String statusAtual() {
    return "Devolução do pedido " + orderCode + " (" + reason + "): " + history.currentStatus();
  }
}
