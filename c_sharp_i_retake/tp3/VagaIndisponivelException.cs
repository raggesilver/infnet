namespace Estacionamento.Models;

public class VagaIndisponivelException : Exception
{
  public VagaIndisponivelException(int spotNumber, string occupantPlate)
    : base($"A vaga {spotNumber} já está ocupada pelo veículo {occupantPlate}.")
  {
  }
}
