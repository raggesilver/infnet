public class BoardGame extends Game {
  private final int maxPlayers;
  private final int missingPieces;

  public BoardGame(String title, String publisher, String code, Genre genre, double dailyRate,
      int maxPlayers, int missingPieces) {
    super(title, publisher, code, genre, dailyRate);
    this.maxPlayers = maxPlayers;
    this.missingPieces = missingPieces;
  }

  public int getMaxPlayers() {
    return maxPlayers;
  }

  @Override
  public int getRentalDays() {
    return 14;
  }

  @Override
  public boolean canBeRented() {
    return !isRented() && missingPieces == 0;
  }

  @Override
  public String getSummary() {
    return super.getSummary() + " | Tabuleiro: até " + maxPlayers + " jogadores"
      + (missingPieces == 0 ? "" : " (peças faltando: " + missingPieces + ")");
  }
}
