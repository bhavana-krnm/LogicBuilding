abstract class LeaveManagement{
    abstract void calculateLeaveBalance();
    void displayLeaveDetails(){
        System.out.println("Employee Leave Details");
    }
}
class PermanentEmployee extends LeaveManagement{
    int leaveTaken=5;
    @Override
    void calculateLeaveBalance(){
        System.out.println("Permanent Employee Leave Balance: "+(24-leaveTaken));
    }
}
class ContractEmployee extends LeaveManagement{
    int leaveTaken=3;
    @Override
    void calculateLeaveBalance(){
        System.out.println("Contract Employee Leave Balance: "+(12-leaveTaken));
    }
}
public class Main21{
    public static void main(String[] args){
        LeaveManagement l=new PermanentEmployee();
        l.displayLeaveDetails();
        l.calculateLeaveBalance();

        l=new ContractEmployee();
        l.displayLeaveDetails();
        l.calculateLeaveBalance();
    }
}