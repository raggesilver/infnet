public class ConsoleGame extends Game {
  private final String platform;
  private final boolean discInGoodCondition;

  public ConsoleGame(String title, String publisher, String code, Genre genre, double dailyRate,
      String platform, boolean discInGoodCondition) {
    super(title, publisher, code, genre, dailyRate);
    this.platform = platform;
    this.discInGoodCondition = discInGoodCondition;
  }

  public String getPlatform() {
    return platform;
  }

  @Override
  public int getRentalDays() {
    return 7;
  }

  @Override
  public boolean canBeRented() {
    return !isRented() && discInGoodCondition;
  }

  @Override
  public String getSummary() {
    return super.getSummary() + " | Console: " + platform
      + (discInGoodCondition ? "" : " (disco danificado)");
  }
}
