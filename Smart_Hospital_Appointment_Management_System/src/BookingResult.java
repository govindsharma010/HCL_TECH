package Smart_Hospital_Appointment_Management_System.src;


/** Sealed interface: every booking attempt ends in exactly one of these outcomes. */
public sealed interface BookingResult
        permits BookingResult.Success, BookingResult.InvalidPatient,
                BookingResult.InvalidDoctor, BookingResult.Duplicate,
                BookingResult.InvalidInput {

    record Success(Appointment appointment) implements BookingResult { }
    record InvalidPatient(int patientId) implements BookingResult { }
    record InvalidDoctor(int doctorId) implements BookingResult { }
    record Duplicate(String doctorName) implements BookingResult { }
    record InvalidInput(String reason) implements BookingResult { }
}
