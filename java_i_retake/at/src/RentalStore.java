import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RentalStore {
  private final Map<String, Game> gamesByCode = new LinkedHashMap<>();

  public boolean register(Game game) {
    if (hasGame(game.getCode())) return false;
    gamesByCode.put(game.getCode(), game);
    return true;
  }

  public boolean hasGame(String code) {
    return gamesByCode.containsKey(code);
  }

  public List<Game> getGames() {
    return List.copyOf(gamesByCode.values());
  }

  public String[] getCodes() {
    return gamesByCode.keySet().toArray(new String[0]);
  }

  public Rental rent(String code, String customer) throws RentalException {
    var game = findGame(code);
    if (game.isRented()) {
      throw new RentalException(game.getTitle() + " já está alugado.");
    }
    if (!game.canBeRented()) {
      throw new RentalException(game.getTitle() + " não está em condições de ser alugado.");
    }
    return game.startRental(customer, LocalDate.now());
  }

  public Rental returnGame(String code, int daysKept) throws RentalException {
    var rental = findGame(code).getOpenRental();
    if (rental == null) {
      throw new RentalException("O jogo " + code + " não está alugado.");
    }
    rental.finish(daysKept);
    return rental;
  }

  public Game findGame(String code) throws RentalException {
    var game = gamesByCode.get(code);
    if (game == null) {
      throw new RentalException("Não existe jogo com o código " + code + ".");
    }
    return game;
  }

  public List<Game> filter(GameFilter filter) {
    return gamesByCode.values().stream().filter(game -> filter.matches(game)).toList();
  }

  public int countByGenre(Genre genre) {
    return filter(game -> game.getGenre() == genre).size();
  }

  /** Destaca o jogo mais alugado. Retorna null se não houver jogos cadastrados. */
  public GameHighlight createHighlight() {
    Game mostRented = null;
    for (var game : gamesByCode.values()) {
      if (mostRented == null || game.getRentalCount() > mostRented.getRentalCount()) {
        mostRented = game;
      }
    }
    if (mostRented == null) return null;
    return new GameHighlight(mostRented, "jogo mais alugado da loja, total de aluguéis: " + mostRented.getRentalCount());
  }
}
