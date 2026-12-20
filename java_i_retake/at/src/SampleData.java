import java.time.LocalDate;

public class SampleData {
  public static RentalStore createStore() {
    var store = new RentalStore();
    var zelda = new ConsoleGame("Zelda: Breath of the Wild", "Nintendo", "ZEL2017", Genre.ACTION, 12, "Switch", true);
    var catan = new BoardGame("Catan", "Devir", "CAT1995", Genre.STRATEGY, 8, 4, 0);

    store.register(zelda);
    store.register(new ConsoleGame("God of War", "Sony", "GOW2018", Genre.ACTION, 10, "PS4", true));
    store.register(new ConsoleGame("The Witcher 3", "CD Projekt", "WIT2015", Genre.RPG, 9, "PS4", false));
    store.register(new ConsoleGame("Persona 5", "Atlus", "PER2016", Genre.RPG, 11, "PS4", true));
    store.register(new ConsoleGame("EA FC 24", "EA", "EAF2023", Genre.SPORTS, 14, "PS5", true));
    store.register(new ConsoleGame("Mario Kart 8", "Nintendo", "MAR2014", Genre.FAMILY, 12, "Switch", true));
    store.register(catan);
    store.register(new BoardGame("Ticket to Ride", "Galápagos", "TIC2004", Genre.FAMILY, 9, 5, 0));
    store.register(new BoardGame("War", "Grow", "WAR1972", Genre.STRATEGY, 5, 6, 3));
    store.register(new BoardGame("Dixit", "Galápagos", "DIX2008", Genre.FAMILY, 7, 6, 0));
    store.register(new BoardGame("Gloomhaven", "Galápagos", "GLO2017", Genre.RPG, 20, 4, 0));
    store.register(new BoardGame("Azul", "Galápagos", "AZU2017", Genre.STRATEGY, 8, 4, 0));

    addPastRental(catan, "Marina", 60);
    addPastRental(catan, "Rafael", 30);
    addPastRental(zelda, "Bianca", 20);
    return store;
  }

  private static void addPastRental(Game game, String customer, int daysAgo) {
    game.startRental(customer, LocalDate.now().minusDays(daysAgo)).finish(5);
  }
}
