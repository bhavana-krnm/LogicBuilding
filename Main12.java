class DeliveryEmployee{
    int employeeId;
    String name;
    double baseSalary;

    double calculateSalary(){
        return baseSalary;
    }
}
class FullTimeDeliveryEmployee extends DeliveryEmployee{
    double allowance=3000;

    double calculateSalary(){
        return baseSalary+allowance;
    }

    void display(){
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Name: "+name);
        System.out.println("Base Salary: "+baseSalary);
        System.out.println("Allowance: "+allowance);
        System.out.println("Total Salary: "+calculateSalary());
    }
}
class PartTimeDeliveryEmployee extends DeliveryEmployee{
    int deliveries;

    double calculateSalary(){
        return baseSalary+(deliveries*50);
    }

    void display(){
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Name: "+name);
        System.out.println("Deliveries: "+deliveries);
        System.out.println("Total Salary: "+calculateSalary());
    }
}
public class Main12{
    public static void main(String[] args){
        FullTimeDeliveryEmployee f=new FullTimeDeliveryEmployee();
        f.employeeId=101;
        f.name="Bhavana";
        f.baseSalary=15000;

        PartTimeDeliveryEmployee p=new PartTimeDeliveryEmployee();
        p.employeeId=102;
        p.name="Sruthi";
        p.baseSalary=2000;
        p.deliveries=40;

        f.display();
        p.display();
    }
}