public enum Genre {
  ACTION("Ação"),
  RPG("RPG"),
  STRATEGY("Estratégia"),
  FAMILY("Família"),
  SPORTS("Esportes");

  private final String label;

  Genre(String label) {
    this.label = label;
  }

  public String getLabel() {
    return label;
  }
}
