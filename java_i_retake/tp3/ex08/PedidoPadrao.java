public class PedidoPadrao extends Pedido implements Rastreavel {
  private final HistoricoRastreamento history = new HistoricoRastreamento("Aguardando coleta");

  public PedidoPadrao(String code, double weight, Endereco address) throws DestinoInvalidoException {
    super(code, weight, address, Prioridade.PADRAO);
  }

  public void updateStatus(String status) {
    history.register(status);
  }

  public HistoricoRastreamento getHistory() {
    return history;
  }

  @Override
  public double calcularCustoTotal() {
    return getWeight() * RATE_PER_KG;
  }

  @Override
  public String statusAtual() {
    return "Pedido padrão " + getCode() + ": " + history.currentStatus();
  }
}
