package Smart_Hospital_Appointment_Management_System.src;


public record Patient(int id, String name, int age, String phone) {
    @Override
    public String toString() {
        return String.format("%-5d %-12s Age: %-3d Phone: %s", id, name, age, phone);
    }
}
