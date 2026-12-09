package Smart_Hospital_Appointment_Management_System.src;


import java.util.Map;
import java.util.Optional;

public class PatientService {

    private final Map<Integer, Patient> patients;

    public PatientService(Map<Integer, Patient> patients) {
        this.patients = patients;
    }

    /** Optional avoids null for unknown IDs. */
    public Optional<Patient> findById(int id) {
        return Optional.ofNullable(patients.get(id));
    }
}
