import java.util.Scanner;

public class PatientAppointmentSystem {

    static Scanner input = new Scanner(System.in);

    static String[] patientName = new String[20];
    static int[] patientAge = new int[20];
    static String[] patientGender = new String[20];
    static String[] patientPhone = new String[20];

    static String[] doctorName = new String[20];
    static String[] appointmentDate = new String[20];
    static String[] appointmentTime = new String[20];
    static boolean[] appointmentBooked = new boolean[20];

    static int totalPatients = 0;

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("     PATIENT APPOINTMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Book Appointment");
            System.out.println("4. View Appointments");
            System.out.println("5. Calculate Bill");
            System.out.println("6. Cancel Appointment");
            System.out.println("7. Search Patient");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    addPatient();
                    break;

                case 2:
                    viewPatients();
                    break;

                case 3:
                    bookAppointment();
                    break;

                case 4:
                    viewAppointments();
                    break;

                case 5:
                    calculateBill();
                    break;

                case 6:
                    cancelAppointment();
                    break;

                case 7:
                    searchPatient();
                    break;

                case 8:
                    System.out.println("\nThank You For Using Patient Appointment System.");
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        } while (choice != 8);

    }

    public static void addPatient() {

        if (totalPatients == patientName.length) {
            System.out.println("Patient List is Full.");
            return;
        }

        System.out.println("\n========== ADD PATIENT ==========");

        System.out.print("Enter Patient Name: ");
        patientName[totalPatients] = input.nextLine();

        System.out.print("Enter Age: ");
        patientAge[totalPatients] = input.nextInt();
        input.nextLine();

        System.out.print("Enter Gender: ");
        patientGender[totalPatients] = input.nextLine();

        System.out.print("Enter Phone Number: ");
        patientPhone[totalPatients] = input.nextLine();

        totalPatients++;

        System.out.println("Patient Added Successfully.");

    }

    public static void viewPatients() {

        if (totalPatients == 0) {
            System.out.println("\nNo Patients Found.");
            return;
        }

        System.out.println("\n========== PATIENT LIST ==========");

        for (int i = 0; i < totalPatients; i++) {

            System.out.println("----------------------------------");
            System.out.println("Patient ID : " + (i + 1));
            System.out.println("Name       : " + patientName[i]);
            System.out.println("Age        : " + patientAge[i]);
            System.out.println("Gender     : " + patientGender[i]);
            System.out.println("Phone      : " + patientPhone[i]);

        }

    }

    public static void bookAppointment() {

        if (totalPatients == 0) {
            System.out.println("\nNo Patient Available.");
            return;
        }

        System.out.print("\nEnter Patient ID: ");
        int id = input.nextInt();
        input.nextLine();

        if (id < 1 || id > totalPatients) {
            System.out.println("Invalid Patient ID.");
            return;
        }

        if (appointmentBooked[id - 1]) {
            System.out.println("Appointment Already Booked.");
            return;
        }

        System.out.println("\n1. Dr. Ahmed");
        System.out.println("2. Dr. Sara");
        System.out.println("3. Dr. Ali");
        System.out.println("4. Dr. Fatima");

        System.out.print("Choose Doctor: ");

        int doctor = input.nextInt();
        input.nextLine();

        switch (doctor) {

            case 1:
                doctorName[id - 1] = "Dr. Ahmed";
                break;

            case 2:
                doctorName[id - 1] = "Dr. Sara";
                break;

            case 3:
                doctorName[id - 1] = "Dr. Ali";
                break;

            case 4:
                doctorName[id - 1] = "Dr. Fatima";
                break;

            default:
                System.out.println("Invalid Choice.");
                return;
        }

        System.out.print("Enter Appointment Date: ");
        appointmentDate[id - 1] = input.nextLine();

        System.out.print("Enter Appointment Time: ");
        appointmentTime[id - 1] = input.nextLine();

        appointmentBooked[id - 1] = true;

        System.out.println("Appointment Booked Successfully.");
            }

    public static void viewAppointments() {

        if (totalPatients == 0) {
            System.out.println("\nNo Patients Found.");
            return;
        }

        boolean found = false;

        System.out.println("\n========== APPOINTMENT LIST ==========");

        for (int i = 0; i < totalPatients; i++) {

            if (appointmentBooked[i]) {

                found = true;

                System.out.println("----------------------------------");
                System.out.println("Patient ID : " + (i + 1));
                System.out.println("Patient    : " + patientName[i]);
                System.out.println("Doctor     : " + doctorName[i]);
                System.out.println("Date       : " + appointmentDate[i]);
                System.out.println("Time       : " + appointmentTime[i]);

            }

        }

        if (!found) {
            System.out.println("No Appointments Found.");
        }

    }

    public static void calculateBill() {

        if (totalPatients == 0) {
            System.out.println("\nNo Patients Found.");
            return;
        }

        System.out.print("\nEnter Patient ID: ");
        int id = input.nextInt();

        if (id < 1 || id > totalPatients) {
            System.out.println("Invalid Patient ID.");
            return;
        }

        if (!appointmentBooked[id - 1]) {
            System.out.println("Appointment Not Booked.");
            return;
        }

        System.out.println("\n========== SERVICES ==========");
        System.out.println("1. General Checkup");
        System.out.println("2. Blood Test");
        System.out.println("3. X-Ray");
        System.out.println("4. ECG");

        System.out.print("Choose Service: ");
        int service = input.nextInt();

        int bill = 0;
        String serviceName = "";

        switch (service) {

            case 1:
                serviceName = "General Checkup";
                bill = 1000;
                break;

            case 2:
                serviceName = "Blood Test";
                bill = 1500;
                break;

            case 3:
                serviceName = "X-Ray";
                bill = 2000;
                break;

            case 4:
                serviceName = "ECG";
                bill = 2500;
                break;

            default:
                System.out.println("Invalid Service.");
                return;

        }

        System.out.println("\n========== BILL ==========");
        System.out.println("Patient : " + patientName[id - 1]);
        System.out.println("Doctor  : " + doctorName[id - 1]);
        System.out.println("Service : " + serviceName);
        System.out.println("Amount  : Rs. " + bill);
        System.out.println("==========================");

    }

    public static void cancelAppointment() {

        if (totalPatients == 0) {
            System.out.println("\nNo Patients Found.");
            return;
        }

        System.out.print("\nEnter Patient ID: ");
        int id = input.nextInt();

        if (id < 1 || id > totalPatients) {
            System.out.println("Invalid Patient ID.");
            return;
        }

        if (!appointmentBooked[id - 1]) {
            System.out.println("No Appointment Found.");
            return;
        }

        appointmentBooked[id - 1] = false;
        doctorName[id - 1] = "";
        appointmentDate[id - 1] = "";
        appointmentTime[id - 1] = "";

        System.out.println("Appointment Cancelled Successfully.");

    }
        public static void searchPatient() {

        if (totalPatients == 0) {
            System.out.println("\nNo Patients Found.");
            return;
        }

        input.nextLine();

        System.out.print("Enter Patient Name: ");
        String search = input.nextLine();

        boolean found = false;

        for (int i = 0; i < totalPatients; i++) {

            if (patientName[i].equalsIgnoreCase(search)) {

                found = true;

                System.out.println("\n========== PATIENT DETAILS ==========");
                System.out.println("Patient ID : " + (i + 1));
                System.out.println("Name       : " + patientName[i]);
                System.out.println("Age        : " + patientAge[i]);
                System.out.println("Gender     : " + patientGender[i]);
                System.out.println("Phone      : " + patientPhone[i]);

                if (appointmentBooked[i]) {

                    System.out.println("Doctor     : " + doctorName[i]);
                    System.out.println("Date       : " + appointmentDate[i]);
                    System.out.println("Time       : " + appointmentTime[i]);

                } else {

                    System.out.println("Appointment: Not Booked");

                }

            }

        }

        if (!found) {

            System.out.println("Patient Not Found.");

        }

    }

}
