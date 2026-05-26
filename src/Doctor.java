public class Doctor extends Person {
    String specialization;
    int id;


    public Doctor(String name, String gender, int age,String specialization,int id) {
        super(name,age, gender);
        this.id = id;
        this.specialization =specialization;
    }

    @Override
    public void showDetails() {

    }
}
