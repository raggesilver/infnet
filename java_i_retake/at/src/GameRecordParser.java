public class GameRecordParser {
  private static final int FIELD_COUNT = 4;
  private static final int LETTER_COUNT = 3;
  private static final int CODE_LENGTH = 7;

  /** Separa uma linha no formato título;gênero;diária;código. */
  public static String[] splitFields(String line) {
    if (line == null || line.isBlank()) {
      throw new IllegalArgumentException("a linha está vazia");
    }

    // O limite -1 preserva campos vazios no final da linha.
    var fields = line.split(";", -1);
    if (fields.length != FIELD_COUNT) {
      throw new IllegalArgumentException(
        "a linha deve ter " + FIELD_COUNT + " campos, mas tem " + fields.length);
    }

    for (var i = 0; i < fields.length; i++) {
      fields[i] = fields[i].trim();
    }
    return fields;
  }

  public static String normalizeCode(String code) {
    return code.replace(" ", "").replace("-", "").toUpperCase();
  }

  /** Um código válido tem 3 letras seguidas de 4 dígitos, como ABC1234. */
  public static boolean isValidCode(String code) {
    if (code.length() != CODE_LENGTH) return false;

    for (var i = 0; i < code.length(); i++) {
      var character = code.charAt(i);
      var isExpectedType = i < LETTER_COUNT ? Character.isLetter(character) : Character.isDigit(character);
      if (!isExpectedType) return false;
    }
    return true;
  }

  public static boolean[] isValidCode(String[] codes) {
    var results = new boolean[codes.length];
    for (var i = 0; i < codes.length; i++) {
      results[i] = isValidCode(codes[i]);
    }
    return results;
  }
}
