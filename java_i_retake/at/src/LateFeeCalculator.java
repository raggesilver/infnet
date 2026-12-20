public class LateFeeCalculator {
  private static final double LATE_MULTIPLIER = 1.5;
  private static final int SEVERE_DAYS = 7;
  private static final double SEVERE_FEE = 100;

  public static double calculateFee(int daysLate, double dailyRate) {
    if (daysLate <= 0) return 0;
    return daysLate * dailyRate * LATE_MULTIPLIER;
  }

  public static LateStatus classify(int daysLate, double fee) {
    if (daysLate <= 0) return LateStatus.ON_TIME;
    if (daysLate > SEVERE_DAYS || fee > SEVERE_FEE) return LateStatus.SEVERELY_LATE;
    return LateStatus.LATE;
  }
}
