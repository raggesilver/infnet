import java.util.List;

public class ExerciseDemos {
  private static final String[] RECORDS = {
    "Catan;Estratégia;8,00;cat-1995",
    "God of War;Ação;10,00; GOW 2018 ",
    "Dixit;Família;7,00;DIX20A8",
    "War;Estratégia;5,00;WA1972",
    "Azul;Estratégia;8,00",
    "",
  };

  public static void showMenu() {
    while (true) {
      System.out.println();
      System.out.println("=== Demonstrações dos exercícios ===");
      System.out.println("3 - Multa por atraso");
      System.out.println("4 - Leitura e validação de registros");
      System.out.println("5 - Validação de códigos em lote");
      System.out.println("6 - Entidade central e alteração da diária");
      System.out.println("7 - Subtipos e prazos");
      System.out.println("8 - Polimorfismo com interface");
      System.out.println("9 - Exceção personalizada e histórico");
      System.out.println("10 - Estantes e busca binária");
      System.out.println("11 - Coleções e contagem por gênero");
      System.out.println("12 - Filtros e destaque");
      System.out.println("0 - Voltar");

      var option = ConsoleInput.readInt("Opção: ");
      System.out.println();
      switch (option) {
        case 0 -> {
          return;
        }
        case 3 -> showLateFees();
        case 4 -> showRecords();
        case 5 -> showCodeValidation();
        case 6 -> showDailyRateChanges();
        case 7 -> showSubtypes();
        case 8 -> showPolymorphism();
        case 9 -> showRentalErrors();
        case 10 -> showShelves();
        case 11 -> showCollections();
        case 12 -> showFilters();
        default -> System.out.println("Opção inválida.");
      }
    }
  }

  private static void showLateFees() {
    var validCount = 0;
    var invalidCount = 0;
    var totalFees = 0.0;

    while (true) {
      var daysLate = ConsoleInput.readInt("Dias de atraso (-1 para encerrar): ");
      if (daysLate == -1) break;
      if (daysLate < 0) {
        System.out.println("Quantidade de dias inválida.");
        invalidCount++;
        continue;
      }

      var dailyRate = ConsoleInput.readDouble("Diária: ", Game.MIN_DAILY_RATE, Game.MAX_DAILY_RATE);
      var fee = LateFeeCalculator.calculateFee(daysLate, dailyRate);
      System.out.printf("Multa: R$ %.2f | Situação: %s%n",
        fee, LateFeeCalculator.classify(daysLate, fee).getLabel());
      validCount++;
      totalFees += fee;
    }

    System.out.printf("Registros válidos: %d | inválidos: %d | total em multas: R$ %.2f%n",
      validCount, invalidCount, totalFees);
  }

  private static void showRecords() {
    for (var line : RECORDS) {
      try {
        var fields = GameRecordParser.splitFields(line);
        var code = GameRecordParser.normalizeCode(fields[3]);
        System.out.printf("%-11s | %-10s | R$ %5s | %-8s | código %s%n",
          fields[0], fields[1], fields[2], code,
          GameRecordParser.isValidCode(code) ? "válido" : "inválido");
      } catch (IllegalArgumentException e) {
        System.out.printf("Registro rejeitado (\"%s\"): %s%n", line, e.getMessage());
      }
    }
  }

  private static void showCodeValidation() {
    String[] codes = {"cat-1995", " GOW 2018 ", "DIX20A8", "WA1972"};
    for (var i = 0; i < codes.length; i++) {
      codes[i] = GameRecordParser.normalizeCode(codes[i]);
    }

    var results = GameRecordParser.isValidCode(codes);
    for (var i = 0; i < codes.length; i++) {
      System.out.printf("%-8s | %s%n", codes[i], results[i] ? "válido" : "inválido");
    }

    System.out.println();
    System.out.println("Lote do Exercício 4 com os mesmos métodos:");
    showRecords();
  }

