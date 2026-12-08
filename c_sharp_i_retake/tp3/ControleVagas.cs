namespace Estacionamento.Models;

public class ControleVagas
{
  private readonly Dictionary<int, Veiculo> _occupiedSpots = [];

  public void RegistrarEntrada(Veiculo vehicle, int spotNumber)
  {
    if (_occupiedSpots.TryGetValue(spotNumber, out Veiculo? occupant))
    {
      throw new VagaIndisponivelException(spotNumber, occupant.Placa);
    }

    _occupiedSpots.Add(spotNumber, vehicle);
  }
}
