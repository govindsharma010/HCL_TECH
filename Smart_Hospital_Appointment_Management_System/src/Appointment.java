package Smart_Hospital_Appointment_Management_System.src;


import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public record Appointment(int id, String patientName, String doctorName,
                          LocalDate date, LocalTime time, double fee,
                          AppointmentStatus status) {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("hh:mm a");

    /** Records are immutable, so cancelling returns a new copy with CANCELLED status. */
    public Appointment withStatus(AppointmentStatus newStatus) {
        return new Appointment(id, patientName, doctorName, date, time, fee, newStatus);
    }

    public String details() {
        return """
                Appointment ID  : %d
                Patient Name    : %s
                Doctor Name     : %s
                Appointment     : %s
                Time            : %s
                Consultation Fee: Rs.%.0f
                Status          : %s""".formatted(id, patientName, doctorName,
                DATE_FMT.format(date), TIME_FMT.format(time).toUpperCase(), fee, status);
    }

    @Override
    public String toString() {
        return String.format("%-5d %-10s %-12s %s %s Rs.%-5.0f %s",
                id, patientName, doctorName, DATE_FMT.format(date),
                TIME_FMT.format(time).toUpperCase(), fee, status);
    }
}
