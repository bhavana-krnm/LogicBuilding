class Account{
    int accountNumber;
    String holderName;
    double balance;

    void display(){
        System.out.println("Account Number: "+accountNumber);
        System.out.println("Holder Name: "+holderName);
        System.out.println("Balance: "+balance);
    }
}
class SavingsAccount extends Account{
    @Override 
    void display(){
        System.out.println("Savings Account");
        super.display();
        System.out.println("Interest: "+(balance*0.04));
    }
}
class CurrentAccount extends Account{
    @Override 
    void display(){
        System.out.println("Current Account");
        super.display();
        System.out.println("Service Charge: "+(balance*0.02));
    }
}
class FixedDepositAccount extends Account{
    @Override 
    void display(){
        System.out.println("Fixed Deposit Account");
        super.display();
        System.out.println("Interest: "+(balance*0.07));
    }
}
public class Main11{
    public static void main(String[] args){
        SavingsAccount s=new SavingsAccount();
        s.accountNumber=101;
        s.holderName="Bhavana";
        s.balance=10000;

        CurrentAccount c=new CurrentAccount();
        c.accountNumber=102;
        c.holderName="Sruthi";
        c.balance=20000;

        FixedDepositAccount f=new FixedDepositAccount();
        f.accountNumber=103;
        f.holderName="Harsha";
        f.balance=50000;

        s.display();
        c.display();
        f.display();
    }
}