import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        // Two uses of "new" create two different objects from the same class.
        Appointment monday = new Appointment(LocalDate.of(2026, 12, 14),
                LocalTime.of(15, 30), LocalTime.of(16, 0), "Monday appointment");
        Appointment saxPractice = new Appointment(LocalDate.of(2026, 12, 15),
                LocalTime.of(18, 0), LocalTime.of(20, 0), "Saxophone practice");

        System.out.println("Two entries from the same Appointment class:");
        System.out.println(monday.summary());
        System.out.println(saxPractice.summary());

        // Changing one object's start time leaves the other object's time alone.
        saxPractice.setStartTime(LocalTime.of(19, 0));
        System.out.println("\nAfter moving saxophone practice:");
        System.out.println("Monday still starts at " + monday.getStartTime());
        System.out.println("Saxophone practice now starts at " + saxPractice.getStartTime());

        if (!monday.getStartTime().equals(LocalTime.of(15, 30))
                || !saxPractice.getStartTime().equals(LocalTime.of(19, 0))) {
            throw new AssertionError("Each appointment should keep its own start time.");
        }
    }
}
