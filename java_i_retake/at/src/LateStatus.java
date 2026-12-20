public enum LateStatus {
  ON_TIME("No prazo"),
  LATE("Atrasado"),
  SEVERELY_LATE("Atraso grave");

  private final String label;

  LateStatus(String label) {
    this.label = label;
  }

  public String getLabel() {
    return label;
  }
}
