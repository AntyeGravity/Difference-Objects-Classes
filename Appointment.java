import java.time.LocalDate;
import java.time.LocalTime;

// This class is the blueprint. It defines what every appointment stores and does.
public class Appointment {
    // Each object gets its own values for these fields.
    private final LocalDate date;
    private LocalTime startTime;
    private final LocalTime endTime;
    private final String description;

    public Appointment(LocalDate date, LocalTime startTime, LocalTime endTime,
                       String description) {
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.description = description;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime newStartTime) {
        if (!newStartTime.isBefore(endTime)) {
            throw new IllegalArgumentException("The start time must be before the end time.");
        }
        startTime = newStartTime;
    }

    public String summary() {
        return date + " | " + startTime + "-" + endTime + " | " + description;
    }
}
