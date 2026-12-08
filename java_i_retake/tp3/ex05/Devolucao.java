public class Devolucao implements Rastreavel {
  private final String orderCode;
  private final String reason;
  private String status = "Devolução solicitada";

  public Devolucao(String orderCode, String reason) {
    this.orderCode = orderCode;
    this.reason = reason;
  }

  public void updateStatus(String status) {
    this.status = status;
  }

  @Override
  public String statusAtual() {
    return "Devolução do pedido " + orderCode + " (" + reason + "): " + status;
  }
}
