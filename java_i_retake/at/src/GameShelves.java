import java.util.Arrays;

public class GameShelves {
  private static final int POSITIONS_PER_SHELF = 4;

  private final String[][] shelves;

  public GameShelves(String[] codes) {
    var sortedCodes = codes.clone();
    Arrays.sort(sortedCodes);

    var shelfCount = (int) Math.ceil((double) sortedCodes.length / POSITIONS_PER_SHELF);
    shelves = new String[shelfCount][];
    for (var shelf = 0; shelf < shelfCount; shelf++) {
      var start = shelf * POSITIONS_PER_SHELF;
      var end = Math.min(start + POSITIONS_PER_SHELF, sortedCodes.length);
      shelves[shelf] = Arrays.copyOfRange(sortedCodes, start, end);
    }
  }

  /** Busca binária iterativa. Retorna a posição do código na linha ou -1 se não existir. */
  public static int binarySearch(String[] row, String code) {
    var start = 0;
    var end = row.length - 1;

    while (start <= end) {
      var middle = (start + end) / 2;
      var comparison = code.compareTo(row[middle]);

      if (comparison == 0) return middle;
      if (comparison > 0) {
        start = middle + 1;
      } else {
        end = middle - 1;
      }
    }
    return -1;
  }

  /** Retorna a localização do código ou null se ele não estiver em nenhuma estante. */
  public ShelfPosition find(String code) {
    for (var shelf = 0; shelf < shelves.length; shelf++) {
      var position = binarySearch(shelves[shelf], code);
      if (position >= 0) return new ShelfPosition(shelf, position);
    }
    return null;
  }

  public void print() {
    for (var shelf = 0; shelf < shelves.length; shelf++) {
      System.out.printf("Estante %d: %s%n", shelf + 1, String.join(" | ", shelves[shelf]));
    }
  }
}
