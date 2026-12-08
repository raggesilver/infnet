namespace Estacionamento.Models;

public class Reserva : IMonitoravel
{
  private readonly string _placa;
  private readonly int _spotNumber;
  private readonly DateTime _expectedArrival;

  public Reserva(string placa, int spotNumber, DateTime expectedArrival)
  {
    _placa = placa;
    _spotNumber = spotNumber;
    _expectedArrival = expectedArrival;
  }

  public string ObterStatus() =>
    $"Reserva da vaga {_spotNumber} para {_placa}: chegada prevista em {_expectedArrival:dd/MM/yyyy HH:mm}.";
}
