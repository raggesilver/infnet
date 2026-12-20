import java.time.format.DateTimeFormatter;

public class RentalDesk {
  private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

  private final RentalStore store;
  private final OperationHistory history;
  private int attempts = 0;

  public RentalDesk(RentalStore store, OperationHistory history) {
    this.store = store;
    this.history = history;
  }

  public int getAttempts() {
    return attempts;
  }

  public void rent(String code, String customer) {
    var result = "falha inesperada";
    try {
      var rental = store.rent(code, customer);
      result = "concluído para " + rental.getCustomer();
      System.out.println("Aluguel concluído. Devolver até " + rental.getDueOn().format(DATE) + ".");
    } catch (RentalException e) {
      result = "recusado: " + e.getMessage();
      System.out.println("Aluguel recusado: " + e.getMessage());
    } finally {
      attempts++;
      history.save("Aluguel de " + code + " " + result);
      System.out.println("Tentativas de operação até agora: " + attempts);
    }
  }

  public void returnGame(String code, int daysKept) {
    var result = "falha inesperada";
    try {
      var rental = store.returnGame(code, daysKept);
      var daysLate = rental.getDaysLate();
      var fee = LateFeeCalculator.calculateFee(daysLate, store.findGame(code).getDailyRate());
      var status = LateFeeCalculator.classify(daysLate, fee).getLabel();
      result = String.format("concluída: %s, multa de R$ %.2f", status, fee);
      System.out.printf("Devolução concluída. Situação: %s | dias de atraso: %d | multa: R$ %.2f%n",
        status, daysLate, fee);
    } catch (RentalException e) {
      result = "recusada: " + e.getMessage();
      System.out.println("Devolução recusada: " + e.getMessage());
    } finally {
      attempts++;
      history.save("Devolução de " + code + " " + result);
      System.out.println("Tentativas de operação até agora: " + attempts);
    }
  }
}
