import java.util.Scanner;

public class EmpAttendaceSal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter monthly salary:");
        double ms=sc.nextDouble();
        System.out.println("Enter Total num of working days:");
        int twd=sc.nextInt();
        System.out.println("Enter actual actual present days:");
        int apd=sc.nextInt();
        double perdaysalary=(ms/twd);
        double payablesalary=perdaysalary*apd;
        System.out.println("Payable Salary = "+payablesalary);
    }
}
