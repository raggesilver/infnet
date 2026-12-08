using System.Globalization;
using Estacionamento.Models;

namespace Estacionamento;

internal static class Program
{
  private static void Main()
  {
    CultureInfo.CurrentCulture = CultureInfo.GetCultureInfo("pt-BR");
    DateTime entryTime = new(2026, 12, 7, 8, 0, 0);

    Console.WriteLine("Exercício 1 — Veículo avulso");
    VeiculoAvulso[] hourlyVehicles =
    [
      new("ABC1D23", entryTime, "Carro", 130, 10),
      new("DEF4G56", entryTime, "Moto", 45, 6)
    ];

    foreach (VeiculoAvulso vehicle in hourlyVehicles)
    {
      Console.WriteLine($"{vehicle.Placa}: {vehicle.MinutosPermanencia} min, valor {vehicle.CalcularValorPago():C2}");
    }

    Console.WriteLine("\nExercício 2 — Avulso e mensalista");
    Veiculo[] profiles =
    [
      new VeiculoAvulso("HIJ7K89", entryTime, "Carro", 61, 10),
      new VeiculoMensalista("LMN0P12", entryTime, "Carro", 600, 250)
    ];

    foreach (Veiculo vehicle in profiles)
    {
      Console.WriteLine($"{vehicle.Placa}: {vehicle.MinutosPermanencia} min, valor {vehicle.CalcularValorPago():C2}");
    }
  }
}
