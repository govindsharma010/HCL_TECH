package Smart_Hospital_Appointment_Management_System.src;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

/** Module 3: analytics and asynchronous reports. */
public class ReportService {

    private final AppointmentService appointmentService;

    public ReportService(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    private long count(List<Appointment> list, AppointmentStatus status) {
        return list.stream().filter(a -> a.status() == status).count();
    }

    private double revenue(List<Appointment> list) {
        return list.stream()
                .filter(a -> a.status() == AppointmentStatus.BOOKED)
                .mapToDouble(Appointment::fee).sum();
    }

    public Map<String, List<Appointment>> groupByDoctor() {
        return appointmentService.all().stream()
                .collect(Collectors.groupingBy(Appointment::doctorName));
    }

    /** Uses groupByDoctor(), then orders doctors as in the hospital's doctor list (by ID). */
    private Map<String, Long> countByDoctor() {
        var grouped = groupByDoctor();
        Map<String, Long> counts = new java.util.LinkedHashMap<>();
        DataStore.DOCTORS.stream()
                .map(Doctor::name)
                .filter(grouped::containsKey)
                .forEach(name -> counts.put(name, (long) grouped.get(name).size()));
        return counts;
    }

    private Optional<Map.Entry<String, Long>> busiestDoctor(Map<String, Long> counts) {
        return counts.entrySet().stream().max(Map.Entry.comparingByValue());
    }

    public void printHospitalReport() {
        var list = appointmentService.all();
        var perDoctor = countByDoctor();

        System.out.println("========== HOSPITAL REPORT ==========");
        System.out.println("Total Appointments : " + list.size());
        System.out.println("Booked Appointments : " + count(list, AppointmentStatus.BOOKED));
        System.out.println("Cancelled : " + count(list, AppointmentStatus.CANCELLED));
        System.out.printf("Total Revenue : Rs.%.0f%n", revenue(list));
        System.out.println();
        System.out.println("Doctor Wise Appointments:");
        perDoctor.forEach((doc, n) -> System.out.println(doc + " : " + n));
        busiestDoctor(perDoctor).ifPresentOrElse(
                e -> System.out.println("\nBusiest Doctor : " + e.getKey() + " (" + e.getValue() + ")"),
                () -> System.out.println("\nBusiest Doctor : N/A"));
        System.out.println("\nReport Generated Successfully!");
    }
}