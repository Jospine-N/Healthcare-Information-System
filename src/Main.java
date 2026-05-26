import java.util.Date;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        HospitalSystem service = new HospitalSystem();
        Scanner scan = new Scanner(System.in);
        while (true) {


            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Book appointment");
            System.out.println("4. Check medical record");
            System.out.println("5. Exit");

            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Id: ");
                    int pId = scan.nextInt();

                    System.out.print("Enter name: ");
                    String name = scan.next();

                    Patient patient = new Patient(pId, name);
                    service.registerPatient(patient);
                    break;
                case 2:
                    System.out.print("Enter Id: ");
                    int searchId = scan.nextInt();
                    service.searchPatient(searchId);
                    break;
                case 3:
                    System.out.print("Enter appointment Id: ");
                    int appointmentId = scan.nextInt();

                    System.out.print("Enter patient id: ");
                    int patientId = scan.nextInt();

                    System.out.print("Enter date: ");
                    String date = scan.next();

                    Appointment appointment = new Appointment(appointmentId, patientId, date);


                case 4:
                    System.out.print("Enter record id: ");
                    int recordId = scan.nextInt();

                    System.out.print("Enter patient id: ");
                    int patientsId = scan.nextInt();

                    System.out.print("Diagnosis: ");
                    String diagnosis = scan.next();

                    System.out.print("Notes: ");
                    String notes = scan.next();

                    MedicalRecord record = new MedicalRecord(diagnosis, recordId, patientsId, notes, new Date());
                    service.addMedicalRecord(record);
                    break;
                case 5:
                    System.out.println("thank you");
                    return;
                default:
                    System.out.println("invalid choice");

            }

        }

    }



    }
