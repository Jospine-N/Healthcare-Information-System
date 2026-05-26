import java.util.*;


public class HospitalSystem{

    Map<Integer,Patient> patients= new HashMap<>();
    ArrayList<Appointment> appointments = new ArrayList<>();
    Map<Integer,MedicalRecord>medicalRecords = new HashMap<>();

    public void registerPatient(Patient patient){
        if (patients.containsKey(patient.id)){
            System.out.println("the patient is registered");
        }
        else {
            patients.put(patient.id, patient);
            System.out.println("the patient registered successfully");

        }

    }
    public void searchPatient(int id){
        if(patients.containsKey(id)){
            Patient patient = patients.get(id);
            patient.showDetails();
        }
        else{
            System.out.println("patient not found");
        }
    }
    public void deletePatient(int id) {
        if (patients.containsKey(id)) {
            patients.remove(id);
            System.out.println("patient is deleted");
        } else {
            System.out.println("the patient is still registered");
        }
    }
    public void updatePatient(int id,String newName){
        if(patients.containsKey(id)){
            Patient patient = patients.get(id);
            patient.setName(newName);
            System.out.println("patient updated");
        }
        else{
            System.out.println("Patient not found");
        }
    }
    public void bookAppointment(Appointment appointment){
        appointments.add(appointment);
        System.out.println("appointment booked successfully");

    }
    public void addMedicalRecord(MedicalRecord record){
        if (medicalRecords.containsKey(record.id)){
            System.out.println("medical record already exists");

        }
        else {
            medicalRecords.put(record.id,record);
            System.out.println("Medical record added");
        }
    }


}










