import java.util.Scanner;

public class ConsoleInput {
  private static final Scanner SCANNER = new Scanner(System.in);

  public static String readText(String prompt) {
    while (true) {
      System.out.print(prompt);
      var text = SCANNER.nextLine().trim();
      if (!text.isEmpty()) return text;
      System.out.println("O valor não pode ficar vazio.");
    }
  }

  public static int readInt(String prompt) {
    while (true) {
      try {
        return Integer.parseInt(readText(prompt));
      } catch (NumberFormatException e) {
        System.out.println("Digite um número inteiro.");
      }
    }
  }

  public static int readInt(String prompt, int min, int max) {
    while (true) {
      var number = readInt(prompt);
      if (number >= min && number <= max) return number;
      System.out.printf("Digite um número entre %d e %d.%n", min, max);
    }
  }

  public static double readDouble(String prompt, double min, double max) {
    while (true) {
      try {
        var number = Double.parseDouble(readText(prompt).replace(",", "."));
        if (number >= min && number <= max) return number;
        System.out.printf("Digite um valor entre %.2f e %.2f.%n", min, max);
      } catch (NumberFormatException e) {
        System.out.println("Digite um número.");
      }
    }
  }

  public static boolean readYesOrNo(String prompt) {
    while (true) {
      var answer = readText(prompt + " (s/n): ");
      if (answer.equalsIgnoreCase("s")) return true;
      if (answer.equalsIgnoreCase("n")) return false;
      System.out.println("Responda com s ou n.");
    }
  }

  public static String readCode() {
    while (true) {
      var code = GameRecordParser.normalizeCode(readText("Código (3 letras e 4 números): "));
      if (GameRecordParser.isValidCode(code)) return code;
      System.out.println("Código inválido. Exemplo: ABC-1234.");
    }
  }

  public static Genre readGenre() {
    var genres = Genre.values();
    for (var i = 0; i < genres.length; i++) {
      System.out.printf("%d - %s%n", i + 1, genres[i].getLabel());
    }
    return genres[readInt("Gênero: ", 1, genres.length) - 1];
  }
}
