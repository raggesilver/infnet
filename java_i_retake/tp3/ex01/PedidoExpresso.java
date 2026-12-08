public class PedidoExpresso extends Pedido {
  private static final double RATE_PER_KG = 8.0;

  private final double urgencyFee;

  public PedidoExpresso(String code, double weight, Endereco address, double urgencyFee) {
    super(code, weight, address, Prioridade.URGENTE);
    this.urgencyFee = urgencyFee;
  }

  public double getUrgencyFee() {
    return urgencyFee;
  }

  public double calcularCustoTotal() {
    return getWeight() * RATE_PER_KG + urgencyFee;
  }
}
