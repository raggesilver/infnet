public class PedidoExpresso extends Pedido implements Rastreavel {
  private final double urgencyFee;
  private String status = "Separação prioritária";

  public PedidoExpresso(String code, double weight, Endereco address, double urgencyFee) {
    super(code, weight, address, Prioridade.URGENTE);
    this.urgencyFee = urgencyFee;
  }

  public double getUrgencyFee() {
    return urgencyFee;
  }

  public void updateStatus(String status) {
    this.status = status;
  }

  @Override
  public double calcularCustoTotal() {
    return getWeight() * RATE_PER_KG + urgencyFee;
  }

  @Override
  public String statusAtual() {
    return "Pedido expresso " + getCode() + ": " + status;
  }
}
