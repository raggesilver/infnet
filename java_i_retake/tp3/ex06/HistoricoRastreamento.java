import java.util.ArrayList;
import java.util.List;

public class HistoricoRastreamento {
  private final List<String> events = new ArrayList<>();

  public HistoricoRastreamento(String initialStatus) {
    register(initialStatus);
  }

  public void register(String status) {
    events.add(status);
  }

  public String currentStatus() {
    return events.getLast();
  }

  public List<String> getEvents() {
    return List.copyOf(events);
  }
}
