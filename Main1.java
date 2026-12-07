class Employee{
    int employeeId;
    String name;
    double basicSalary;
    String department;

    Employee(int employeeId,String name,double basicSalary,String department){
        this.employeeId=employeeId;
        this.name=name;
        this.basicSalary=basicSalary;
        this.department=department;
    }

    void calculateSalary(){
        double hra=basicSalary*0.20;
        double da=basicSalary*0.10;
        double grossSalary=basicSalary+hra+da;
        double deductions=basicSalary*0.05;
        double netSalary=grossSalary-deductions;

        System.out.println("Employee ID: "+employeeId);
        System.out.println("Name: "+name);
        System.out.println("Department: "+department);
        System.out.println("Basic Salary: "+basicSalary);
        System.out.println("HRA: "+hra);
        System.out.println("DA: "+da);
        System.out.println("Gross Salary: "+grossSalary);
        System.out.println("Deductions: "+deductions);
        System.out.println("Net Salary: "+netSalary);
    }
}

public class Main1{
    public static void main(String[] args){
        Employee e1=new Employee(101,"Bhavana",30000,"AI&DS");
        Employee e2=new Employee(102,"Komala",25000,"CSE");

        e1.calculateSalary();
        e2.calculateSalary();
    }
}