namespace Estacionamento.Models;

public abstract class Veiculo : IMonitoravel
{
  public event Action<Veiculo>? SaidaRegistrada;

  protected Veiculo(string placa, DateTime horarioEntrada, string tipo, int minutosPermanencia)
  {
    Placa = placa;
    HorarioEntrada = horarioEntrada;
    Tipo = tipo;
    MinutosPermanencia = minutosPermanencia;
  }

  public string Placa { get; }
  public DateTime HorarioEntrada { get; }
  public string Tipo { get; }
  public int MinutosPermanencia { get; }
  public double ValorPago { get; private set; }

  public abstract double CalcularValorPago();

  public virtual string ObterStatus() =>
    $"{Tipo} {Placa}: entrada em {HorarioEntrada:dd/MM/yyyy HH:mm}, permanência de {MinutosPermanencia} min.";

  public void RegistrarSaida()
  {
    ValorPago = CalcularValorPago();
    SaidaRegistrada?.Invoke(this);
  }
}
