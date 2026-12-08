public class Main {
  private static final String[] DAYS = {"Domingo", "Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado"};

  public static void main(String[] args) {
    int[] totals = {8, 25, 22, 19, 24, 37, 15};
    // Colunas: padrão, expresso.
    int[][] byType = {
      {6, 2},
      {18, 7},
      {15, 7},
      {14, 5},
      {16, 8},
      {22, 15},
      {11, 4},
    };

    System.out.println("=== Pedidos por dia ===");
    printSummary(totals, byType);

    System.out.println();
    System.out.println("=== Teste com valor inconsistente ===");
    int[] wrongTotals = totals.clone();
    wrongTotals[3] = 30;
    printSummary(wrongTotals, byType);
  }

  private static void printSummary(int[] totals, int[][] byType) {
    for (var day = 0; day < byType.length; day++) {
      var standard = byType[day][0];
      var express = byType[day][1];
      System.out.printf("%-8s padrão: %2d | expresso: %2d | total: %2d%n", DAYS[day], standard, express, totals[day]);
      if (standard + express != totals[day]) {
        System.out.printf("  INCONSISTÊNCIA: as colunas somam %d, mas o total esperado é %d.%n",
          standard + express, totals[day]);
      }
    }
  }
}
