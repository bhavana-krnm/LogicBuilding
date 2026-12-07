class Employee{
    int employeeId;
    String name;
    String department;
}

class TeachingStaff extends Employee{
    String subject;
    int teachingHours;

    void display(){
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Name: "+name);
        System.out.println("Department: "+department);
        System.out.println("Subject: "+subject);
        System.out.println("Teaching Hours: "+teachingHours);
        System.out.println("Salary: "+(teachingHours*500));
    }
}

class NonTeachingStaff extends Employee{
    String jobRole;
    int workingHours;

    void display(){
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Name: "+name);
        System.out.println("Department: "+department);
        System.out.println("Job Role: "+jobRole);
        System.out.println("Working Hours: "+workingHours);
        System.out.println("Salary: "+(workingHours*300));
    }
}

public class Main8{
    public static void main(String[] args){
        TeachingStaff t1=new TeachingStaff();
        t1.employeeId=101;
        t1.name="Bhavana";
        t1.department="AI&DS";
        t1.subject="Java";
        t1.teachingHours=20;

        NonTeachingStaff n1=new NonTeachingStaff();
        n1.employeeId=102;
        n1.name="Sruthi";
        n1.department="Office";
        n1.jobRole="Clerk";
        n1.workingHours=30;

        t1.display();
        n1.display();
    }
}