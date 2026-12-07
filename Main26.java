abstract class Insurance{
    private int policyId;
    private String policyHolder;

    Insurance(int policyId,String policyHolder){
        this.policyId=policyId;
        this.policyHolder=policyHolder;
    }
    public void displayDetails(){
        System.out.println("Policy ID: "+policyId);
        System.out.println("Policy Holder: "+policyHolder);
    }
    abstract void calculatePremium();
}
class CarInsurance extends Insurance{
    private double vehicleValue;

    CarInsurance(int id,String name,double vehicleValue){
        super(id,name);
        this.vehicleValue=vehicleValue;
    }
    @Override
    void calculatePremium(){
        displayDetails();
        System.out.println("Car Insurance Premium: "+(vehicleValue*0.05));
    }
}
class BikeInsurance extends Insurance{
    private double vehicleValue;

    BikeInsurance(int id,String name,double vehicleValue){
        super(id,name);
        this.vehicleValue=vehicleValue;
    }
    @Override
    void calculatePremium(){
        displayDetails();
        System.out.println("Bike Insurance Premium: "+(vehicleValue*0.03));
    }
}
class HealthInsurance extends Insurance{
    private int age;

    HealthInsurance(int id,String name,int age){
        super(id,name);
        this.age=age;
    }
    @Override
    void calculatePremium(){
        displayDetails();
        System.out.println("Health Insurance Premium: "+(age*500));
    }
}
public class Main26{
    public static void main(String[] args){
        Insurance i=new CarInsurance(101,"Bhavana",500000);
        i.calculatePremium();

        i=new BikeInsurance(102,"Ravi",100000);
        i.calculatePremium();

        i=new HealthInsurance(103,"Priya",30);
        i.calculatePremium();
    }
}