  private static void showDailyRateChanges() {
    var zelda = new ConsoleGame("Zelda: Breath of the Wild", "Nintendo", "ZEL2017", Genre.ACTION, 12, "Switch", true);
    var catan = new BoardGame("Catan", "Devir", "CAT1995", Genre.STRATEGY, 8, 4, 0);
    var dixit = new BoardGame("Dixit", "Galápagos", "DIX2008", Genre.FAMILY, 7, 6, 0);
    StoreReports.printGames(List.of(zelda, catan, dixit));

    changeDailyRate(zelda, 15);
    changeDailyRate(catan, -5);
  }

  private static void changeDailyRate(Game game, double dailyRate) {
    var changed = game.setDailyRate(dailyRate);
    System.out.printf("%s: alteração para R$ %.2f %s. Diária atual: R$ %.2f%n",
      game.getTitle(), dailyRate, changed ? "realizada" : "recusada", game.getDailyRate());
  }

  private static void showSubtypes() {
    List<Game> games = List.of(
      new ConsoleGame("God of War", "Sony", "GOW2018", Genre.ACTION, 10, "PS4", true),
      new BoardGame("Catan", "Devir", "CAT1995", Genre.STRATEGY, 8, 4, 0));

    for (var game : games) {
      System.out.println(game.getSummary());
      System.out.println("Prazo de aluguel: " + game.getRentalDays() + " dias");
    }
  }

  private static void showPolymorphism() {
    Rentable extraController = () -> true;
    List<Rentable> items = List.of(
      new ConsoleGame("God of War", "Sony", "GOW2018", Genre.ACTION, 10, "PS4", true),
      new ConsoleGame("The Witcher 3", "CD Projekt", "WIT2015", Genre.RPG, 9, "PS4", false),
      new BoardGame("Catan", "Devir", "CAT1995", Genre.STRATEGY, 8, 4, 0),
      new BoardGame("War", "Grow", "WAR1972", Genre.STRATEGY, 5, 6, 3),
      extraController);
    String[] names = {"God of War", "The Witcher 3 (disco danificado)", "Catan", "War (faltam peças)",
      "Controle extra (lambda)"};

    for (var i = 0; i < items.size(); i++) {
      System.out.printf("%-33s: %s%n", names[i], items.get(i).canBeRented() ? "pode ser alugado" : "não pode ser alugado");
    }
  }

  private static void showRentalErrors() {
    var history = new OperationHistory();
    var desk = new RentalDesk(SampleData.createStore(), history);
    desk.rent("GOW2018", "Carla");
    desk.rent("GOW2018", "Diego");
    desk.rent("WIT2015", "Diego");
    desk.rent("XXX0000", "Diego");
    System.out.println("Histórico gravado em " + history.getFile());
  }

  private static void showShelves() {
    var shelves = new GameShelves(SampleData.createStore().getCodes());
    shelves.print();
    StoreReports.printLocation(shelves, "CAT1995");
    StoreReports.printLocation(shelves, "WIT2015");
    StoreReports.printLocation(shelves, "XXX0000");
  }

  private static void showCollections() {
    var store = SampleData.createStore();
    StoreReports.printSummary(store);
    System.out.println();
    System.out.println("Jogos com diária de até R$ 8,00:");
    StoreReports.printGames(store.filter(game -> game.getDailyRate() <= 8));
  }

  private static void showFilters() {
    var store = SampleData.createStore();
    GameFilter isRpg = game -> game.getGenre() == Genre.RPG;
    GameFilter isAvailable = game -> game.canBeRented();

    System.out.println("Jogos de RPG:");
    StoreReports.printGames(store.filter(isRpg));
    System.out.println();
    System.out.println("Jogos disponíveis:");
    StoreReports.printGames(store.filter(isAvailable));
    System.out.println();
    StoreReports.printHighlight(store.createHighlight());
  }
}
