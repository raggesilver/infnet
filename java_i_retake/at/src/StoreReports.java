import java.util.List;

public class StoreReports {
  public static void printGames(List<Game> games) {
    if (games.isEmpty()) {
      System.out.println("Nenhum jogo encontrado.");
      return;
    }
    for (var game : games) {
      System.out.printf("%s | %s%n", game.getSummary(), describeStatus(game));
    }
  }

  private static String describeStatus(Game game) {
    if (game.isRented()) return "Alugado para " + game.getOpenRental().getCustomer();
    return game.canBeRented() ? "Disponível" : "Indisponível";
  }

  public static void printSummary(RentalStore store) {
    System.out.println("Total de jogos: " + store.getGames().size());
    System.out.println("Disponíveis: " + store.filter(game -> game.canBeRented()).size());
    for (var genre : Genre.values()) {
      System.out.printf("%-10s: %d%n", genre.getLabel(), store.countByGenre(genre));
    }
  }

  public static void printLocation(GameShelves shelves, String code) {
    var location = shelves.find(code);
    if (location == null) {
      System.out.println("O código " + code + " não existe nas estantes.");
      return;
    }
    System.out.printf("%s está na estante %d, posição %d.%n",
      code, location.shelf() + 1, location.position() + 1);
  }

  public static void printHighlight(GameHighlight highlight) {
    if (highlight == null) {
      System.out.println("Não há jogos cadastrados.");
      return;
    }

    var game = highlight.game();
    System.out.println("Destaque: " + game.getTitle() + " (" + highlight.reason() + ")");
    if (game instanceof ConsoleGame consoleGame) {
      System.out.println("Ligue o " + consoleGame.getPlatform() + " e aproveite!");
    } else if (game instanceof BoardGame boardGame) {
      System.out.println("Monte a mesa e chame a turma: até " + boardGame.getMaxPlayers() + " jogadores!");
    }
  }
}
