package Smart_Hospital_Appointment_Management_System.src;

import java.util.Scanner;

public class Main {

    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        var doctorService = new DoctorService(DataStore.DOCTORS);
        var patientService = new PatientService(DataStore.PATIENTS);
        var appointmentService = new AppointmentService(doctorService, patientService);
        var reportService = new ReportService(appointmentService);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt();
            switch (choice) {
                case 1 -> showDoctors(doctorService);
                case 2 -> searchDoctor(doctorService);
                case 3 -> searchPatient(patientService);
                case 4 -> book(appointmentService);
                case 5 -> printList(appointmentService.all());
                case 6 -> searchAppointment(appointmentService);
                case 7 -> cancel(appointmentService);
                case 8 -> printList(appointmentService.today());
                case 9 -> reportService.printHospitalReport();
                case 10 -> reportService.generateAsyncReport();
                case 11 -> {
                    System.out.println("Thank you. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please enter 1-11.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("""

                =====================================
                HOSPITAL APPOINTMENT MANAGEMENT
                =====================================
                1. Display All Doctors
                2. Search Doctor By Specialization
                3. Search Patient By ID
                4. Book Appointment
                5. Display All Appointments
                6. Search Appointment By ID
                7. Cancel Appointment
                8. Display Today's Appointments
                9. Generate Hospital Report
                10. Generate Async Report
                11. Exit""");
        System.out.print("Enter Your Choice: ");
    }

    private static void showDoctors(DoctorService service) {
        service.displayAll();
        System.out.println("\n--- Doctors with consultation fee above Rs.600 ---");
        service.print(service.feesAbove600());
        System.out.println("\n--- Doctors sorted by consultation fee ---");
        service.print(service.sortedByFee());
        System.out.println("\n--- Doctor list ---");
        service.labels().forEach(System.out::println);
    }

    private static void searchDoctor(DoctorService service) {
        System.out.print("Enter Specialization: ");
        String spec = SC.nextLine();
        if (spec.isBlank()) {
            System.out.println("Specialization cannot be blank.");
            return;
        }
        service.print(service.searchBySpecialization(spec));
    }

    private static void searchPatient(PatientService service) {
        System.out.print("Enter Patient ID: ");
        int id = readInt();
        service.findById(id).ifPresentOrElse(System.out::println,
                () -> System.out.println("Patient not found for ID " + id));
    }

    private static void book(AppointmentService service) {
        System.out.println("========== BOOK APPOINTMENT ==========");
        System.out.print("Enter Patient ID: ");
        int patientId = readInt();
        System.out.print("Enter Doctor ID: ");
        int doctorId = readInt();
        System.out.print("Enter Date: ");
        String date = SC.nextLine();
        System.out.print("Enter Time: ");
        String time = SC.nextLine();

        BookingResult result = service.book(patientId, doctorId, date, time);
        // Pattern matching over the sealed interface: compiler checks all cases are covered.
        String message = switch (result) {
            case BookingResult.Success s ->
                    "========== CONFIRMATION ==========\n" + s.appointment().details()
                            + "\nAppointment booked successfully!";
            case BookingResult.InvalidPatient p -> "Error: No patient with ID " + p.patientId();
            case BookingResult.InvalidDoctor d -> "Error: No doctor with ID " + d.doctorId();
            case BookingResult.Duplicate d ->
                    "Error: " + d.doctorName() + " is already booked at that date and time.";
            case BookingResult.InvalidInput i -> "Error: " + i.reason();
        };
        System.out.println(message);
    }

    private static void searchAppointment(AppointmentService service) {
        System.out.print("Enter Appointment ID: ");
        int id = readInt();
        service.findById(id).ifPresentOrElse(a -> System.out.println(a.details()),
                () -> System.out.println("Appointment not found for ID " + id));
    }

    private static void cancel(AppointmentService service) {
        System.out.print("Enter Appointment ID to cancel: ");
        int id = readInt();
        System.out.println(service.cancel(id)
                ? "Appointment " + id + " cancelled successfully."
                : "Cannot cancel: appointment not found or already cancelled.");
    }

    private static void printList(java.util.List<Appointment> list) {
        if (list.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        list.forEach(System.out::println);
    }

    private static int readInt() {
        String line = SC.nextLine().strip();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
