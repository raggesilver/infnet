import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Game implements Rentable {
  public static final double MIN_DAILY_RATE = 1;
  public static final double MAX_DAILY_RATE = 100;

  private final String title;
  private final String publisher;
  private final String code;
  private final Genre genre;
  private double dailyRate;
  private final List<Rental> rentals = new ArrayList<>();

  protected Game(String title, String publisher, String code, Genre genre, double dailyRate) {
    this.title = title;
    this.publisher = publisher;
    this.code = code;
    this.genre = genre;
    if (!setDailyRate(dailyRate)) {
      throw new IllegalArgumentException("Diária fora da faixa permitida: " + dailyRate);
    }
  }

  public abstract int getRentalDays();

  public String getTitle() {
    return title;
  }

  public String getPublisher() {
    return publisher;
  }

  public String getCode() {
    return code;
  }

  public Genre getGenre() {
    return genre;
  }

  public double getDailyRate() {
    return dailyRate;
  }

  public int getRentalCount() {
    return rentals.size();
  }

  public boolean setDailyRate(double dailyRate) {
    if (dailyRate < MIN_DAILY_RATE || dailyRate > MAX_DAILY_RATE) return false;
    this.dailyRate = dailyRate;
    return true;
  }

  public boolean isRented() {
    return getOpenRental() != null;
  }

  /** Retorna o aluguel em andamento ou null se o jogo estiver na loja. */
  public Rental getOpenRental() {
    if (rentals.isEmpty()) return null;
    var lastRental = rentals.get(rentals.size() - 1);
    return lastRental.isOpen() ? lastRental : null;
  }

  public Rental startRental(String customer, LocalDate rentedOn) {
    var rental = new Rental(customer, rentedOn, getRentalDays());
    rentals.add(rental);
    return rental;
  }

  public String getSummary() {
    return String.format("%s | %-25s | %-13s | %-10s | R$ %6.2f/dia",
      code, title, publisher, genre.getLabel(), dailyRate);
  }
}
