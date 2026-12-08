namespace Estacionamento.Models;

public class Portaria
{
  private readonly Action<string> _log;

  public Portaria(Action<string> log)
  {
    _log = log;
  }

  public void Observe(params Veiculo[] vehicles)
  {
    foreach (Veiculo vehicle in vehicles)
    {
      vehicle.SaidaRegistrada += LogExit;
    }
  }

  private void LogExit(Veiculo vehicle) =>
    _log($"Portaria: saída do veículo {vehicle.Placa}, valor pago {vehicle.ValorPago:C2}.");
}
