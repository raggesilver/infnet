namespace Estacionamento.Models;

public class VeiculoMensalista : Veiculo
{
  private readonly double _monthlyFee;

  public VeiculoMensalista(
    string placa,
    DateTime horarioEntrada,
    string tipo,
    int minutosPermanencia,
    double monthlyFee)
    : base(placa, horarioEntrada, tipo, minutosPermanencia)
  {
    _monthlyFee = monthlyFee;
  }

  public override double CalcularValorPago() => _monthlyFee;

  public override string ObterStatus() => $"[Mensalista] {base.ObterStatus()}";
}
