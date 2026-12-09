package Smart_Hospital_Appointment_Management_System.src;


import java.util.List;
import java.util.Map;

/** Predefined hospital data using immutable List.of() and Map.of(). */
public final class DataStore {

    private DataStore() { }

    public static final List<Doctor> DOCTORS = List.of(
            new Doctor(101, "Dr. Amit",  "Cardiologist",   800),
            new Doctor(102, "Dr. Priya", "Dermatologist",  600),
            new Doctor(103, "Dr. Rahul", "Neurologist",   1000),
            new Doctor(104, "Dr. Neha",  "Dentist",        500),
            new Doctor(105, "Dr. Karan", "Orthopedic",     700));

    public static final Map<Integer, Patient> PATIENTS = Map.of(
            201, new Patient(201, "Rahul",  28, "9876500001"),
            202, new Patient(202, "Sneha",  34, "9876500002"),
            203, new Patient(203, "Arjun",  45, "9876500003"),
            204, new Patient(204, "Meera",  22, "9876500004"),
            205, new Patient(205, "Vikram", 51, "9876500005"));
}
