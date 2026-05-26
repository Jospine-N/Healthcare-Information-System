import java.util.HashMap;

public class Patient extends Person  {
    int id;
    int phone;
    public Patient(String name, String gender, int age,int id,int phone) {
        super(name, age,gender);
        if(id<=0 && (name == null || name.isEmpty())){
            System.out.println("the name can't be empty and id must be valid");
        }
        else {
            this.id = id;
        }

        this.phone = phone;
    }

    public Patient(int pId, String name) {
        super();
    }


    @Override
    public void showDetails() {
        System.out.println("Patient");

    }









}