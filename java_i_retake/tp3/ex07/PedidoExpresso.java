public class PedidoExpresso extends Pedido implements Rastreavel {
  private final double urgencyFee;
  private final HistoricoRastreamento history = new HistoricoRastreamento("Separação prioritária");

  public PedidoExpresso(String code, double weight, Endereco address, double urgencyFee)
      throws DestinoInvalidoException {
    super(code, weight, address, Prioridade.URGENTE);
    this.urgencyFee = urgencyFee;
  }

  public double getUrgencyFee() {
    return urgencyFee;
  }

  public void updateStatus(String status) {
    history.register(status);
  }

  public HistoricoRastreamento getHistory() {
    return history;
  }

  @Override
  public double calcularCustoTotal() {
    return getWeight() * RATE_PER_KG + urgencyFee;
  }

  @Override
  public String statusAtual() {
    return "Pedido expresso " + getCode() + ": " + history.currentStatus();
  }
}
