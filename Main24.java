class Person{
    String name;
    int age;

    Person(String name,int age){
        this.name=name;
        this.age=age;
    }
}
class Doctor extends Person{
    String specialization;
    Doctor(String name,int age,String specialization){
        super(name,age);
        this.specialization=specialization;
    }
}
class Patient extends Person{
    int patientId;
    Patient(String name,int age,int patientId){
        super(name,age);
        this.patientId=patientId;
    }
}
class Appointment{
    Doctor doctor;
    Patient patient;
    String date;
    double consultationFee;
    boolean available=true;

    Appointment(Doctor doctor,Patient patient,String date,double consultationFee){
        this.doctor=doctor;
        this.patient=patient;
        this.date=date;
        this.consultationFee=consultationFee;
    }
    void bookAppointment(){
        if(available){
            available=false;
            System.out.println("Appointment Booked Successfully");
            displayDetails();
        }
        else{
            System.out.println("Appointment Slot Not Available");
        }
    }
    void displayDetails(){
        System.out.println("Doctor: "+doctor.name);
        System.out.println("Specialization: "+doctor.specialization);
        System.out.println("Patient: "+patient.name);
        System.out.println("Appointment Date: "+date);
        System.out.println("Consultation Fee: "+consultationFee);
    }
}
public class Main24{
    public static void main(String[] args){
        Doctor d=new Doctor("Ravi",40,"Cardiologist");
        Patient p=new Patient("Bhavana",20,101);

        Appointment a=new Appointment(d,p,"10-12-2026",500);

        a.bookAppointment();
        a.bookAppointment();
    }
}