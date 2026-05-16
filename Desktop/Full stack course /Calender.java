import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;

public class Calender {
    public static void main(String[] ags) {
        LocalDate today = LocalDate.now();
        System.out.println("Today is: " + today);

        Month currentMonth = today.getMonth();
        LocalDate day = today.withDayOfMonth(1);

        String[] daysOfWeek = {"Su", "Mo", "Tu", "We", "Th", "Fr", "Sa"};
        for (int i = 0; i < daysOfWeek.length; i++) {
            System.out.print(daysOfWeek[i] + " ");
        }
        System.out.println();

        // Print leading spaces for the first day of the month
        for (int i = 0; i < day.getDayOfWeek().getValue() % 7; i++) {
            System.out.print("   ");
        }

        while (currentMonth.equals(day.getMonth())) {
            int daysOfMonth = day.getDayOfMonth();

            if (daysOfMonth < 10) {
                System.out.print(" ");
            }
            System.out.print(daysOfMonth + " ");

            if (day.getDayOfWeek().equals(DayOfWeek.SATURDAY)) {
                System.out.println();
            }

            day = day.plusDays(1);
        }
    }
}
