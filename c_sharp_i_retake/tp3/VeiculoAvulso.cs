namespace Estacionamento.Models;

public class VeiculoAvulso : Veiculo
{
  private readonly double _hourlyRate;

  public VeiculoAvulso(
    string placa,
    DateTime horarioEntrada,
    string tipo,
    int minutosPermanencia,
    double hourlyRate)
    : base(placa, horarioEntrada, tipo, minutosPermanencia)
  {
    _hourlyRate = hourlyRate;
  }

  public override double CalcularValorPago()
  {
    int startedHours = MinutosPermanencia / 60 + (MinutosPermanencia % 60 > 0 ? 1 : 0);
    return startedHours * _hourlyRate;
  }

  public override string ObterStatus() => $"[Avulso] {base.ObterStatus()}";
}
