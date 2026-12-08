public class PedidoPadrao extends Pedido implements Rastreavel {
  private String status = "Aguardando coleta";

  public PedidoPadrao(String code, double weight, Endereco address) {
    super(code, weight, address, Prioridade.PADRAO);
  }

  public void updateStatus(String status) {
    this.status = status;
  }

  @Override
  public double calcularCustoTotal() {
    return getWeight() * RATE_PER_KG;
  }

  @Override
  public String statusAtual() {
    return "Pedido padrão " + getCode() + ": " + status;
  }
}
