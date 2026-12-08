public class PedidoPadrao extends Pedido {
  public PedidoPadrao(String code, double weight, Endereco address) {
    super(code, weight, address, Prioridade.PADRAO);
  }

  @Override
  public double calcularCustoTotal() {
    return getWeight() * RATE_PER_KG;
  }
}
