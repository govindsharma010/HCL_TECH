package Smart_Hospital_Appointment_Management_System.src;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

/** Module 2: booking, cancelling, searching appointments. */
public class AppointmentService {

    private final List<Appointment> appointments = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(5000);
    private final DoctorService doctorService;
    private final PatientService patientService;

    public AppointmentService(DoctorService doctorService, PatientService patientService) {
        this.doctorService = doctorService;
        this.patientService = patientService;
    }

    public synchronized BookingResult book(int patientId, int doctorId, String dateText, String timeText) {
        if (dateText == null || dateText.isBlank() || timeText == null || timeText.isBlank()) {
            return new BookingResult.InvalidInput("Date and time must not be blank.");
        }
        LocalDate date;
        LocalTime time;
        try {
            date = LocalDate.parse(dateText.strip());
            time = LocalTime.parse(timeText.strip());
        } catch (Exception e) {
            return new BookingResult.InvalidInput("Use date as yyyy-MM-dd and time as HH:mm.");
        }
        if (date.isBefore(LocalDate.now())) {
            return new BookingResult.InvalidInput("Cannot book an appointment in the past.");
        }

        Optional<Patient> patient = patientService.findById(patientId);
        if (patient.isEmpty()) {
            return new BookingResult.InvalidPatient(patientId);
        }
        Optional<Doctor> doctor = doctorService.findById(doctorId);
        if (doctor.isEmpty()) {
            return new BookingResult.InvalidDoctor(doctorId);
        }

        Doctor d = doctor.get();
        boolean clash = appointments.stream().anyMatch(a ->
                a.doctorName().equals(d.name()) && a.date().equals(date)
                        && a.time().equals(time) && a.status() == AppointmentStatus.BOOKED);
        if (clash) {
            return new BookingResult.Duplicate(d.name());
        }

        // Fee is calculated automatically from the doctor's consultation fee.
        var appointment = new Appointment(idGenerator.incrementAndGet(), patient.get().name(),
                d.name(), date, time, d.fee(), AppointmentStatus.BOOKED);
        appointments.add(appointment);
        return new BookingResult.Success(appointment);
    }

    public Optional<Appointment> findById(int id) {
        return appointments.stream().filter(a -> a.id() == id).findFirst();
    }

    public synchronized boolean cancel(int id) {
        for (int i = 0; i < appointments.size(); i++) {
            Appointment a = appointments.get(i);
            if (a.id() == id && a.status() == AppointmentStatus.BOOKED) {
                appointments.set(i, a.withStatus(AppointmentStatus.CANCELLED));
                return true;
            }
        }
        return false;
    }

    public List<Appointment> all() {
        return List.copyOf(appointments);
    }

    public List<Appointment> today() {
        LocalDate today = LocalDate.now();
        return appointments.stream().filter(a -> a.date().equals(today)).toList();
    }
}

