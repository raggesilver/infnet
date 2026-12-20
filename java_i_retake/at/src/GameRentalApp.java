import java.util.Locale;

public class GameRentalApp {
  private static final RentalStore STORE = SampleData.createStore();
  private static final RentalDesk DESK = new RentalDesk(STORE, new OperationHistory());

  public static void main(String[] args) {
    Locale.setDefault(Locale.of("pt", "BR"));

    System.out.println("Bem-vindo à Locadora de Jogos!");
    System.out.println("Versão do Java: " + System.getProperty("java.version"));
    System.out.println("Sistema operacional: " + System.getProperty("os.name"));

    while (true) {
      printMenu();
      var option = ConsoleInput.readInt("Opção: ");
      System.out.println();
      switch (option) {
        case 0 -> {
          System.out.println("Até logo!");
          return;
        }
        case 1 -> registerGame();
        case 2 -> StoreReports.printGames(STORE.getGames());
        case 3 -> DESK.rent(ConsoleInput.readCode(), ConsoleInput.readText("Cliente: "));
        case 4 -> DESK.returnGame(ConsoleInput.readCode(),
          ConsoleInput.readInt("Por quantos dias o cliente ficou com o jogo? ", 0, 365));
        case 5 -> showRefusedRental();
        case 6 -> findOnShelves();
        case 7 -> StoreReports.printSummary(STORE);
        case 8 -> filterGames();
        case 9 -> StoreReports.printHighlight(STORE.createHighlight());
        case 10 -> ExerciseDemos.showMenu();
        default -> System.out.println("Opção inválida.");
      }
    }
  }

  private static void printMenu() {
    System.out.println();
    System.out.println("=== Locadora de Jogos ===");
    System.out.println("1 - Cadastrar jogo");
    System.out.println("2 - Listar jogos");
    System.out.println("3 - Alugar jogo");
    System.out.println("4 - Devolver jogo");
    System.out.println("5 - Demonstrar aluguel recusado");
    System.out.println("6 - Localizar jogo na estante");
    System.out.println("7 - Resumo do sistema");
    System.out.println("8 - Filtrar jogos");
    System.out.println("9 - Destaque da loja");
    System.out.println("10 - Demonstrações dos exercícios");
    System.out.println("0 - Sair");
  }

  private static void registerGame() {
    System.out.println("1 - Jogo de console");
    System.out.println("2 - Jogo de tabuleiro");
    var type = ConsoleInput.readInt("Tipo: ", 1, 2);

    var code = ConsoleInput.readCode();
    if (STORE.hasGame(code)) {
      System.out.println("Já existe um jogo com o código " + code + ".");
      return;
    }

    var title = ConsoleInput.readText("Título: ");
    var publisher = ConsoleInput.readText("Editora: ");
    var genre = ConsoleInput.readGenre();
    var dailyRate = ConsoleInput.readDouble("Diária: ", Game.MIN_DAILY_RATE, Game.MAX_DAILY_RATE);

    if (type == 1) {
      var platform = ConsoleInput.readText("Plataforma: ");
      var discInGoodCondition = ConsoleInput.readYesOrNo("O disco está em bom estado?");
      STORE.register(new ConsoleGame(title, publisher, code, genre, dailyRate, platform, discInGoodCondition));
    } else {
      var maxPlayers = ConsoleInput.readInt("Máximo de jogadores: ", 1, 100);
      var missingPieces = ConsoleInput.readInt("Peças faltando: ", 0, 1000);
      STORE.register(new BoardGame(title, publisher, code, genre, dailyRate, maxPlayers, missingPieces));
    }
    System.out.println("Jogo cadastrado.");
  }

  private static void showRefusedRental() {
    System.out.println("Tentando alugar The Witcher 3, que está com o disco danificado...");
    DESK.rent("WIT2015", "Cliente de teste");
  }

  private static void findOnShelves() {
    var shelves = new GameShelves(STORE.getCodes());
    shelves.print();
    StoreReports.printLocation(shelves, ConsoleInput.readCode());
  }

  private static void filterGames() {
    System.out.println("1 - Por gênero");
    System.out.println("2 - Por diária máxima");
    System.out.println("3 - Disponíveis");
    switch (ConsoleInput.readInt("Filtro: ", 1, 3)) {
      case 1 -> {
        var genre = ConsoleInput.readGenre();
        StoreReports.printGames(STORE.filter(game -> game.getGenre() == genre));
      }
      case 2 -> {
        var maxRate = ConsoleInput.readDouble("Diária máxima: ", Game.MIN_DAILY_RATE, Game.MAX_DAILY_RATE);
        StoreReports.printGames(STORE.filter(game -> game.getDailyRate() <= maxRate));
      }
      default -> StoreReports.printGames(STORE.filter(game -> game.canBeRented()));
    }
  }
}
