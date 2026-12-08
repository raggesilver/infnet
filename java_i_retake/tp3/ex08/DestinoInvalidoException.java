public class DestinoInvalidoException extends Exception {
  public DestinoInvalidoException(String city) {
    super("Cidade não atendida: " + city);
  }
}
