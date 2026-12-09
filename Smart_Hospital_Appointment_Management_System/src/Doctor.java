package Smart_Hospital_Appointment_Management_System.src;


public record Doctor(int id, String name, String specialization, double fee) {
    @Override
    public String toString() {
        return String.format("%-5d %-12s %-16s Rs.%.0f", id, name, specialization, fee);
    }
}
