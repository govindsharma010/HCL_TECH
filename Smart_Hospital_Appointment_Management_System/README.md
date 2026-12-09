# Smart Hospital Appointment Management System

A console-based Core Java application that lets hospital staff view doctors, search patients,
book and cancel appointments, and generate hospital reports (including an asynchronous report).
Built with Core Java only (Java 17 or higher, tested on Java 21). No external libraries.

## Project Structure
```
Smart_Hospital_Appointment_Management_System/
├── README.md
├── .gitignore
└── src/
    ├── Doctor.java
    ├── Patient.java
    ├── DataStore.java
    ├── DoctorService.java
    ├── PatientService.java
    ├── AppointmentStatus.java
    ├── Appointment.java
    ├── BookingResult.java
    ├── AppointmentService.java
    ├── ReportService.java
    └── Main.java
```
All classes are in the package `Smart_Hospital_Appointment_Management_System.src`.

## How to Run

Run these commands from the folder that **contains** `Smart_Hospital_Appointment_Management_System`.

**Windows (PowerShell)**
```
javac -d out (Get-ChildItem Smart_Hospital_Appointment_Management_System\src\*.java).FullName
java -cp out Smart_Hospital_Appointment_Management_System.src.Main
```

**Linux / macOS**
```
javac -d out Smart_Hospital_Appointment_Management_System/src/*.java
java -cp out Smart_Hospital_Appointment_Management_System.src.Main
```

Requires JDK 17 or higher (`java -version` to check).

## Modules and Files

### Module 1: Doctor & Patient Management
| File | Purpose |
|---|---|
| `Doctor.java`, `Patient.java` | Records for doctor and patient data |
| `DataStore.java` | Predefined doctors (`List.of()`) and patients (`Map.of()`) |
| `DoctorService.java` | Display all, search by specialization, filter fee above Rs.600, sort by fee |
| `PatientService.java` | Search patient by ID (returns `Optional`) |

### Module 2: Appointment Booking & Management
| File | Purpose |
|---|---|
| `Appointment.java` | Record: ID, patient, doctor, date, time, fee, status |
| `AppointmentStatus.java` | Enum: `BOOKED`, `CANCELLED` |
| `BookingResult.java` | Sealed interface: Success, InvalidPatient, InvalidDoctor, Duplicate, InvalidInput |
| `AppointmentService.java` | Book, cancel, search by ID, display all, today's list, duplicate prevention |

### Module 3: Analytics & Async Report
| File | Purpose |
|---|---|
| `ReportService.java` | Total, booked and cancelled counts, revenue, busiest doctor, group by doctor, async report |

### Menu
| File | Purpose |
|---|---|
| `Main.java` | Console menu (options 1-11) that connects all modules |

## Menu Options
```
1.  Display All Doctors (also shows fee above Rs.600 and sorted by fee)
2.  Search Doctor By Specialization
3.  Search Patient By ID
4.  Book Appointment
5.  Display All Appointments
6.  Search Appointment By ID
7.  Cancel Appointment
8.  Display Today's Appointments
9.  Generate Hospital Report
10. Generate Async Report
11. Exit
```

## Java Features Used
- **Records**: `Doctor`, `Patient`, `Appointment`, and the cases of `BookingResult`
- **Lambda expressions, Predicate, Function, Consumer, Supplier, method references**: `DoctorService`
- **Stream API and Collectors**: filtering, sorting, `groupingBy`, `counting`, `mapToDouble`
- **Optional**: invalid patient/doctor IDs and appointment lookup
- **LocalDate and LocalTime**: booking date/time and today's appointments
- **Switch expressions**: menu handling in `Main`
- **Sealed interface and pattern matching**: booking result handled in `Main.book()`
- **String methods `strip()` and `isBlank()`**: input validation
- **Callable, Future, ExecutorService**: two parallel tasks (statistics and revenue)
- **CompletableFuture**: `supplyAsync`, `thenApply`, `thenAccept`
- **Text blocks and `var`**: menu, confirmation and async report

## Predefined Data

**Doctors**

| ID | Name | Specialization | Fee |
|---|---|---|---|
| 101 | Dr. Amit | Cardiologist | Rs.800 |
| 102 | Dr. Priya | Dermatologist | Rs.600 |
| 103 | Dr. Rahul | Neurologist | Rs.1000 |
| 104 | Dr. Neha | Dentist | Rs.500 |
| 105 | Dr. Karan | Orthopedic | Rs.700 |

**Patients:** 201 Rahul, 202 Sneha, 203 Arjun, 204 Meera, 205 Vikram

## Sample Run: Booking an Appointment
```
========== BOOK APPOINTMENT ==========
Enter Patient ID: 201
Enter Doctor ID: 101
Enter Date: 2026-12-10
Enter Time: 10:30
========== CONFIRMATION ==========
Appointment ID  : 5001
Patient Name    : Rahul
Doctor Name     : Dr. Amit
Appointment     : 10-12-2026
Time            : 10:30 AM
Consultation Fee: Rs.800
Status          : BOOKED
Appointment booked successfully!
```

## Notes
- Enter the date as `yyyy-MM-dd` (e.g. `2026-12-10`) and the time as `HH:mm` (e.g. `10:30`).
  Output is shown as `dd-MM-yyyy` and `hh:mm a`.
- Appointment IDs start at 5001.
- A doctor cannot be booked twice for the same date and time. A cancelled slot can be rebooked.
- Bookings in the past, blank input, wrong date format, and unknown patient or doctor IDs
  are rejected with a clear message.
- Total revenue counts only `BOOKED` appointments.
- All report values are calculated dynamically from the appointment list.
- The appointment list is kept in memory, so data resets when the program exits.
