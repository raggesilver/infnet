import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public abstract class Pedido {
  protected static final double RATE_PER_KG = 8.0;

  private static final List<String> SERVED_CITIES =
    List.of("São Paulo", "Rio de Janeiro", "Belo Horizonte", "Curitiba", "Recife");

  private static int totalCreated = 0;

  private final String code;
  private double weight;
  private final Endereco address;
  private final LocalDateTime createdAt;
  private final Prioridade priority;

  protected Pedido(String code, double weight, Endereco address, Prioridade priority)
      throws DestinoInvalidoException {
    if (weight <= 0) throw new IllegalArgumentException("O peso deve ser maior que zero.");
    if (!SERVED_CITIES.contains(address.getCity())) throw new DestinoInvalidoException(address.getCity());
    this.code = code;
    this.weight = weight;
    this.address = address;
    this.createdAt = LocalDateTime.now();
    this.priority = priority;
    totalCreated++;
  }

  public String getCode() {
    return code;
  }

  public double getWeight() {
    return weight;
  }

  public boolean setWeight(double weight) {
    if (weight <= 0) return false;
    this.weight = weight;
    return true;
  }

  public Prioridade getPriority() {
    return priority;
  }

  public Endereco getAddress() {
    return address;
  }

  public static int getTotalCreated() {
    return totalCreated;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public abstract double calcularCustoTotal();

  @Override
  public String toString() {
    return String.format(Locale.of("pt", "BR"), "%s %s | %.2f kg | endereço: %s | prioridade: %s | criado em %s",
      getClass().getSimpleName(), code, weight, address, priority,
      createdAt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
  }
}
