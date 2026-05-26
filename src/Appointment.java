import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Appointment   {
    String date;
    Patient patient;
    Doctor doctor;

    Appointment (Patient patient, Doctor doctor,String date){
        super();
        this.date=date;
        this.doctor = doctor;
        this.patient = patient;
    }

    public Appointment(int appointmentId, int patientId, String date) {
    }

    public void showAppointment(){
        System.out.println("Appointment: " +patient.getName()+ "with Dr." + doctor.getName()+"on" + date);

    }




}
