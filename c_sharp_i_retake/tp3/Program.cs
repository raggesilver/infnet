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

    Console.WriteLine("\nExercício 3 — Receita do dia");
    List<Veiculo> departed =
    [
      new VeiculoAvulso("QRS3T45", entryTime, "Carro", 200, 10),
      new VeiculoMensalista("UVW6X78", entryTime, "Carro", 480, 250),
      new VeiculoAvulso("YZA9B01", entryTime, "Moto", 30, 6),
      new VeiculoMensalista("CDE2F34", entryTime, "Moto", 90, 150),
      new VeiculoAvulso("GHI5J67", entryTime, "Utilitário", 310, 15)
    ];

    double revenue = 0;
    foreach (Veiculo vehicle in departed)
    {
      double amount = vehicle.CalcularValorPago();
      revenue += amount;
      Console.WriteLine($"{vehicle.Placa}: {amount:C2}");
    }

    Console.WriteLine($"Receita total: {revenue:C2}");

    Console.WriteLine("\nExercício 4 — Entidades monitoráveis");
    PrintStatus(departed[0]);
    PrintStatus(new Reserva("KLM8N90", 12, entryTime.AddDays(1)));
    PrintStatus("um texto qualquer");

    Console.WriteLine("\nExercício 5 — Ordenação e busca");
    departed.Sort((first, second) => second.CalcularValorPago().CompareTo(first.CalcularValorPago()));
    Console.WriteLine("Por valor pago (maior para menor):");
    departed.ForEach(vehicle => Console.WriteLine($"{vehicle.Placa}: {vehicle.CalcularValorPago():C2}"));

    departed.Sort((first, second) => second.MinutosPermanencia.CompareTo(first.MinutosPermanencia));
    Console.WriteLine("Por permanência (maior para menor):");
    departed.ForEach(vehicle => Console.WriteLine($"{vehicle.Placa}: {vehicle.MinutosPermanencia} min"));

    double searchThreshold = 100;
    Veiculo? found = departed.Find(vehicle => vehicle.CalcularValorPago() > searchThreshold);
    Console.WriteLine(found is null
      ? $"Nenhum veículo com valor acima de {searchThreshold:C2}."
      : $"Primeiro veículo com valor acima de {searchThreshold:C2}: {found.Placa}");

    Console.WriteLine("\nExercício 6 — Aviso de saída");
    var gate = new Portaria(Console.WriteLine);
    gate.Observe(hourlyVehicles);

    foreach (VeiculoAvulso vehicle in hourlyVehicles)
    {
      vehicle.RegistrarSaida();
    }

    Console.WriteLine("\nExercício 7 — Filtro e log");
    Action<string> log = message => Console.WriteLine($"[LOG] {message}");
    double filterThreshold = 20;
    Func<Veiculo, bool> isExpensiveHourly =
      vehicle => vehicle is VeiculoAvulso && vehicle.CalcularValorPago() > filterThreshold;

    log($"Filtrando avulsos com valor acima de {filterThreshold:C2}.");
    List<Veiculo> selected = Filter(departed, isExpensiveHourly);
    log($"Veículos encontrados: {string.Join(", ", selected.Select(vehicle => vehicle.Placa))}.");

    var loggedGate = new Portaria(log);
    foreach (Veiculo vehicle in selected)
    {
      loggedGate.Observe(vehicle);
      vehicle.RegistrarSaida();
    }

    Console.WriteLine("\nExercício 8 — Vaga indisponível");
    var spots = new ControleVagas();

    try
    {
      spots.RegistrarEntrada(hourlyVehicles[0], 7);
      Console.WriteLine($"Entrada de {hourlyVehicles[0].Placa} registrada na vaga 7.");
      spots.RegistrarEntrada(hourlyVehicles[1], 7);
    }
    catch (VagaIndisponivelException exception)
    {
      log($"Entrada recusada. {exception.Message} Escolha outra vaga.");
    }
    finally
    {
      Console.WriteLine("Tentativa de registro concluída.");
    }

    Console.WriteLine("\nExercício 9 — Importação de minutos");
    string[] inputs = ["135", "duas horas", ""];

    foreach (string input in inputs)
    {
      Console.WriteLine(TentarConverterMinutos(input, out int minutes)
        ? $"\"{input}\": {minutes} minutos."
        : $"\"{input}\": valor inválido.");
    }

    Console.WriteLine("\nExercício 10 — Ocupação por andar");
    bool[,] occupancy =
    {
      { true, false, true, true, false, false },
      { false, false, true, false, false, false },
      { true, true, true, true, false, true }
    };

    PrintOccupancy(occupancy);

    Console.WriteLine("\nExercício 11 — Posição da vaga");
    var original = new PosicaoVaga(1, 7);
    PosicaoVaga moved = original with { SpotNumber = 8 };
    Console.WriteLine($"Original: andar {original.Floor}, vaga {original.SpotNumber}");
    Console.WriteLine($"Cópia alterada: andar {moved.Floor}, vaga {moved.SpotNumber}");
  }

  private static void PrintStatus(object entity)
  {
    if (entity is IMonitoravel)
    {
      IMonitoravel? monitored = entity as IMonitoravel;
      Console.WriteLine(monitored!.ObterStatus());
    }
    else
    {
      Console.WriteLine($"O tipo {entity.GetType().Name} não é monitorável.");
    }
  }

  private static List<Veiculo> Filter(List<Veiculo> vehicles, Func<Veiculo, bool> criterion) =>
    vehicles.Where(criterion).ToList();

  private static bool TentarConverterMinutos(string input, out int minutes) =>
    int.TryParse(input, out minutes);

  private static void PrintOccupancy(bool[,] occupancy)
  {
    int total = 0;

    for (int floor = 0; floor < occupancy.GetLength(0); floor++)
    {
      int floorTotal = 0;

      for (int spot = 0; spot < occupancy.GetLength(1); spot++)
      {
        if (occupancy[floor, spot])
        {
          floorTotal++;
        }
      }

      total += floorTotal;
      Console.WriteLine($"Vagas ocupadas no andar {floor + 1}: {floorTotal}");
    }

    Console.WriteLine($"Total de vagas ocupadas: {total}");
  }
}
