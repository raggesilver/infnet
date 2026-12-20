import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {
  private final String customer;
  private final LocalDate rentedOn;
  private final LocalDate dueOn;
  private LocalDate returnedOn;

  public Rental(String customer, LocalDate rentedOn, int rentalDays) {
    this.customer = customer;
    this.rentedOn = rentedOn;
    this.dueOn = rentedOn.plusDays(rentalDays);
  }

  public String getCustomer() {
    return customer;
  }

  public LocalDate getDueOn() {
    return dueOn;
  }

  public boolean isOpen() {
    return returnedOn == null;
  }

  public void finish(int daysKept) {
    returnedOn = rentedOn.plusDays(daysKept);
  }

  public int getDaysLate() {
    if (isOpen() || !returnedOn.isAfter(dueOn)) return 0;
    return (int) ChronoUnit.DAYS.between(dueOn, returnedOn);
  }
}
