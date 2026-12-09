package Smart_Hospital_Appointment_Management_System.src;



import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/** Module 1: Doctor & Patient management using lambdas, functional interfaces and streams. */
public class DoctorService {

    private final List<Doctor> doctors;

    public DoctorService(List<Doctor> doctors) {
        this.doctors = doctors;
        this.doctorSupplier = () -> this.doctors;
    }

    // Supplier: supplies the data source
    private final Supplier<List<Doctor>> doctorSupplier;

    // Consumer: prints one doctor (method reference used below)
    private final Consumer<Doctor> printer = d -> System.out.println(d);

    // Predicate: fee above 600
    private final Predicate<Doctor> feeAbove600 = d -> d.fee() > 600;

    // Function: Doctor -> display label
    private final Function<Doctor, String> label = d -> d.name() + " (" + d.specialization() + ")";

    public void displayAll() {
        System.out.printf("%-5s %-12s %-16s %s%n", "ID", "Doctor", "Specialization", "Fee");
        System.out.println("-".repeat(45));
        doctorSupplier.get().forEach(printer);
    }

    public List<Doctor> searchBySpecialization(String keyword) {
        String key = keyword.strip().toLowerCase();
        return doctorSupplier.get().stream()
                .filter(d -> d.specialization().toLowerCase().contains(key))
                .toList();
    }

    public List<Doctor> feesAbove600() {
        return doctorSupplier.get().stream().filter(feeAbove600).toList();
    }

    public List<Doctor> sortedByFee() {
        return doctorSupplier.get().stream()
                .sorted(Comparator.comparingDouble(Doctor::fee))
                .toList();
    }

    public List<String> labels() {
        return doctorSupplier.get().stream().map(label).toList();
    }

    public Optional<Doctor> findById(int id) {
        return doctors.stream().filter(d -> d.id() == id).findFirst();
    }

    public void print(List<Doctor> list) {
        if (list.isEmpty()) {
            System.out.println("No doctors found.");
        } else {
            list.forEach(printer);
        }
    }
}
